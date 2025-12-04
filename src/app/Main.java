package app;

import mvc.controller.BuscaminasController;
import mvc.view.VistaConsola;

public class Main {
    public static void main(String[] args) {
        VistaConsola vista = new VistaConsola();
        BuscaminasController controller = new BuscaminasController(vista);
        controller.iniciar();
    }
}
