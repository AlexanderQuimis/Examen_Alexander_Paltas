package mvc.view;

import java.util.Scanner;
import mvc.model.Tablero;
import mvc.model.Celda;

public class VistaConsola {

    private Scanner scanner = new Scanner(System.in);

    private void limpiarBuffer() {
        if (scanner.hasNextLine()) scanner.nextLine();
    }

    public void mostrarMenu() {
        System.out.println("===== BUSCAMINAS =====");
        System.out.println("1. Iniciar nuevo juego");
        System.out.println("2. Cargar partida");
        System.out.println("3. Guardar partida");
        System.out.println("5. Salir");
    }

    public int pedirOpcion() {
        System.out.print("Selecciona una opción: ");
        int op = scanner.nextInt();
        limpiarBuffer();
        return op;
    }

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }


    public void mostrarTablero(Tablero t) {
        System.out.println("\n   TABLERO");

        for (int f = 0; f < t.getFilas(); f++) {
            for (int c = 0; c < t.getColumnas(); c++) {

                Celda celda = t.getCelda(f, c);

                if (!celda.estaRevelada() && !celda.estaMarcada())
                    System.out.print("[-]");

                else if (celda.estaMarcada())
                    System.out.print("[F]");

                else if (celda.esMina())
                    System.out.print("[*]");

                else
                    System.out.print("[" + celda.getMinasAlrededor() + "]");
            }
            System.out.println();
        }
    }

    public int pedirFila() {
        System.out.print("Fila: ");
        int fila = scanner.nextInt();
        limpiarBuffer();
        return fila;
    }

    public int pedirColumna() {
        System.out.print("Columna: ");
        int col = scanner.nextInt();
        limpiarBuffer();
        return col;
    }

    public int pedirOpcionjuego() {
        System.out.println("===== ACCIÓN =====");
        System.out.println("1. Revelar");
        System.out.println("2. Marcar");
        System.out.print("Opción: ");

        int op = scanner.nextInt();
        limpiarBuffer();
        return op;
    }

    public void mensaje(String m) {
        System.out.println(m);
    }
}
