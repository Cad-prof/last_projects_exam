package com.esi.library.dao;

import com.esi.library.entity.Livre;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@ApplicationScoped
public class LivreDao {
    @PersistenceContext(unitName = "libraryPU")
    private EntityManager entityManager;

    public Livre findById(Long id) { return entityManager.find(Livre.class, id); }

    public List<Livre> findAll() {
        return entityManager.createQuery("SELECT l FROM Livre l ORDER BY l.titre", Livre.class).getResultList();
    }

    public List<Livre> findDisponibles() {
        return entityManager.createQuery(
                "SELECT l FROM Livre l WHERE l.disponible = true ORDER BY l.titre", Livre.class)
                .getResultList();
    }

    public Livre save(Livre livre) {
        return livre.getId() == null ? persist(livre) : entityManager.merge(livre);
    }

    private Livre persist(Livre livre) {
        entityManager.persist(livre);
        return livre;
    }
}
