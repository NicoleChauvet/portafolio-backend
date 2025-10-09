package backend.simulacro.entities;

// importaciones
import lombok.*;
import java.time.LocalDate;
import jakarta.persistence.*; // importamos todo de jakarta.persistence para las anotaciones de JPA

@Entity
@Table(name = "empleados") // nombre de la tabla en la base de datos
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder // para usar el patrón builder y facilitar la creación de objetos
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // para que el ID se genere automáticamente
    private int id;

    @Column(nullable = false)
    private String nombre;
    
    @Column(nullable = false)
    private int edad;

    @Column(name = "fecha_ingreso", nullable = false)
    private LocalDate fechaIngreso;

    @Column(nullable = false)
    private double salario;
    
    @Column(name = "empleado_fijo", nullable = false)
    private boolean empleadoFijo;

    // Relaciones con otras entidades
    // usamos LAZY para que no cargue los datos relacionados hasta que se necesiten, por otro lado EAGER los carga siempre
    @ManyToOne(fetch = FetchType.LAZY) // cargar el departamento junto con el empleado
    @JoinColumn(
        name = "departamento_id", 
        foreignKey = @ForeignKey(name = "fk_departamento") ,
        nullable = false)
    private Departamento departamentoId;

    @ManyToOne(fetch = FetchType.LAZY) // cargar el puesto junto con el empleado
    @JoinColumn(
        name = "puesto_id", 
        foreignKey = @ForeignKey(name = "fk_puesto"), 
        nullable = false)
    private Puesto puestoId;

    // metodos
    // calcularSalarioFinal() //método que devolverá el salario original o el salario con un 8% adicional si el empleado es fijo.
    public double calcularSalarioFinal() {
        return this.empleadoFijo ? salario * 1.08 : salario;
    };
}
