package mvc.controller;

import mvc.view.VistaConsola;

public class ControladorBuscaminas {

    private VistaConsola vista;
    public ControladorBuscaminas(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        boolean continuar = true;

        while (continuar) {
            vista.mostrarMenu();
            int opcion = vista.pedirOpcion();

            switch (opcion) {
                case 1:
                    vista.mostrarMensaje("Iniciando juego...");
                    break;

                case 2:
                    cambiarDificultad();
                    break;

                case 3:
                    vista.mostrarMensaje("Saliendo...");
                    continuar = false;
                    break;

                default:
                    vista.mostrarMensaje("Opción inválida.");
            }
        }
    }

    private void cambiarDificultad() {
        int op = vista.pedirDificultad();

        switch (op) {
            case 1: break;
            case 2: break;
            case 3: break;
            default:
                vista.mostrarMensaje("Opción inválida.");
        }

        vista.mostrarMensaje("Dificultad cambiada.");
    }
}
