package backend.parcial.app;

import backend.parcial.menu.Menu;
import backend.parcial.menu.ItemMenu;
import java.util.Scanner;
import java.net.URL;
import backend.parcial.services.LegoSetsService;

public class App {
    public static void main(String[] args) {
        // inicializar context global de la app como KEY VALUE, STRING: OBJECT
        AppContext context = AppContext.getInstance();

        // reemplaza T por AppContext como variable qeu recibe dinammicamente
        Menu<AppContext> menu = new Menu<>();

        // menu.setTitulo("Menu de Opciones para legos"); // capaz agregar atributo
        URL folderPath = App.class.getClassLoader().getResource("files");
        context.put("path", folderPath);
        context.registerService(LegoSetsService.class, new LegoSetsService());
        // context.registerService(EstiloArtisticoService.class, new EstiloArtisticoService());

        Actions actions = new Actions();
        menu.addOption(1, new ItemMenu<>(
            "Cargar sets de LEGO desde CSV", 
            actions::importarLegoSets
        ));

        menu.addOption(2, new ItemMenu<>(
            "Listar sets de LEGO de la BD", 
            actions::listarLegoSets
        ));

        menu.addOption(3, new ItemMenu<>(
            "Buscar set de Lego por edad ingresda por el usuario", 
            actions::buscarLegoSetsPorEdad
        ));

        // inicializamos un unico scanner en appContext
        Scanner sc = new Scanner(System.in);
        context.put("scanner", sc);    // preguntar sobre opciones del scanner

        menu.runMenu(context);
    }
}
