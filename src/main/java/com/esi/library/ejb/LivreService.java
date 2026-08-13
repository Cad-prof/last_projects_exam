package com.esi.library.ejb;

import com.esi.library.dao.LivreDao;
import com.esi.library.entity.Livre;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.inject.Inject;
import java.util.List;

@Stateless
public class LivreService {
    @Inject
    private LivreDao livreDao;

    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    public List<Livre> listerLivres() { return livreDao.findAll(); }

    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    public List<Livre> listerLivresDisponibles() { return livreDao.findDisponibles(); }

    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    public Livre trouverLivre(Long id) { return livreDao.findById(id); }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public Livre enregistrer(Livre livre) { return livreDao.save(livre); }
}
