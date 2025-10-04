package backend.bloque04.entidades;

// importaciones
import lombok.*;

@Data // nos va a generar los getters y setters, y constructor
@NoArgsConstructor
@AllArgsConstructor
public class Libro {

    // Atributos
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private String genero;
}

