package backend.parcial.services.interfaces;

import java.util.Set;
import java.util.stream.Stream;

public interface IService<T, K> {

    public void save(T entity);

    public void update(T entity);

    public T delete(K id);

    public T findById(K id);

    public Set<T> getAll();

    public Stream<T> getAllStream();

    public T getOrCreateByName(String name);

    // Otros métodos específicos de servicio pueden ser añadidos aquí

}
