package backend.simulacro.entities;

// importaciones
import lombok.*;
import java.util.List;
import jakarta.persistence.*; // importamos todo de jakarta.persistence para las anotaciones de JPA

@Entity
@Table(name = "departamentos") // nombre de la tabla en la base de datos
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder // para usar el patrón builder y facilitar la creación de objetos
public class Departamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // para que el ID se genere automáticamente
    private int id;

    @Column(nullable = false)
    private String nombre;

    @OneToMany(
        mappedBy = "departamento", 
        cascade = CascadeType.ALL, // operaciones en cascada dado que si se borra un departamento se borran sus empleados
        orphanRemoval = true, // si se elimina la referencia de un empleado a un departamento, se elimina el empleado
        fetch = FetchType.LAZY) // cargar los empleados junto con el departamento
    private List<Empleado> empleados;
    
}
