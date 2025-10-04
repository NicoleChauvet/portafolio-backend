package backend.bloque04;

// importaciones
import backend.bloque04.entidades.*;
import backend.bloque04.ManejoArchivos.LeerCSV;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        System.out.println("Gestion Logistica de Viajes");
        System.out.println("---------------------------");

        // leemos el archivo CSV
        LeerCSV datos = new LeerCSV();
        datos.leerArchivoCSV("C:\\Users\\Usuario\\Desktop\\Nicole\\Facultad\\BACKEND\\porfatolio-backend\\BLOQUE-04\\Gestion-Viajes\\src\\main\\java\\backend\\bloque04\\recursos\\viajes.csv");

        // mostramos por pantalla los clientes leidos y su cantidad
        System.out.println("Clientes leidos:");
        datos.getClientesMap().forEach((cuit, cliente) -> System.out.println(cliente));
        System.out.println("Cantidad de clientes leidos: " + datos.getClientesMap().size());

        // solicitamos que tipo de viaje queremos mostrar y su cantidad
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el tipo de viaje a mostrar (1=Aéreo, 2=Terrestre, 3=Marítimo): ");
        int tipoViaje = scanner.nextInt();
        System.out.println("Viajes del tipo seleccionado:");
        datos.getViajesList().stream()
                .filter(viaje -> viaje.getTipo() == tipoViaje)
                .forEach(System.out::println);
        System.out.println("Cantidad de viajes del tipo seleccionado: " + 
                datos.getViajesList().stream()
                .filter(viaje -> viaje.getTipo() == tipoViaje)
                .count());

        scanner.close();

        // ahora vamos a mostrar diferentes datos
        // cantidad total de pasajeros transportados terrestres
        System.out.println("Cantidad total de pasajeros transportados en viajes terrestres:" +
        datos.getViajesList().stream()
                .filter(viaje -> viaje instanceof Terrestre)
                .mapToInt(viaje -> ((Terrestre) viaje).getCantidadPasajeros())
                .sum());
        // cantidad total de millas acumuladas en viajes aereos
        System.out.println("Cantidad total de millas acumuladas en viajes aéreos:" +
        datos.getViajesList().stream()
                .filter(viaje -> viaje instanceof Aereo)
                .mapToInt(viaje -> ((Aereo) viaje).getMillasAcumuladas())
                .sum());
        // cantidad total de contenedores transportados en viajes maritimos
        System.out.println("Cantidad total de contenedores transportados en viajes marítimos:" +
        datos.getViajesList().stream()
                .filter(viaje -> viaje instanceof Maritimo)
                .mapToInt(viaje -> ((Maritimo) viaje).getCantidadContenedores())
                .sum());
        // costo acumulado total de viajes maritimos que transporten 5 o mas contenedores
        System.out.println("Costo acumulado total de viajes marítimos que transporten 5 o más contenedores:" +
        datos.getViajesList().stream()
                .filter(viaje -> viaje instanceof Maritimo)
                .map(viaje -> (Maritimo) viaje)
                .filter(maritimo -> maritimo.getCantidadContenedores() >= 5)
                .mapToDouble(Maritimo::costoTotal)
                .sum());
        System.out.println("Fin del programa.");
        System.out.println("---------------------------");




    }
}
