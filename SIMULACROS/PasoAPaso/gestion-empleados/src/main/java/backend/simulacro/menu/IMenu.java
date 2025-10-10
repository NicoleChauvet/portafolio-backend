package backend.simulacro.menu;

// esta clase es la interfaz del menú genérico 
// T es el tipo de contexto que se pasa al ejecutar una acción del menú (puede ser cualquier objeto que necesitemos en las acciones)
// esta interfaz nos permite definir un contrato que las implementaciones del menú deben cumplir, facilitando la reutilización y el mantenimiento del código
// las implementaciones específicas del menú pueden extender esta interfaz y agregar métodos adicionales según las necesidades del negocio
// esta interfaz nos permite hacer test unitarios más fácilmente, ya que podemos mockear la interfaz
public interface IMenu<T> {
    void addOption(int opcion, ItemMenu<T> action);
    void runMenu(T context);
}
