package backend.parcial.app;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.math.BigDecimal;

import backend.parcial.services.LegoSetsService;

public class Actions {

    /* 
     * Método que permite importar LegoSets desde un archivo CSV.
     * busca en un directorio archivos CSV que contengan la palabra "lego" 
     * y los carga en el sistema usando el servicio LegoSetsService.
     */
    public void importarLegoSets(AppContext context) {
        // Obtiene del contexto (AppContext) la URL donde están los archivos a importar
        var pathToImport = (URL) context.get("path");

        // Bloque try-with-resources: recorre todos los archivos dentro del directorio indicado
        try (var paths = Files.walk(Paths.get(pathToImport.toURI()))) {
            
            // Se filtran los archivos encontrados:
            // 1. Solo se toman archivos regulares (no directorios)
            // 2. Que terminen en ".csv"
            // 3. Luego se convierten a objetos File y se guardan en una lista
            var csvFiles = paths
                    .filter(Files::isRegularFile)               // solo archivos, no carpetas
                    .filter(path -> path.toString().endsWith(".csv")) // que terminen en ".csv"
                    .map(path -> path.toFile())                 // convertir Path → File
                    .toList();                                  // recolectar en lista

            // Se procesa la lista de archivos CSV:
            // 1. Busca el primer archivo cuyo nombre contenga la palabra "lego"
            // 2. Si lo encuentra → lo pasa al servicio para cargar lego sets
            // 3. Si no lo encuentra → lanza una excepción
            csvFiles.stream()
                    .filter(f -> f.getName().contains("lego"))     // buscar archivo con "lego" en el nombre
                    .findFirst()                                   // quedarse con el primero
                    .ifPresentOrElse(f -> {                        // si existe:
                        // Obtener el servicio de lego sets desde el contexto
                        var service = context.getService(LegoSetsService.class);
                        try {
                            // Insertar en bloque todos los lego sets del archivo CSV
                            service.bulkInsert(f);
                        } catch (IOException e) {
                            e.printStackTrace(); // manejar error de lectura del archivo
                        }
                    },
                    () -> {
                        // Si no se encontró ningún archivo válido, lanzar excepción
                        throw new IllegalArgumentException("⚠ Archivo inexistente");
                    });

        } catch (IOException | URISyntaxException e) {
            // Manejo de errores: problemas de acceso al archivo o conversión de URI
            e.printStackTrace();
        }
    }

    public void listarLegoSets(AppContext context) {
        var service = context.getService(LegoSetsService.class);

        // Recuperar todos los lego sets desde la BD
        var legoSets = service.getAll();

        if (legoSets.isEmpty()) {
            System.out.println("⚠ No hay sets de LEGO registrados en la base de datos.");
        } else {
            System.out.println("Lista de sets de LEGO:");
            legoSets.forEach(lego -> {
                System.out.printf(
                    "ID: %d | Producto ID: %d | Nombre: %s | Dificultad: %s | Piezas: %s | Rating: %.1f⭐ | Precio: $%.2f | Tema: %s | Grupo de Edad: %s | País: %s%n",
                    lego.getId(),
                    lego.getProdId(),
                    lego.getSetName(),
                    lego.getReviewDifficulty() != null ? lego.getReviewDifficulty() : "Sin definir",
                    lego.getPieceCount() != null ? lego.getPieceCount().toString() : "Desconocido",
                    lego.getStarRating() != null ? lego.getStarRating() : BigDecimal.ZERO,
                    lego.getListPrice() != null ? lego.getListPrice() : BigDecimal.ZERO,
                    lego.getTheme() != null ? lego.getTheme().getName() : "Desconocido",
                    lego.getAgeGroup() != null ? lego.getAgeGroup().getCode() : "Desconocido",
                    lego.getCountry() != null ? lego.getCountry().getName() : "Desconocido"
                );
            });
        }
    }

    // Buscar sets de Lego por edad ingresada por el usuario
    public void buscarLegoSetsPorEdad(AppContext context) {
        var service = context.getService(LegoSetsService.class); // Obtener el servicio de LegoSets desde el contexto
        var scanner = (java.util.Scanner) context.get("scanner"); // Obtener el scanner del contexto

        System.out.print("Ingrese la edad (número entero, por ejemplo: 8, 12, 18): ");
        int ageInput = scanner.nextInt(); // Leer la entrada del usuario y eliminar espacios en blanco

        if (ageInput < 0) {
            System.out.println("⚠ Entrada inválida. Por favor, ingrese una edad válida.");
            return;
        }

        // Obtener todos los sets de Lego
        var allLegoSets = service.getAll();

        // Filtrar sets que coincidan con la edad usando el método matchesAge
        var matchingLegoSets = allLegoSets.stream()
            .filter(lego -> lego.getAgeGroup() != null && lego.getAgeGroup().matchesAge(ageInput)) // filtrar por grupo de edad
            .toList();

        if (matchingLegoSets.isEmpty()) {
            System.out.printf("⚠ No se encontraron sets de LEGO para la edad %d años.%n", ageInput);
        } else {
            System.out.printf("📦 Sets de LEGO apropiados para %d años (%d encontrados):%n", ageInput, matchingLegoSets.size());
            matchingLegoSets.forEach(lego -> {
                System.out.printf(
                    "ID: %d | Producto ID: %d | Nombre: %s | Dificultad: %s | Piezas: %s | Rating: %.1f⭐ | Precio: $%.2f | Tema: %s | Grupo de Edad: %s | País: %s%n",
                    lego.getId(),
                    lego.getProdId(),
                    lego.getSetName(),
                    lego.getReviewDifficulty() != null ? lego.getReviewDifficulty() : "Sin definir",
                    lego.getPieceCount() != null ? lego.getPieceCount().toString() : "Desconocido",
                    lego.getStarRating() != null ? lego.getStarRating() : BigDecimal.ZERO,
                    lego.getListPrice() != null ? lego.getListPrice() : BigDecimal.ZERO,
                    lego.getTheme() != null ? lego.getTheme().getName() : "Desconocido",
                    lego.getAgeGroup() != null ? lego.getAgeGroup().getCode() : "Desconocido",
                    lego.getCountry() != null ? lego.getCountry().getName() : "Desconocido"
                );
            });
        }
    }
}
