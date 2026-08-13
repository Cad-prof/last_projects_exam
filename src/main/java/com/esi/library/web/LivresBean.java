package com.esi.library.web;

import com.esi.library.ejb.LivreService;
import com.esi.library.entity.Livre;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class LivresBean implements Serializable {
    @Inject private LivreService livreService;

    private Livre nouveauLivre;
    private List<Livre> livres;

    @PostConstruct
    public void initialiser() {
        nouveauLivre = new Livre();
        rafraichir();
    }

    public String ajouter() {
        livreService.enregistrer(nouveauLivre);
        return "livres?faces-redirect=true";
    }

    public void rafraichir() { livres = livreService.listerLivres(); }
    public Livre getNouveauLivre() { return nouveauLivre; }
    public List<Livre> getLivres() { return livres; }
}
