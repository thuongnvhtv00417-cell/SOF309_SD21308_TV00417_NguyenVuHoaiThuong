package util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

/**
 * Singleton quan ly EntityManagerFactory cho Jakarta Persistence (unit: QLCCUnit)
 */
public class JPAUtil {

    private static EntityManagerFactory emf;

    static {
        try {
            emf = createEntityManagerFactory();
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Loi khoi tao EntityManagerFactory trong JPAUtil: " + e.getMessage());
        }
    }

    public static EntityManager getEntityManager() {
        if (emf == null || !emf.isOpen()) {
            emf = createEntityManagerFactory();
        }
        return emf.createEntityManager();
    }

    private static EntityManagerFactory createEntityManagerFactory() {
        String user = System.getenv("QLCC_DB_USER");
        String password = System.getenv("QLCC_DB_PASSWORD");
        if (user == null || user.isBlank() || password == null || password.isBlank()) {
            throw new IllegalStateException("Set QLCC_DB_USER and QLCC_DB_PASSWORD before starting the application.");
        }

        Map<String, Object> properties = new HashMap<>();
        properties.put("jakarta.persistence.jdbc.user", user);
        properties.put("jakarta.persistence.jdbc.password", password);
        return Persistence.createEntityManagerFactory("QLCCUnit", properties);
    }

    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
