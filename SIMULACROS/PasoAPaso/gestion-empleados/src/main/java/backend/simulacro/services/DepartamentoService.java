package backend.simulacro.services;

import java.util.List;
import java.util.stream.Stream;

import backend.simulacro.services.interfaces.IService;
import backend.simulacro.entities.Departamento;
import backend.simulacro.repositories.DepartamentoRepository;


public class DepartamentoService implements IService<Departamento, Integer> {

    private final DepartamentoRepository repository;

    public DepartamentoService() {
        this.repository = new DepartamentoRepository();
    }

    /**
     * Recupera un autor por ID.
     * - Devuelve null si no existe.
     */
    @Override
    public Departamento getById(Integer id) {
        return repository.getById(id);
    }

    /**
     * Recupera un departamento por nombre, y si no existe lo crea.
     */
    @Override
    public Departamento getOrCreateByName(String nombre) {
        Departamento d = repository.findByName(nombre);
        if (d == null) {
            d = new Departamento();
            d.setNombre(nombre);
            repository.add(d);
        }
        return d;
    }

    /**
     * Devuelve todos los departamentos como lista.
     */
    @Override
    public List<Departamento> getAll() {
        return repository.getAll().stream().toList();
    }

    /**
     * Devuelve todos los departamentos como Stream.
     */
    public Stream<Departamento> getAllStream() {
        return repository.getAllStrem();
    }
}
