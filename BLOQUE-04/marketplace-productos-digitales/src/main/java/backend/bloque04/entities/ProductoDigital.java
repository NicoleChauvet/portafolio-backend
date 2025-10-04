package backend.bloque04.entities;

import java.util.ArrayList;

// imports
import lombok.*;
import java.util.List;

// anotaciones de lombok para generar getters, setters, constructores (vacío y con todos los atributos)
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "sku")
public abstract class ProductoDigital {
    // atributos
    // String sku (Stock-keeping unit, único, case-insensitive) · String nombre · double precioBase · List<Etiqueta> Etiquetas
    protected String sku;
    protected String nombre;
    protected double precioBase;
    protected List<Etiqueta> etiquetas = new ArrayList<>();

    // getter para el sku al ser equals/hashCode (es decir, al necesitar tener clave unica y no distingir mayusculas y minusculas)
    public void setSku(String sku) {
        this.sku = sku.toUpperCase(); // almacenar siempre en minúsculas
    }

    // metodos abstractos --> las clases hijas los van a implementar
    public abstract double impuesto();
    public abstract double precioFinalExacto();
    public abstract double precioFinal();
    public abstract String getTipo();

}
