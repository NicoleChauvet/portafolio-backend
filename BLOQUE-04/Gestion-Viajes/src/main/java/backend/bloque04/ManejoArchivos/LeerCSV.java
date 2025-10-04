package backend.bloque04.ManejoArchivos;

// importaciones
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import backend.bloque04.entidades.*;
import java.util.ArrayList;
import lombok.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeerCSV {
    private HashMap<String, Cliente> clientesMap = new HashMap<>();
    private ArrayList<Viaje> viajesList = new ArrayList<>();

    public void leerArchivoCSV(String rutaArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            br.readLine(); // saltar la primera linea (cabecera)
            String line;
            // leer cada linea del archivo
            while ((line = br.readLine()) != null) {
                String[] linea = line.split(";");
                // codigo0;nroReserva1;precio2;tipoViaje3;millasAcumuladas4;codAerolinea5;provinciasVisitadas6;
                // cantidadPasajeros7;cantidadContenedores8;costoPorKilo9;pesoTransportado10;nombreEmpresa11;cuit12

                // crear un cliente por cada linea
                Cliente cliente = new Cliente(linea[11], linea[12]);
                // agregar el cliente al mapa, usando el cuit como clave
                clientesMap.put(cliente.getCuit(), cliente);

                // ahora creamos el viaje, pero dependiendo del tipo de viaje (1=Aéreo, 2=Terrestre, 3=Marítimo)
                // // codigo, nroReserva, precio, tipo, cliente
                switch (Integer.parseInt(linea[3])) {
                    case 1:
                        Aereo viajeAereo = new Aereo(
                            linea[0],
                            Integer.parseInt(linea[1]),
                            Double.parseDouble(linea[2]),
                            Integer.parseInt(linea[3]),
                            cliente,
                            Integer.parseInt(linea[4]),
                            linea[5]
                        );
                        viajesList.add(viajeAereo);
                        break;

                    case 2:
                        Terrestre viajeTerrestre = new Terrestre(
                            linea[0],
                            Integer.parseInt(linea[1]),
                            Double.parseDouble(linea[2]),
                            Integer.parseInt(linea[3]),
                            cliente,
                            Integer.parseInt(linea[6]),
                            Integer.parseInt(linea[7])
                        );
                        viajesList.add(viajeTerrestre);
                        break;

                    case 3:
                        Maritimo viajeMaritimo = new Maritimo(
                            linea[0],
                            Integer.parseInt(linea[1]),
                            Double.parseDouble(linea[2]),
                            Integer.parseInt(linea[3]),
                            cliente,
                            Integer.parseInt(linea[8]),
                            Double.parseDouble(linea[9]),
                            Double.parseDouble(linea[10])
                        );
                        viajesList.add(viajeMaritimo);
                        break;

                    default:
                        System.out.println("Tipo de viaje no reconocido: " + linea[3]);
                        break;
                }
            }
            System.out.println("Clientes cargados: " + clientesMap.size());
        } catch (Exception e) {
            e.printStackTrace();

        }
    }
}