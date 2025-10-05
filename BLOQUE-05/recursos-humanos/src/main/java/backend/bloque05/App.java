package backend.bloque05;


// importaciones
import backend.bloque05.services.*;
import backend.bloque05.entities.*;
import backend.bloque05.file.*;

public class App {
    public static void main(String[] args) {
        
        System.out.println("----- INICIO DEL PROGRAMA -----");
        
        // crear instancia de MisCategorias con las categoria que manejamos actualmente
        MisCategorias categoriasVigentes = new MisCategorias();
        categoriasVigentes.agregarCategoria(new Categoria(){{setNombre("A"); setCoeficiente(1.2);}});
        categoriasVigentes.agregarCategoria(new Categoria(){{setNombre("B"); setCoeficiente(1.0);}});
        categoriasVigentes.agregarCategoria(new Categoria(){{setNombre("C"); setCoeficiente(0.9);}});

        // leer archivo CSV y obtener lista de empleados
        String rutaArchivo = "C:\\Users\\Usuario\\Desktop\\Nicole\\Facultad\\BACKEND\\porfatolio-backend\\BLOQUE-05\\recursos-humanos\\src\\main\\java\\backend\\bloque05\\data\\empleados.csv";
        LeerCSV lector = new LeerCSV();
        var listaEmpleados = lector.leerEmpleados(rutaArchivo, categoriasVigentes);

        System.out.println("Se mostraran los informees pedidos a continuacion:");
        // mostramos los informes pedidos
        // 1. Informar el mayor y menor sueldo por tipo y categoría mostrando todos los datos de cada Empleado.
        System.out.println("1. Informar el mayor y menor sueldo por tipo y categoría mostrando todos los datos de cada Empleado.");
        Informes informes = new Informes();
        informes.mayorYMenorSueldoPorTipoYCategoria(listaEmpleados);

        // 2. Total de sueldos por tipo de empleado.
        System.out.println("2. Total de sueldos por tipo de empleado.");
        informes.totalSueldosPorTipoEmpleado(listaEmpleados);

        // 3. Porcentaje de salarios de empleados contratados sobre el total de salarios general.
        System.out.println("3. Porcentaje de salarios de empleados contratados sobre el total de salarios general.");
        informes.porcentajeSalariosContratadosSobreTotal(listaEmpleados);

        // 4. Antigüedad promedio de empleados permanentes.
        System.out.println("4. Antigüedad promedio de empleados permanentes.");
        informes.antiguedadPromedioEmpleadosPermanentes(listaEmpleados);


        System.out.println("----- FIN DEL PROGRAMA -----");

    }
}
