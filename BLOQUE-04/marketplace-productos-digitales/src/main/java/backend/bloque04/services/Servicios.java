package backend.bloque04.services;

import backend.bloque04.fileManagement.LeerCSV;
import backend.bloque04.entities.*;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class Servicios {
    public List<ProductoDigital> crearCatalogo(String ruta) {
        LeerCSV lector = new LeerCSV();
        return lector.leerArchivoCSV(ruta);
    }

    public HashMap<String, List<ProductoDigital>> agruparPorTipo(List<ProductoDigital> catalogo) {
        HashMap<String, List<ProductoDigital>> mapa = new HashMap<>();
        if (catalogo == null) return mapa;

        for (ProductoDigital producto : catalogo) {
            if (producto == null) continue;
            String tipo = producto.getClass().getSimpleName(); // primero obtenemos tipo real de la clase y despues obtenemos su nombre (para poder depender del tipo de objeto en si) 
            mapa.computeIfAbsent(tipo, k -> new ArrayList<>()).add(producto); // este metodo lo que hace es, obtener en el mapa la lista asociada al tipo, sino existe crearla, y despues agregar el producto
        }
        return mapa;
    }

    public HashMap<String, List<ProductoDigital>> agruparPorEtiqueta(List<ProductoDigital> catalogo) {
        HashMap<String, List<ProductoDigital>> mapa = new HashMap<>();
        if (catalogo == null) return mapa;

        for (ProductoDigital producto : catalogo) {
            if (producto == null || producto.getEtiquetas() == null) continue;
            for (Etiqueta etiqueta : producto.getEtiquetas()) {
                if (etiqueta == null || etiqueta.getNombre() == null) continue;
                String raw = etiqueta.getNombre().toLowerCase();
                String[] parts = raw.split("\\|");
                for (String p : parts) {
                    String clave = p.trim();
                    if (clave.isEmpty()) continue;
                    mapa.computeIfAbsent(clave, k -> new ArrayList<>()).add(producto);
                }
            }
        }
        return mapa;
    }
}
