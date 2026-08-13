package com.esi.library.dao;

import com.esi.library.entity.Emprunt;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@ApplicationScoped
public class EmpruntDao {
    @PersistenceContext(unitName = "libraryPU")
    private EntityManager entityManager;

    public Emprunt findById(Long id) { return entityManager.find(Emprunt.class, id); }

    public List<Emprunt> findByMembre(Long membreId) {
        return entityManager.createQuery(
                        "SELECT e FROM Emprunt e WHERE e.membre.id = :membreId ORDER BY e.dateEmprunt DESC", Emprunt.class)
                .setParameter("membreId", membreId)
                .getResultList();
    }

    public List<Emprunt> findActifs() {
        return entityManager.createQuery(
                        "SELECT e FROM Emprunt e WHERE e.dateRetour IS NULL ORDER BY e.dateEmprunt", Emprunt.class)
                .getResultList();
    }

    public Emprunt save(Emprunt emprunt) {
        if (emprunt.getId() == null) {
            entityManager.persist(emprunt);
            return emprunt;
        }
        return entityManager.merge(emprunt);
    }
}
