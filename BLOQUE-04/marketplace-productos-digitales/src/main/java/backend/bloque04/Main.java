package backend.bloque04;

// ejecutar para que funcione java -cp "target/marketplace-productos-digitales-1.0-SNAPSHOT.jar;target/dependency/*" backend.bloque04.Main

// imports
import java.util.*;
import backend.bloque04.services.Servicios;
import backend.bloque04.entities.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando programa...");
        
        // Mostrar cantidad de registros cargados

        Servicios servicio = new Servicios();
        // 
        List<ProductoDigital> CatalogoProductos = servicio.crearCatalogo("C:\\Users\\Usuario\\Desktop\\Nicole\\Facultad\\BACKEND\\porfatolio-backend\\BLOQUE-04\\marketplace-productos-digitales\\src\\main\\java\\backend\\bloque04\\resources\\productos.csv");
        System.out.println("Cantidad de productos cargados: " + CatalogoProductos.size());

        // Mostrar cantidad por tipo (EBOOK, APP, CURSOONLINE).
        HashMap<String, List<ProductoDigital>> productosPorTipo = servicio.agruparPorTipo(CatalogoProductos);
        // ahora mostramos la cantidad por tipo
        for (String tipo : productosPorTipo.keySet()) {
            System.out.println("Tipo: " + tipo + " - Cantidad: " + productosPorTipo.get(tipo).size());
        }

        // Listar Top 3 por precio final (descendente).


        // Calcular facturación simulada por tipo (suma de precioFinalExacto).
    }

}
