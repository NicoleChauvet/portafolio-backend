package backend.bloque05.entities;

// importaciones
import lombok.*;
import backend.bloque05.entities.Categoria;

// Anotaciones de Lombok para generar código automáticamente
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public abstract class Empleado {
    protected int legajo;
    protected String nombre;
    protected double montoBase;
    protected Categoria categoria;

    // metodos abstractos --> las clases hijas los van a implementar
    public abstract double calcularSueldo();
}
