package data;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Data {

    private static EntityManager em = null;

        public static EntityManager getEm(){
        if(em==null){
            EntityManagerFactory factory = Persistence.createEntityManagerFactory ("FarmaciaJPAPU");
            em = factory.createEntityManager();
        }
        return em;
    }
}
