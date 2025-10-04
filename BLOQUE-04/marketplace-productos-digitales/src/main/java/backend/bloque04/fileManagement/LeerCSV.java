package backend.bloque04.fileManagement;

import java.io.Reader;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReaderBuilder;

import backend.bloque04.entities.ProductoDigital;
import backend.bloque04.entities.App;
import backend.bloque04.entities.Ebook;
import backend.bloque04.entities.CursoOnline;
import backend.bloque04.entities.Etiqueta;

public class LeerCSV {
    public List<ProductoDigital> leerArchivoCSV(String ruta) {
        List<ProductoDigital> CatalogoProductos = new ArrayList<>();
        try {
            Path p = Path.of(ruta);
            try (Reader lector = Files.newBufferedReader(p, StandardCharsets.UTF_8)) {
                // indico que el separador es ;
                CSVParser parser = new CSVParserBuilder().withSeparator(';').build();
                try (CSVReader csvReader = new CSVReaderBuilder(lector).withCSVParser(parser).build()) {
                    // saltar encabezado
                    csvReader.readNext();

                    String[] linea;
                    while ((linea = csvReader.readNext()) != null) {
                        if (linea.length != 6) {
                            System.out.println("Linea invalida --> se ignora: " + java.util.Arrays.toString(linea));
                            continue;
                        }
                        // sku0;tipo1;nombre2;precioBase3;extra4;etiquetas5
                        String sku = linea[0].trim();
                        String tipo = linea[1].trim().toUpperCase(); // lo paso a mayusculas para evitar problemas
                        String nombre = linea[2].trim().toLowerCase();
                        double precioBase = Double.parseDouble(linea[3].trim());
                        String extra = linea[4].trim();
                        // como las etiquetas vienen separadas por | las separo, y cargo una por una en una lista
                        String[] etiquetasArray = linea[5].trim().split("\\|");
                        List<Etiqueta> etiquetas = new ArrayList<>();
                        for (String t : etiquetasArray) etiquetas.add(new Etiqueta(t.trim()));

                        switch (tipo) {
                            case "APP":
                                CatalogoProductos.add(new App(sku, nombre, precioBase, etiquetas, extra));
                                break;
                            case "EBOOK":
                                CatalogoProductos.add(new Ebook(sku, nombre, precioBase, etiquetas, Integer.parseInt(extra)));
                                break;
                            case "CURSO":
                                CatalogoProductos.add(new CursoOnline(sku, nombre, precioBase, etiquetas, Integer.parseInt(extra)));
                                break;
                            default:
                                System.out.println("Tipo desconocido: " + tipo + " -> se ignora linea");
                                break;
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            e.printStackTrace();
        }
        return CatalogoProductos;
    }
}
