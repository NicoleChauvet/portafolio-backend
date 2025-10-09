package backend.simulacro.repositories;

import backend.simulacro.entities.Empleado;

public abstract class EmpleadoRepository extends Repository<Empleado, Integer> {

    public EmpleadoRepository() {
        super();
    }
    
    @Override
    public backend.simulacro.entities.Empleado getById(Integer id) {
        return manager.find(backend.simulacro.entities.Empleado.class, id);
    }

    @Override
    public java.util.Set<backend.simulacro.entities.Empleado> getAll() {
        var query = manager.createQuery("SELECT e FROM Empleado e", backend.simulacro.entities.Empleado.class);
        return java.util.Set.copyOf(query.getResultList());
    }

    @Override
    public java.util.stream.Stream<backend.simulacro.entities.Empleado> getAllStrem() {
        var query = manager.createQuery("SELECT e FROM Empleado e", backend.simulacro.entities.Empleado.class);
        return query.getResultStream();
    }
    
    @Override
    public Empleado findByName(String name) {
        var query = manager.createQuery("SELECT e FROM Empleado e WHERE e.nombre = :name", Empleado.class);
        query.setParameter("name", name);
        return (Empleado) query.getSingleResult();
    }
}
