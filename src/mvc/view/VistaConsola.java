package mvc.view;
import java.util.Scanner;
import mvc.model.Tablero;
import mvc.model.Celda;
public class VistaConsola {

    private Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("===== BUSCAMINAS =====");
        System.out.println("1. Iniciar juego");
        System.out.println("2. Cambiar dificultad");
        System.out.println("3. Salir");
    }

    public int pedirOpcion() {
        System.out.print("Selecciona una opción: ");
        return scanner.nextInt();
    }

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }

    public int pedirDificultad() {
        System.out.println("===== DIFICULTAD =====");
        System.out.println("1. Fácil (8x8)");
        System.out.println("2. Medio (12x12)");
        System.out.println("3. Difícil (16x16)");
        System.out.print("Opción: ");
        return scanner.nextInt();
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
        return scanner.nextInt();
    }

    public int pedirColumna() {
        System.out.print("Columna: ");
        return scanner.nextInt();
    }

    public int pedirOpcionjuego() {
        System.out.print("1. Revelar");
        System.out.print("2. Marcar");
        System.out.print("Opción: ");
        return scanner.nextInt();
    }

    public void mensaje(String m) {
        System.out.println(m);
    }
}
