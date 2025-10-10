package backend.parcial.menu;

@FunctionalInterface // Indica que es una interfaz funcional (tiene un solo método abstracto)
// que va a ser implementada con expresiones lambda, es decir, bloques de código
// que se pueden pasar como parámetros o asignar a variables.
public interface OptionMenu<T> {
    void invocar(T context);
}