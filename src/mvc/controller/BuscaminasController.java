package mvc.controller;

import mvc.model.Tablero;
import mvc.model.Celda;
import mvc.view.VistaConsola;
import mvc.controller.ArchivoJuego;

public class BuscaminasController {

    private Tablero tablero;
    private VistaConsola vista;
    private boolean juegoTerminado;

    public BuscaminasController(VistaConsola vista, Tablero tablero) {
        this.vista = vista;
        this.tablero = tablero;
        this.juegoTerminado = false;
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
                    iniciarJuegoInteractivo();
                    break;

                case 3:
                    guardarPartida();
                    vista.mostrarMensaje("Partida guardada con éxito.");
                    break;

                case 4:
                    vista.mostrarMensaje("Saliendo del juego...");
                    continuar = false;
                    break;

                default:
                    vista.mostrarMensaje("Opción inválida.");
            }
        }
    }


    // INICIAR UN JUEGO NUEVO
    private void iniciarNuevoJuego() {
        this.juegoTerminado = false;
        iniciarJuegoInteractivo();
    }


    // Loop del juego

    private void iniciarJuegoInteractivo() {

        while (!juegoTerminado) {

            vista.mostrarTablero(tablero);

            int f = vista.pedirFila();
            int c = vista.pedirColumna();

            int op = vista.pedirOpcion(); // 1 = revelar, 2 = marcar

            if (op == 1)
                revelar(f, c);
            else if (op == 2)
                marcar(f, c);
            else
                vista.mensaje("Opción inválida.");
        }
    }


    // Revelar celda

    private void revelar(int f, int c) {
        Celda celda = tablero.getCelda(f, c);

        if (celda.estaMarcada()) {
            vista.mensaje("No puedes revelar una casilla marcada.");
            return;
        }

        if (celda.esMina()) {
            celda.setRevelada(true);
            vista.mensaje("💥 ¡BOOM! Has perdido.");
            juegoTerminado = true;
            vista.mostrarTablero(tablero);
            return;
        }

        celda.setRevelada(true);
        vista.mensaje("✔ Casilla revelada.");
    }


    //  Marcar y desmarcar

    private void marcar(int f, int c) {
        Celda celda = tablero.getCelda(f, c);

        if (celda.estaRevelada()) {
            vista.mensaje("No puedes marcar una casilla ya revelada.");
            return;
        }

        celda.setMarcada(!celda.estaMarcada());
        vista.mensaje(celda.estaMarcada() ? " Casilla marcada." : " Casilla desmarcada.");
    }


    // Guardar

    public void guardarPartida() {
        ArchivoJuego.guardar(tablero);
    }

    public void cargarPartida() {
        Tablero cargado = ArchivoJuego.cargar();
        if (cargado != null) {
            this.tablero = cargado;
            this.juegoTerminado = false;
            vista.mostrarMensaje("Partida cargada correctamente.");
        } else {
            vista.mostrarMensaje("No se pudo cargar la partida.");
        }
    }

}
