package backend.bloque04.entities;

// imports
import lombok.*;
import java.util.List;

// anotaciones de lombok para generar getters, setters, constructores (vacío y con todos los atributos)
@Getter
@Setter 
@ToString(callSuper = true)
public class CursoOnline extends ProductoDigital {
    private int horas;

    // constructores
    // constructor vacio
    public CursoOnline() {
        super();
        this.horas = 0;
    }

    // constructor con todos los atributos
    public CursoOnline(String sku, String nombre, double precioBase, List<Etiqueta> etiquetas, int duracionHoras) {
        super(sku, nombre, precioBase, etiquetas);
        this.horas = duracionHoras;
    }

    // metodos
    @Override
    public double impuesto() {
        return (this.horas > 20) ? 0.18 : 0.12;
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
        return "CURSO";
    }
}
