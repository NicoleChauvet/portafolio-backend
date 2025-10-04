package backend.bloque04.entities;

// imports
import lombok.*;

// anotaciones de lombok para generar getters, setters, constructores (vacío y con todos los atributos)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Etiqueta {
    private String nombre;

    // setter correcto (sobrescribe el generado por Lombok)
    public void setNombre(String nombre) {
        this.nombre = (nombre == null) ? null : nombre.toLowerCase(); // usar minusculas o mayusculas según convenga
    }
}
