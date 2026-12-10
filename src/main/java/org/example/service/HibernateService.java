package org.example.service;

import org.example.repositories.SocioRepository;
import org.hibernate.SessionFactory;

public class HibernateService {

    private final SessionFactory sf;
    private final SocioRepository socioRepo;

    public HibernateService(SessionFactory sf, SocioRepository socioRepository) {
        this.sf = sf;
        this.socioRepo = socioRepository;
    }

    // Aquí irán los métodos de las historias H1 a H5
}