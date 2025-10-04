package backend.bloque04.entidades;

// importaciones
import lombok.*;
import java.util.ArrayList;
import java.util.Iterator;

@Data // nos va a generar los getters y setters, y constructor
@NoArgsConstructor
@AllArgsConstructor
public class Biblioteca {
    private ArrayList<Libro> libros;

    // metodos
    public  void agregarLibro(Libro libro){
        if (libro == null) {
            throw new IllegalArgumentException("El libro no puede ser nulo");
        }
        if (libros.contains(libro)) {
            System.out.println("El libro ya existe en la biblioteca: " + libro);
            return;
        }

        System.out.println("Agregando libro: " + libro);
        libros.add(libro);
    }

    public void listarLibros(){
        for (Libro libro : libros) {
            System.out.println(libro);
        }
    }

    public void buscarLibroPorAutor(String autor){
        Iterator<Libro> iterator = libros.iterator(); // crear un iterador para recorrer la lista
        while(iterator.hasNext()) { // mientras haya un siguiente elemento
            Libro libro = iterator.next(); // obtener el siguiente elemento
            if(libro.getAutor().equalsIgnoreCase(autor)){ // si el autor del libro es igual al autor buscado (ignorando mayusculas y minusculas)
                System.out.println(libro); // imprimir el libro
            }
        }
    }

    public void eliminarLibroPorTitulo(String titulo){
        Iterator<Libro> iterator = libros.iterator(); // crear un iterador para recorrer la lista
        while(iterator.hasNext()) { // mientras haya un siguiente elemento
            Libro libro = iterator.next(); // obtener el siguiente elemento
            if(libro.getTitulo().equalsIgnoreCase(titulo)){ // si el titulo del libro es igual al titulo buscado (ignorando mayusculas y minusculas)
                iterator.remove(); // eliminar el libro
                return; // salir del metodo
            }
        }
        System.out.println("No se encontró el libro con título: " + titulo); // si no se encontró el libro, imprimir mensaje
    }

    public float promedioAntiguedad() {
        Iterator<Libro> iterator = libros.iterator(); // crear un iterador para recorrer la lista
        int sumador = 0;
        int anioAcutal = java.time.Year.now().getValue(); // obtener el año actual

        if (libros.isEmpty()) { // si la lista esta vacia
            return (float) 0; // retornar 0
        }

        while(iterator.hasNext()) { // mientras haya un siguiente elemento
            Libro libro = iterator.next(); // obtener el siguiente elemento
            sumador += (anioAcutal - libro.getAnioPublicacion()); // sumar la antiguedad del libro al sumador

        }

        return (float) sumador / libros.size(); // retornar el promedio de antiguedad
    }


    
}
