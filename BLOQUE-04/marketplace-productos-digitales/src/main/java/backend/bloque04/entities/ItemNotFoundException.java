package backend.bloque04.entities;

// imports

// anotaciones de lombok para generar getters, setters, constructores (vacío y con todos los atributos)
public class ItemNotFoundException extends Exception {
    public ItemNotFoundException() {

        
        super();
    }
    
    public ItemNotFoundException(String message) {
        super(message);
    }

    public ItemNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
