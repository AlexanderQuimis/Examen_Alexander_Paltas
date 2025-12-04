package mvc.controller;

import mvc.model.Tablero;
import mvc.model.Celda;
import mvc.view.VistaConsola;

public class BuscaminasController {

    private Tablero tablero;
    private VistaConsola vista;
    private boolean juegoTerminado;

    public BuscaminasController(VistaConsola vista) {
        this.vista = vista;
        this.tablero = new Tablero(8, 8, 10);
        this.juegoTerminado = false;
    }

    public void iniciar() {

        while (!juegoTerminado) {
            vista.mostrarTablero(tablero);

            int f = vista.pedirFila();
            int c = vista.pedirColumna();

            int op = vista.pedirOpcion();

            if (op == 1)
                revelar(f, c);
            else
                marcar(f, c);
        }
    }

    private void revelar(int f, int c) {
        Celda celda = tablero.getCelda(f, c);

        if (celda.esMina()) {
            vista.mensaje("💥 ¡BOOM! Perdiste.");
            celda.setRevelada(true);
            juegoTerminado = true;
            vista.mostrarTablero(tablero);
            return;
        }

        celda.setRevelada(true);
        vista.mensaje("✔ Casilla revelada.");
    }

    private void marcar(int f, int c) {
        Celda celda = tablero.getCelda(f, c);
        celda.setMarcada(true);
        vista.mensaje("🚩 Casilla marcada.");
    }
}
