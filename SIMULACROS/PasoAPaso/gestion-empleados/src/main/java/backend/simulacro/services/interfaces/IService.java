package backend.simulacro.services.interfaces;

import java.util.List;

// interfaz genérica para los servicios de las entidades, que define los métodos comunes que deben implementar los servicios específicos
// T es el tipo de la entidad y K es el tipo de la clave primaria (ID)
// esta interfaz nos permite definir un contrato que los servicios deben cumplir, facilitando la reutilización y el mantenimiento del código
// los servicios específicos pueden extender esta interfaz y agregar métodos adicionales según las necesidades del negocio
// esta interfaz nos permite hacer test unitarios más fácilmente, ya que podemos mockear la interfaz en lugar de la implementación concreta
// mockear significa crear una versión simulada de un objeto para probar su comportamiento en un entorno controlado

public interface IService<T, K> {

    /**
     * Busca una entidad por su ID, y si no existe la crea.
     */
    T getById(K id);

    /**
     * Busca una entidad por su nombre o descripción, y si no existe la crea.
     */
    T getOrCreateByName(String name);

    /**
     * Verifica si existe una entidad por su ID.
     */
    // boolean existsById(K id);

    /**
     * Listar todos los objetos de esta entidad.
     */
    List<T> getAll();

    // boolean existsByName(String nombre);
}
