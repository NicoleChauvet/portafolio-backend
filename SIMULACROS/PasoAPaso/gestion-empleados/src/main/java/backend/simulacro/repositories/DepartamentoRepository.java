package backend.simulacro.repositories;

import backend.simulacro.entities.Departamento;

// repositorio específico para la entidad Departamento que extiende el repositorio genérico
// aquí implementamos los métodos abstractos definidos en la clase genérica Repository
// y podemos agregar métodos específicos para Departamento si es necesario

public class DepartamentoRepository extends Repository<Departamento, Integer> {

    // constructor que llama al constructor de la clase genérica Repository para inicializar el EntityManager 
    public DepartamentoRepository() {
        super();
    }

    @Override
    public Departamento getById(Integer id) {
        return manager.find(Departamento.class, id);
    }

    @Override
    public java.util.Set<Departamento> getAll() {
        var query = manager.createQuery("SELECT d FROM Departamento d", Departamento.class);
        return java.util.Set.copyOf(query.getResultList());
    }

    @Override
    public java.util.stream.Stream<Departamento> getAllStrem() {
        var query = manager.createQuery("SELECT d FROM Departamento d", Departamento.class);
        return query.getResultStream();
    }

    @Override
    public Departamento findByName(String name) {
        // buscamos un departamento por su nombre usando una consulta JPQL y un parámetro
        var query = manager.createQuery("SELECT d FROM Departamento d WHERE d.nombre = :name", Departamento.class);
        // establecemos el valor del parámetro "name" en la consulta
        query.setParameter("name", name);
        // devolvemos el resultado único de la consulta (asumimos que el nombre es único)
        return (Departamento) query.getSingleResult();
    }

}
