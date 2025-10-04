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
        CatalogoProductos.sort((p1, p2) -> Double.compare(p2.precioFinalExacto(), p1.precioFinalExacto())); // ordeno de mayor a menor por precio final exacto
        System.out.println("Top 3 productos por precio final:");
        for (int i = 0; i < Math.min(3, CatalogoProductos.size()); i++) {
            ProductoDigital p = CatalogoProductos.get(i);
            System.out.println((i + 1) + ". " + p.getNombre() + " - Precio Final: $" + String.format("%.2f", p.precioFinalExacto()));
        }

        // Calcular facturación simulada por tipo (suma de precioFinalExacto).
        HashMap<String, Double> facturacionPorTipo = new HashMap<>();
        for (ProductoDigital producto : CatalogoProductos) {
            String tipo = producto.getClass().getSimpleName();
            facturacionPorTipo.put(tipo, facturacionPorTipo.getOrDefault(tipo, 0.0) + producto.precioFinalExacto());
        }
        System.out.println("Facturación simulada por tipo:");
        for (String tipo : facturacionPorTipo.keySet()) {
            System.out.println("Tipo: " + tipo + " - Facturación: $" + String.format("%.2f", facturacionPorTipo.get(tipo)));
        }
        
        // Implementar búsqueda por nombre (substring, case-insensitive).
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un término de búsqueda para el nombre del producto: ");
        String terminoBusqueda = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
        terminoBusqueda = terminoBusqueda.toLowerCase();
        System.out.println("Resultados de búsqueda para '" + terminoBusqueda + "':");
        boolean encontrado = false;
        for (ProductoDigital producto : CatalogoProductos) {
            if (producto == null || producto.getNombre() == null) continue;
            if (producto.getNombre().trim().toLowerCase().contains(terminoBusqueda)) {
                System.out.println("- " + producto.getNombre() + " (Tipo: " + producto.getClass().getSimpleName() + ", Precio Final: $" + String.format("%.2f", producto.precioFinalExacto()) + ")");
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron productos que coincidan con el término de búsqueda.");
        }

        // Agrupar por Etiqueta y, dado un Etiqueta, listar los SKUs asociados.
        HashMap<String, List<ProductoDigital>> productosPorEtiqueta = servicio.agruparPorEtiqueta(CatalogoProductos);
        System.out.println("Productos agrupados por etiqueta:");
        for (String etiqueta : productosPorEtiqueta.keySet()) {
            System.out.print("Etiqueta: " + etiqueta + " - SKUs: ");
            List<ProductoDigital> productos = productosPorEtiqueta.get(etiqueta); // recupero la lista de productos asociados a esa etiqueta
            List<String> skus = new ArrayList<>(); // lista para almacenar los skus
            for (ProductoDigital p : productos) { // recorro la lista de productos para obtener sus skus y agregarlos a la lista de skus
                skus.add(p.getSku());
            }
            System.out.println(String.join(", ", skus));
        }

        // Calcular el total de un carrito, con redondeo a dos decimales (lista de SKUs). Si falta alguno, lanzar ItemNotFoundException
        System.out.print("Ingrese los SKUs del carrito separados por comas: ");
        String inputCarrito = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
        String[] skusCarrito = inputCarrito.split(",");
        double totalCarrito = 0.0;
        try {
            for (String sku : skusCarrito) {
                String skuTrimmed = sku.trim().toUpperCase();
                boolean encontrado1 = false;
                for (ProductoDigital producto : CatalogoProductos) {
                    if (producto.getSku().equals(skuTrimmed)) {
                        totalCarrito += producto.precioFinalExacto();
                        encontrado1 = true;
                        break;
                    }
                }
                if (!encontrado1) {
                    throw new ItemNotFoundException("SKU no encontrado: " + skuTrimmed);
                }
            }
            System.out.println("Total del carrito: $" + String.format("%.2f", totalCarrito));
        } catch (ItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
        scanner.close();


    }

}
