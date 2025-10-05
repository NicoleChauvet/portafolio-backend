package backend.bloque05.entities;

// importaciones
import lombok.*;

// Anotaciones de Lombok para generar código automáticamente
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Categoria {
    private String nombre;
    private double coeficiente;
    
}
