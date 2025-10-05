package backend.bloque05.entities;

// importaciones
import lombok.*;

import java.time.LocalDate;

import backend.bloque05.entities.Empleado;

// Anotaciones de Lombok para generar código automáticamente
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EmpleadoContratado extends Empleado{
    private LocalDate fechaContratacion;

    // constructor con todos los atributos
    public EmpleadoContratado(int legajo, String nombre, double montoBase, Categoria categoria, LocalDate fechaContratacion) {
        super(legajo, nombre, montoBase, categoria);
        this.fechaContratacion = fechaContratacion;
    }

    // constructor vacio
    public EmpleadoContratado() {
        super();
        this.fechaContratacion = LocalDate.now();
    }

    // metodos
    @Override
    public double calcularSueldo() {
        return this.getMontoBase() * this.getCategoria().getCoeficiente() * (1+calcularIncremento());
    }

    private double calcularIncremento() {
        switch (this.getCategoria().getNombre()) {
            case "A":
            return 1.10;

            case "B":
                return 0.05;
            
            case "C":
                return 0.02;
        
            default:
                return 0;
        }
    }
    
}
