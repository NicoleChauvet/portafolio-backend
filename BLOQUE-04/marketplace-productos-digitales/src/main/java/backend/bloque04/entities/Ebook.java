package backend.bloque04.entities;

// imports
import lombok.*;
import java.util.List;

// anotaciones de lombok para generar getters, setters, constructores (vacío y con todos los atributos)
@Getter
@Setter
@ToString(callSuper = true)
public class Ebook extends ProductoDigital {
    private int paginas;

    // constructores
    // constructor vacio
    public Ebook() {
        super();
    }
    // constructor con todos los atributos
    public Ebook(String sku, String nombre, double precioBase, List<Etiqueta> etiquetas, int paginas) {
        super(sku, nombre, precioBase, etiquetas);
        this.paginas = paginas;
    }

    // metodos
    @Override
    public double impuesto() {
        return 0.05; 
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
        return "EBOOK";
    }
}
