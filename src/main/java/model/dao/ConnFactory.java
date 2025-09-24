package model.dao; // Verifique se este é o seu pacote correto

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class ConnFactory {

    // O EntityManagerFactory é pesado e deve ser criado apenas UMA VEZ.
    // O 'static final' garante isso.
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("agenda");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    /**
     * Este método pode ser chamado quando a aplicação for encerrada para liberar recursos.
     */
    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}