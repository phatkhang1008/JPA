package vn.iotstar.configs;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAConfig {


    private static final EntityManagerFactory emf =
        Persistence.createEntityManagerFactory("MyPersistenceUnit");


    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}




/*
 * @PersistenceContext public class JPAConfig {
 * 
 * public static EntityManager getEntityManager() {
 * 
 * EntityManagerFactory factory =
 * Persistence.createEntityManagerFactory("MyPersistenceUnit");
 * 
 * return factory.createEntityManager();
 * 
 * }
 * 
 * }
 */
