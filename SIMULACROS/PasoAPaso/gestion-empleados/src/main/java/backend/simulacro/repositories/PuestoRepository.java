package backend.simulacro.repositories;

import backend.simulacro.entities.Puesto;

public abstract class PuestoRepository extends Repository<Puesto, Integer> {

    public PuestoRepository() {
        super();
    }
    
    @Override
    public backend.simulacro.entities.Puesto getById(Integer id) {
        return manager.find(backend.simulacro.entities.Puesto.class, id);
    }

    @Override
    public java.util.Set<backend.simulacro.entities.Puesto> getAll() {
        var query = manager.createQuery("SELECT p FROM Puesto p", backend.simulacro.entities.Puesto.class);
        return java.util.Set.copyOf(query.getResultList());
    }

    @Override
    public java.util.stream.Stream<backend.simulacro.entities.Puesto> getAllStrem() {
        var query = manager.createQuery("SELECT p FROM Puesto p", backend.simulacro.entities.Puesto.class);
        return query.getResultStream();
    }

    @Override
    public Puesto findByName(String name) {
        var query = manager.createQuery("SELECT p FROM Puesto p WHERE p.nombre = :name", Puesto.class);
        query.setParameter("name", name);
        return (Puesto) query.getSingleResult();
    }
    
}
