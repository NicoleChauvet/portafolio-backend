package backend.bloque04.entidades;

// importaciones
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Getter
@Setter
@ToString(callSuper = true)
public class Terrestre extends Viaje {
    private int provinciasVisitadas;
    private int cantidadPasajeros;

    public Terrestre() {
        super();
    }

    public Terrestre(String codigo, int nroReserva, double precio, int tipo, Cliente cliente, int provinciasVisitadas, int cantidadPasajeros) {
        super(codigo, nroReserva, precio, tipo, cliente);
        this.provinciasVisitadas = provinciasVisitadas;
        this.cantidadPasajeros = cantidadPasajeros;
    }
    
}
