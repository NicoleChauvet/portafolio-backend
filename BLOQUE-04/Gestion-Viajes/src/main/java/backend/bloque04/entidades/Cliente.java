package backend.bloque04.entidades;

// importaciones
import lombok.*;

@Data // nos va a generar los getters y setters, y constructor
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {
    private String nombreEmpresa;
    private String cuit;
}
