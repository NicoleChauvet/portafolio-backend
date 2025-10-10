package backend.simulacro.menu;


// esta clase representa un ítem del menú genérico
// T es el tipo de contexto que se pasa al ejecutar la acción del menú (puede ser cualquier objeto que necesitemos en las acciones)
// esta clase nos permite encapsular la información de cada opción del menú, incluyendo el texto descriptivo y la acción a ejecutar
// esta clase nos permite hacer test unitarios más fácilmente, ya que podemos mockear la clase
public class ItemMenu<T> {
    private final String text;
    private final OptionMenu<T> action;

    public ItemMenu(String text, OptionMenu<T> accion) {
        this.text = text;
        this.action = accion;
    }

    @Override
    public String toString() {
        return this.text;
    }

    public void ejecutar(T context) {
        if (this.action != null) {
            this.action.invocar(context); // delega la acción al objeto funcional 
        }
    }
}
