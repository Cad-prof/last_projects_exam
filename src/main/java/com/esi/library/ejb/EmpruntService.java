package com.esi.library.ejb;

import com.esi.library.dao.EmpruntDao;
import com.esi.library.dao.LivreDao;
import com.esi.library.dao.MembreDao;
import com.esi.library.cdi.Journalise;
import com.esi.library.entity.Emprunt;
import com.esi.library.entity.Livre;
import com.esi.library.entity.Membre;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.inject.Inject;
import java.time.LocalDate;
import java.util.List;

@Stateless
@Journalise
public class EmpruntService {
    @Inject private EmpruntDao empruntDao;
    @Inject private LivreDao livreDao;
    @Inject private MembreDao membreDao;

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public Emprunt emprunterLivre(Long membreId, Long livreId) throws LivreIndisponibleException {
        Livre livre = livreDao.findById(livreId);
        Membre membre = membreDao.findById(membreId);
        if (livre == null || membre == null) {
            throw new IllegalArgumentException("Livre ou membre introuvable.");
        }
        if (!livre.isDisponible()) {
            throw new LivreIndisponibleException(livreId);
        }

        livre.setDisponible(false);
        Emprunt emprunt = new Emprunt();
        emprunt.setLivre(livre);
        emprunt.setMembre(membre);
        emprunt.setDateEmprunt(LocalDate.now());
        return empruntDao.save(emprunt);
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public Emprunt enregistrer(Emprunt emprunt) { return empruntDao.save(emprunt); }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void retournerLivre(Long empruntId) {
        Emprunt emprunt = empruntDao.findById(empruntId);
        if (emprunt == null) {
            throw new IllegalArgumentException("Emprunt introuvable.");
        }
        if (emprunt.getDateRetour() == null) {
            emprunt.setDateRetour(LocalDate.now());
            emprunt.getLivre().setDisponible(true);
        }
    }

    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    public Emprunt trouverEmprunt(Long id) { return empruntDao.findById(id); }

    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    public List<Emprunt> listerEmpruntsActifs() { return empruntDao.findActifs(); }
}
