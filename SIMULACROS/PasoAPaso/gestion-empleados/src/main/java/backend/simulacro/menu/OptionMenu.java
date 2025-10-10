package backend.simulacro.menu;

@FunctionalInterface
public interface OptionMenu<T> {
    void invocar(T context);
}
