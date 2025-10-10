package backend.simulacro.repositories;

import java.util.Set;
import java.util.stream.Stream;
import backend.simulacro.repositories.context.DbContext;
import jakarta.persistence.EntityManager;

// esta clase generica para los repositorios de las entidades nos va a permitir reutilizar código y evitar duplicación para las operaciones comunes de CRUD
// T es el tipo de la entidad y K es el tipo de la clave primaria (ID
public abstract class Repository<T, K> {

    // el EntityManager es el que maneja las operaciones con la base de datos
    protected EntityManager manager;

    // constructor que obtiene el EntityManager del DbContext (patrón singleton)
    public Repository() {
        manager = DbContext.getInstance().getManager();
    }

    // métodos comunes de CRUD (Create, Read, Update, Delete) que se pueden reutilizar en los repositorios específicos
    public void add(T entity) {
        var transaction = manager.getTransaction();
        transaction.begin();
        manager.persist(entity);
        transaction.commit();
    }

    // método para actualizar una entidad existente en la bd usando merge de JPA
    public void update(T entity) {
        var transaction = manager.getTransaction();
        transaction.begin();
        manager.merge(entity);
        transaction.commit();
    }

    // método para eliminar una entidad por su ID y devolver la entidad eliminada
    public T delete(K id) {
        var transaction = manager.getTransaction();
        transaction.begin();
        var entity = this.getById(id);
        manager.remove(entity);
        transaction.commit();
        return entity;
    }

    // método para obtener una entidad por su ID (debe ser implementado en los repositorios específicos)
    public abstract T getById(K id);

    // método para obtener todas las entidades (debe ser implementado en los repositorios específicos)
    public abstract Set<T> getAll();

    // método para obtener todas las entidades como un Stream (debe ser implementado en los repositorios específicos)
    public abstract Stream<T> getAllStrem();

    public abstract T findByName(String name);
}

// para hacer querys genéricas se puede usar Criteria API de JPA --> ver en https://docs.google.com/document/d/1fReBUqLywj27CYWhBx1km-Na3TOA7eF4KJcuJAQbzxw/edit?tab=t.0