package backend.simulacro.entities;

// importaciones
import lombok.*;
import jakarta.persistence.*; // importamos todo de jakarta.persistence para las anotaciones de JPA
import java.util.List;

@Entity
@Table(name = "puestos") // nombre de la tabla en la base de datos
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder // para usar el patrón builder y facilitar la creación de objetos
public class Puesto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // para que el ID se genere automáticamente
    private int id;

    @Column(nullable = false)
    private String nombre;

    @OneToMany(
        mappedBy = "puesto", 
        cascade = CascadeType.ALL, // operaciones en cascada dado que si se borra un puesto se borran sus empleados
        orphanRemoval = true, // si se elimina la referencia de un empleado a un puesto, se elimina el empleado
        fetch = FetchType.LAZY) // cargar los empleados junto con el puesto
    private List<Empleado> empleados;
    
}
