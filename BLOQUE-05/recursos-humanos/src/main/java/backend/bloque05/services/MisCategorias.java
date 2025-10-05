package backend.bloque05.services;

// importaciones
import backend.bloque05.entities.Categoria;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.HashMap;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MisCategorias {
    Map<String, Categoria> categorias = new HashMap<>();

    public void agregarCategoria(Categoria categoria) {
        categorias.put(categoria.getNombre(), categoria);
    }

    public Categoria obtenerCategoria(String nombre) {
        return categorias.get(nombre);
    }


    
}
