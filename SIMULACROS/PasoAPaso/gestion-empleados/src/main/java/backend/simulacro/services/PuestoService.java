package backend.simulacro.services;

import java.util.List;

import backend.simulacro.services.interfaces.IService;
import backend.simulacro.entities.Puesto;
import backend.simulacro.repositories.PuestoRepository;


public class PuestoService implements IService<Puesto, Integer> {

    private final PuestoRepository repository;

    public PuestoService() {
        this.repository = new PuestoRepository();
    }

    /**
     * Recupera un puesto por ID.
     * - Devuelve null si no existe.
     */
    @Override
    public Puesto getById(Integer id) {
        return repository.getById(id);
    }

    /**
     * Recupera un puesto por nombre, y si no existe lo crea.
     */
    @Override
    public Puesto getOrCreateByName(String nombre) {
        Puesto d = repository.findByName(nombre);
        if (d == null) {
            d = new Puesto();
            d.setNombre(nombre);
            repository.add(d);
        }
        return d;
    }

    /**
     * Devuelve todos los puestos como lista.
     */
    @Override
    public List<Puesto> getAll() {
        return repository.getAll().stream().toList();
    }
}
