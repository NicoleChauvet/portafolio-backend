package backend.bloque04.entidades;

// importaciones
import lombok.*;


@EqualsAndHashCode(callSuper = true)
@Getter
@Setter
@ToString(callSuper = true)
public class Maritimo extends Viaje {
    private int cantidadContenedores; 
    private double costoPorKilo; 
    private double pesoTransportado;

    public Maritimo() {
        super();
    }

    public Maritimo(String codigo, int nroReserva, double precio, int tipo, Cliente cliente, int cantidadContenedores, double costoPorKilo, double pesoTransportado) {
        super(codigo, nroReserva, precio, tipo, cliente);
        this.cantidadContenedores = cantidadContenedores;
        this.costoPorKilo = costoPorKilo;
        this.pesoTransportado = pesoTransportado;
    }

    public float costoTotal() {
        return (float) (this.costoPorKilo * this.pesoTransportado);
    }

}
