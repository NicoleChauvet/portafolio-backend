package backend.bloque05.services;

// importaciones
import backend.bloque05.entities.*;
import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;


// esta clase no tendra atributos, solo metodos
public class Informes {
    
    // 1. Informar el mayor y menor sueldo por tipo y categoría mostrando todos los datos de cada Empleado.
    public void mayorYMenorSueldoPorTipoYCategoria(List<Empleado> empleados) {
        // usamos la API DE STREAMS
        empleados.stream()
            .collect(Collectors.groupingBy(e -> e.getClass().getSimpleName() + "-" + e.getCategoria().getNombre()))
            .forEach((tipoYCategoria, listaEmpleados) -> {
                Empleado mayorSueldo = listaEmpleados.stream().max(Comparator.comparingDouble(Empleado::calcularSueldo)).orElse(null);
                Empleado menorSueldo = listaEmpleados.stream().min(Comparator.comparingDouble(Empleado::calcularSueldo)).orElse(null);
                
                System.out.println("Tipo y Categoría: " + tipoYCategoria);
                System.out.println("Mayor Sueldo: " + (mayorSueldo != null ? mayorSueldo : "N/A"));
                System.out.println("Menor Sueldo: " + (menorSueldo != null ? menorSueldo : "N/A"));
                System.out.println();

            });


    }

    // 2. Total de sueldos por tipo de empleado.
    public void totalSueldosPorTipoEmpleado(List<Empleado> empleados) {
        empleados.stream()
            .collect(Collectors.groupingBy(e -> e.getClass().getSimpleName())) // tengamos en cuenta que un collector groupingBy agrupa por la clave que le pasemos y nos crea un Map
            .forEach((tipo, listaEmpleados) -> {
                double totalSueldos = listaEmpleados.stream().mapToDouble(Empleado::calcularSueldo).sum();
                System.out.println("Tipo: " + tipo + " - Total Sueldos: " + totalSueldos);
            });
    }

    // 3. Porcentaje de salarios de empleados contratados sobre el total de salarios general.
    public void porcentajeSalariosContratadosSobreTotal(List<Empleado> empleados) {
        double totalGeneral = empleados.stream().mapToDouble(Empleado::calcularSueldo).sum();
        double totalContratados = empleados.stream()
            .filter(e -> e instanceof EmpleadoContratado)
            .mapToDouble(Empleado::calcularSueldo)
            .sum();
        
        double porcentaje = (totalGeneral == 0) ? 0 : (totalContratados / totalGeneral) * 100;
        System.out.printf("Porcentaje de salarios de empleados contratados sobre el total: %.2f%%\n", porcentaje);
    }
    
    // 4. Antigüedad promedio de empleados permanentes.
    public void antiguedadPromedioEmpleadosPermanentes(List<Empleado> empleados) {
        List<EmpleadoPermanente> permanentes = empleados.stream()
            .filter(e -> e instanceof EmpleadoPermanente)
            .map(e -> (EmpleadoPermanente) e)
            .collect(Collectors.toList());
        
        double antiguedadPromedio = permanentes.stream()
            .mapToInt(EmpleadoPermanente::calcularAntiguedad)
            .average()
            .orElse(0);
        
        System.out.printf("Antigüedad promedio de empleados permanentes: %.2f años\n", antiguedadPromedio);
    }
}
