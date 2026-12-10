package org.example.repositories;

import org.example.models.Socio;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Optional;

public class SocioRepository implements Repository<Socio, Integer> {

    private final SessionFactory sessionFactory;

    public SocioRepository(SessionFactory sf) {
        this.sessionFactory = sf;
    }

    /**
     * Busca un socio por su id. Optional vacío si no existe.
     * Requiere una transacción activa.
     */
    @Override
    public Optional<Socio> findByID(Integer id) {
        return Optional.ofNullable(
                this.sessionFactory.getCurrentSession()
                        .find(Socio.class, id)
        );
    }

    /**
     * Devuelve todos los socios ordenados por nombre.
     * Requiere una transacción activa.
     */
    @Override
    public List<Socio> findAll() {
        return this.sessionFactory.getCurrentSession()
                .createQuery("""
                        FROM Socio s
                        ORDER BY s.nombre ASC
                        """, Socio.class)
                .getResultList();
    }

    /**
     * Guarda un socio nuevo (INSERT al hacer commit).
     * Requiere una transacción activa.
     */
    @Override
    public Socio save(Socio socio) {
        this.sessionFactory.getCurrentSession()
                .persist(socio);
        return socio;
    }

    /**
     * Borra un socio (DELETE al hacer commit).
     * Requiere una transacción activa.
     */
    @Override
    public void delete(Socio socio) {
        this.sessionFactory.getCurrentSession()
                .remove(socio);
    }
}