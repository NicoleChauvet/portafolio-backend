package backend.bloque04.entidades;

// importaciones
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Getter
@Setter
@ToString(callSuper = true)
public class Aereo extends Viaje {
    private int millasAcumuladas;
    private String codAerolinea;

    public Aereo() {
        super();
    }

    public Aereo(String codigo, int nroReserva, double precio, int tipo, Cliente cliente, int millasAcumuladas, String codAerolinea) {
        super(codigo, nroReserva, precio, tipo, cliente);
        this.millasAcumuladas = millasAcumuladas;
        this.codAerolinea = codAerolinea;
    }
    
}
