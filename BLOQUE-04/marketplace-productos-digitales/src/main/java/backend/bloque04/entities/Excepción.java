package backend.bloque04.entities;

// imports
import lombok.*;

// anotaciones de lombok para generar getters, setters, constructores (vacío y con todos los atributos)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Excepción {
    private String excepcion = "ItemNotFoundException";
}
