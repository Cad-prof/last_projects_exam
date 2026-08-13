package com.esi.library.web;

import com.esi.library.ejb.EmpruntService;
import com.esi.library.entity.Emprunt;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class EmpruntsBean implements Serializable {
    @Inject private EmpruntService empruntService;
    private List<Emprunt> emprunts;

    @PostConstruct
    public void initialiser() { emprunts = empruntService.listerEmpruntsActifs(); }
    public List<Emprunt> getEmprunts() { return emprunts; }
}
