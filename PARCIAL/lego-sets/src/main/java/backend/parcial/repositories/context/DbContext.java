package backend.parcial.repositories.context;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DbContext {

    // EntityManager único que se usará en toda la aplicación.
    private final EntityManager manager;

    // Instancia estática (única) del Singleton
    public static DbContext instance = null;

    /**
     * Constructor privado (propio del patrón Singleton).
     * - Crea un EntityManagerFactory a partir de la unidad de persistencia "museo".
     * - Obtiene un EntityManager desde esa fábrica.
     */
    private DbContext() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("empleados");
        manager = emf.createEntityManager();
    }

    /**
     * Método de acceso al Singleton.
     * - Si la instancia es null, la crea.
     * - Si ya existe, devuelve la misma.
     */
    public static DbContext getInstance() {
        if (instance == null) {
            instance = new DbContext();
        }
        return instance;
    }

    /**
     * Devuelve el EntityManager que se usará para persistencia.
     * - Con este objeto se realizan operaciones como persist(), merge(), remove(), find(), queries, etc.
     */
    public EntityManager getManager() {
        return this.manager;
    }
}