package banque;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class testBanque {
    public static void main(String[] args) {
        EntityManagerFactory
                entityManagerFactory = Persistence.createEntityManagerFactory("banque");

            EntityManager em = entityManagerFactory.createEntityManager();






    }
}
