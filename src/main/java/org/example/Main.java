package org.example;

import org.example.repositories.SocioRepository;
import org.example.service.HibernateService;
import org.hibernate.SessionFactory;

public class Main {
    public static void main(String[] args) {

        SessionFactory sf = SessionFactoryProvider.getSessionFactory();
        SocioRepository socioRepo = new SocioRepository(sf);
        HibernateService service = new HibernateService(sf, socioRepo);

        System.out.println("✅ Conexión con Hibernate correcta");

        // Aquí probaremos H1, H2, H3, H4 y H5 en orden

        sf.close();
    }
}