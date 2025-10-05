package backend.bloque05.entities;

// importaciones
import lombok.*;
import backend.bloque05.entities.Empleado;
import java.time.LocalDate;

// Anotaciones de Lombok para generar código automáticamente
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EmpleadoPermanente extends Empleado {
    private LocalDate fechaIngreso;

    // constructor con todos los atributos
    public EmpleadoPermanente(int legajo, String nombre, double montoBase, Categoria categoria, LocalDate fechaIngreso) {
        super(legajo, nombre, montoBase, categoria);
        this.fechaIngreso = fechaIngreso;
    }
    // constructor vacio
    public EmpleadoPermanente() {
        super();
        this.fechaIngreso = LocalDate.now();
    }

    // metodos
    @Override
    public double calcularSueldo() {
        return this.getMontoBase() * this.getCategoria().getCoeficiente()*(1+0.02*calcularAntiguedad());
    }

    public int calcularAntiguedad() {
        return LocalDate.now().getYear() - this.fechaIngreso.getYear();
    }
}
