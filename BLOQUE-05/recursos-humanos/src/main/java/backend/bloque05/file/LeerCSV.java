package backend.bloque05.file;

// importaciones
import backend.bloque05.entities.*;
import backend.bloque05.services.MisCategorias;

import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.opencsv.CSVReader;
import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReaderBuilder;

public class LeerCSV {

    public List<Empleado> leerEmpleados(String rutaArchivo, MisCategorias misCategorias) {
        // creamos la instancia de la lista de empleados
        List<Empleado> empleados = new ArrayList<>();

        // empiezo con la lectutra del archivo
        try {
            Path p = Path.of(rutaArchivo); // creo el path al ser un String
            // ahora creo el lector del archivo usando la libreria de opencsv
            Reader lector = Files.newBufferedReader(p, StandardCharsets.UTF_8);
            // indico que el separador es ;
            CSVParser parser = new CSVParserBuilder().withSeparator(',').build();
            // ahora creo el lector de CSV y le paso el parser 
            CSVReader csvReader = new CSVReaderBuilder(lector).withCSVParser(parser).build();

            // saltamos el encabezado
            csvReader.readNext();

            // y ahora empieza la logica de lectura
            String[] linea; // array de String para guardar cada linea leida
            while ((linea = csvReader.readNext()) != null) {
                // primero verificamos que la linea tenga la cantidad correcta de campos
                if (linea.length != 6) {
                    System.out.println("Linea con cantidad incorrecta de campos: " + String.join(";", linea));
                    continue; // saltar a la siguiente linea
                }

                // legajo[0],nombre[1],tipo[2],categoria[3],fecha[4],montoBase[5]
                // ejemplo: 1001,Paula Pérez,PERMANENTE,B,2009-07-18,100798
                int legajo = Integer.parseInt(linea[0].trim());
                String nombre = linea[1].trim();
                String tipo = linea[2].trim().toUpperCase(); // lo paso a mayusculas para evitar problemas
                String nomCategoria = linea[3].trim().toUpperCase(); // idem
                String fecha = linea[4].trim();
                LocalDate fechaLocalDate = LocalDate.parse(fecha); // convierto el String a LocalDate
                double montoBase = Double.parseDouble(linea[5].trim());

                // ahora hacemos una serie de validaciones 
                // 1. que la categoria exista
                if (misCategorias.obtenerCategoria(nomCategoria) == null) {
                    System.out.println("(x) Categoria inexistente: Empleado no valido");
                    continue; // saltar a la siguiente linea
                } 
                // 2. que el tipo de empleado sea correcto
                if (!tipo.equals("PERMANENTE") && !tipo.equals("CONTRATADO")) {
                    System.out.println("(x) Tipo de empleado incorrecto: Empleado no valido");
                    continue; // saltar a la siguiente linea
                }
                // 3. que la fecha no sea futura
                if (fechaLocalDate.isAfter(LocalDate.now())) {
                    System.out.println("(x) Fecha de ingreso/contratacion futura: Empleado no valido");
                    continue; // saltar a la siguiente linea
                }

                // si paso todas las validaciones, creamos el empleado
                Empleado empleado;
                if (tipo.equals("PERMANENTE")) {
                    empleado = new EmpleadoPermanente(legajo, nombre, montoBase, misCategorias.obtenerCategoria(nomCategoria), fechaLocalDate);
                } else {
                    empleado = new EmpleadoContratado(legajo, nombre, montoBase, misCategorias.obtenerCategoria(nomCategoria), fechaLocalDate);
                }

                // y lo agregamos a la lista
                empleados.add(empleado);
    
            }

            System.out.println("Lectura de empleados finalizada. Total empleados leidos: " + empleados.size());
            return empleados;

        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return empleados; // retornar la lista vacia en caso de error
        }



    }
    
}
