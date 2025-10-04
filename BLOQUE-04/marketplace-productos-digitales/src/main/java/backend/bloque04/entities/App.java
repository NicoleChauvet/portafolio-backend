package backend.bloque04.entities;

// imports
import lombok.*;

// anotaciones de lombok para generar getters, setters, constructores (vacío y con todos los atributos)
@Getter
@Setter
@ToString(callSuper = true)
public class App extends ProductoDigital{
    private String plataforma;

    // constructores
    // constructor vacio
    public App() {
        super();
        this.plataforma = "";
    }

    // constructor con todos los atributos
    public App(String sku, String nombre, double precioBase, java.util.List<Etiqueta> etiquetas, String plataforma) {
        super(sku, nombre, precioBase, etiquetas);
        this.plataforma = plataforma;
    }

    // metodos
    @Override
    public double impuesto() {
        return 0.15; 
    }

    @Override
    public double precioFinalExacto() {
        return this.precioBase + (this.precioBase * this.impuesto());
    }

    @Override
    public double precioFinal() {
        return Math.round(this.precioFinalExacto());
    }

    @Override
    public String getTipo() {
        return "APP";
    }
}
