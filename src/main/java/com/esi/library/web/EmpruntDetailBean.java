package com.esi.library.web;

import com.esi.library.ejb.EmpruntService;
import com.esi.library.entity.Emprunt;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;

@Named
@ViewScoped
public class EmpruntDetailBean implements Serializable {
    @Inject private EmpruntService empruntService;
    private Long id;
    private Emprunt emprunt;

    public void charger() {
        if (id != null) {
            emprunt = empruntService.trouverEmprunt(id);
        }
    }

    public String enregistrer() {
        empruntService.enregistrer(emprunt);
        return "emprunts?faces-redirect=true";
    }

    public String retourner() {
        empruntService.retournerLivre(id);
        return "emprunts?faces-redirect=true";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Emprunt getEmprunt() { return emprunt; }
}
