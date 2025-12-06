package app;

import mvc.view.VistaConsola;
import mvc.controller.MenuController;

public class Main {
    public static void main(String[] args) {
        VistaConsola vista = new VistaConsola();
        MenuController menu = new MenuController(vista);
        menu.iniciar();
    }
}
