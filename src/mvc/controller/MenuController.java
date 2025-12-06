package mvc.controller;

import mvc.view.VistaConsola;
import mvc.model.Tablero;

public class MenuController {

    private VistaConsola vista;

    private int filas = 10;
    private int columnas = 10;
    private int minas = 10;

    private Tablero tableroActual;
    private BuscaminasController juegoActual;

    public MenuController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        boolean continuar = true;

        while (continuar) {
            vista.mostrarMenu();        
            int opcion = vista.pedirOpcion();

            switch (opcion) {
                case 1: 
                    iniciarNuevoJuego();
                    break;

                case 2: 
                    cargarPartida();
                    break;

                case 3:
                    guardarPartida();
                    break;

                case 4:
                    vista.mostrarMensaje("Saliendo...");
                    continuar = false;
                    break;

                default:
                    vista.mostrarMensaje("Opción inválida.");
            }
        }
    }

    private void iniciarNuevoJuego() {
        tableroActual = new Tablero(filas, columnas, minas);
        juegoActual = new BuscaminasController(vista, tableroActual);
        juegoActual.iniciar();
    }

    private void cargarPartida() {
        Tablero cargado = ArchivoJuego.cargar();
        if (cargado != null) {
            vista.mostrarMensaje("✅ Partida cargada correctamente.");
            tableroActual = cargado;
            juegoActual = new BuscaminasController(vista, tableroActual);
            juegoActual.iniciar();
        } else {
            vista.mostrarMensaje("⚠ No se pudo cargar la partida (archivo inexistente o corrupto).");
        }
    }

    private void guardarPartida() {
        if (tableroActual == null) {
            vista.mostrarMensaje("⚠ No hay partida en curso para guardar.");
            return;
        }
        ArchivoJuego.guardar(tableroActual);
        vista.mostrarMensaje("💾 Partida guardada correctamente.");
    }

   
}
