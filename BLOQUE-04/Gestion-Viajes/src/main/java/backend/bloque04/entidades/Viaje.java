package backend.bloque04.entidades;

// importaciones
import lombok.*;

@Data // nos va a generar los getters y setters, y constructor
@NoArgsConstructor
@AllArgsConstructor
public abstract class Viaje {
    protected String codigo;
    protected int nroReserva;
    protected double precio; 
    protected int tipo; // (1=Aéreo, 2=Terrestre, 3=Marítimo)
    protected Cliente cliente;

}
