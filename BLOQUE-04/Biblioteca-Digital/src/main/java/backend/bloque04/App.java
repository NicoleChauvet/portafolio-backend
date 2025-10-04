package backend.bloque04;

// importaciones
import backend.bloque04.entidades.*;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        // creamos la biblioteca 
        Biblioteca biblioteca = new Biblioteca(new ArrayList<Libro>());

        // cargamos un par de libros
        biblioteca.agregarLibro(new Libro("Ficciones", "Jorge Luis Borges", 1944, "Cuento"));
        biblioteca.agregarLibro(new Libro("El Aleph", "Jorge Luis Borges", 1949, "Cuento"));
        biblioteca.agregarLibro(new Libro("Rayuela", "Julio Cortázar", 1963, "Novela"));
        biblioteca.agregarLibro(new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "Realismo Mágico"));
        biblioteca.agregarLibro(new Libro("La invención de Morel", "Adolfo Bioy Casares", 1940, "Ciencia ficción"));
        biblioteca.agregarLibro(new Libro("La ciudad y los perros", "Mario Vargas Llosa", 1963, "Novela"));
        biblioteca.agregarLibro(new Libro("La casa de los espíritus", "Isabel Allende", 1982, "Realismo Mágico"));
        biblioteca.agregarLibro(new Libro("Fundación", "Isaac Asimov", 1951, "Ciencia ficción"));

        // probamos todas los metodos de biblioteca

        System.out.println("----- LISTA DE LIBROS -----");
        biblioteca.listarLibros();

        System.out.println("----- BUSCAR LIBRO POR AUTOR: Jorge Luis Borges -----");
        biblioteca.buscarLibroPorAutor("Jorge Luis Borges");

        System.out.println("----- ELIMINAR LIBRO POR TITULO: Rayuela -----");
        biblioteca.eliminarLibroPorTitulo("Rayuela");

        System.out.println("----- LISTA DE LIBROS ACTUALIZADA -----");
        biblioteca.listarLibros();

        System.out.println("----- PROMEDIO DE ANTIGUEDAD DE LOS LIBROS -----");
        System.out.println(biblioteca.promedioAntiguedad() + " años");



    }
}
