package com.esi.library.dao;

import com.esi.library.entity.Membre;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class MembreDao {
    @PersistenceContext(unitName = "libraryPU")
    private EntityManager entityManager;

    public Membre findById(Long id) { return entityManager.find(Membre.class, id); }

    public Optional<Membre> findByEmail(String email) {
        return entityManager.createQuery("SELECT m FROM Membre m WHERE m.email = :email", Membre.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst();
    }

    public List<Membre> findAll() {
        return entityManager.createQuery("SELECT m FROM Membre m ORDER BY m.nom", Membre.class).getResultList();
    }

    public Membre save(Membre membre) {
        if (membre.getId() == null) {
            entityManager.persist(membre);
            return membre;
        }
        return entityManager.merge(membre);
    }
}
