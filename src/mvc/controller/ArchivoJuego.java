package mvc.controller;

import java.io.*;
import mvc.model.Tablero;
import mvc.model.Celda;

public class ArchivoJuego {

    private static final String RUTA = "partida.dat";

    // GUARDAR PARTIDA
    public static void guardar(Tablero tablero) {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(RUTA))) {

            out.writeInt(tablero.getFilas());
            out.writeInt(tablero.getColumnas());

            // Guardar cada celda
            for (int f = 0; f < tablero.getFilas(); f++) {
                for (int c = 0; c < tablero.getColumnas(); c++) {

                    Celda cel = tablero.getCelda(f, c);

                    out.writeBoolean(cel.esMina());
                    out.writeBoolean(cel.estaRevelada());
                    out.writeBoolean(cel.estaMarcada());
                    out.writeInt(cel.getMinasAlrededor());
                }
            }

            System.out.println("Partida guardada correctamente.");

        } catch (IOException e) {
            System.out.println(" Error al guardar partida: " + e.getMessage());
        }
    }

    // CARGAR PARTIDA
    public static Tablero cargar() {
        try (DataInputStream in = new DataInputStream(new FileInputStream(RUTA))) {

            Tablero t = new Tablero(10, 10, 0);  


            for (int f = 0; f < 10; f++) {
                for (int c = 0; c < 10; c++) {

                    Celda cel = t.getCelda(f, c);

                    cel.setMina(in.readBoolean());
                    cel.setRevelada(in.readBoolean());
                    cel.setMarcada(in.readBoolean());
                    cel.setMinasAlrededor(in.readInt());
                }
            }

            System.out.println("Partida cargada correctamente.");
            return t;

        } catch (IOException e) {
            System.out.println("No existe partida guardada.");
            return null;
        }
    }
}
