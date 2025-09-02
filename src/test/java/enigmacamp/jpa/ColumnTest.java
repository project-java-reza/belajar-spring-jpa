package enigmacamp.jpa;

import enigmacamp.jpa.entity.Customer;
import enigmacamp.jpa.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import org.junit.jupiter.api.Test;

public class ColumnTest {

    @Test
    void column() {
        EntityManagerFactory entityManagerFactory = JpaUtil.getEntityManagerFactory();
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();
        entityTransaction.begin();

        Customer customer = new Customer();
        customer.setId("2");
        customer.setName("Ummu");
        customer.setPrimaryEmail("rezaummu@gmail.com");

        entityManager.persist(customer);

        entityTransaction.commit();
        entityManager.close();
    }
}
