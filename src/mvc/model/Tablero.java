package mvc.model;

import java.util.Random;

public class Tablero {

    private Celda[][] celdas;
    private int filas;
    private int columnas;
    private int minas;

    public Tablero(int filas, int columnas, int minas) {
        this.filas = filas;
        this.columnas = columnas;
        this.minas = minas;
        inicializar();
    }

    private void inicializar() {
        celdas = new Celda[filas][columnas];

        for (int i = 0; i < filas; i++)
            for (int j = 0; j < columnas; j++)
                celdas[i][j] = new Celda();

        colocarMinas();
        contarVecinos();
    }

    private void colocarMinas() {
        Random r = new Random();
        int colocadas = 0;

        while (colocadas < minas) {
            int f = r.nextInt(filas);
            int c = r.nextInt(columnas);

            if (!celdas[f][c].esMina()) {
                celdas[f][c].setMina(true);
                colocadas++;
            }
        }
    }

    private void contarVecinos() {
        for (int f = 0; f < filas; f++)
            for (int c = 0; c < columnas; c++) {
                if (!celdas[f][c].esMina()) {
                    int n = contarMinasAledañas(f, c);
                    celdas[f][c].setMinasAlrededor(n);
                }
            }
    }

    private int contarMinasAledañas(int F, int C) {
        int count = 0;

        for (int f = F-1; f <= F+1; f++)
            for (int c = C-1; c <= C+1; c++)
                if (f >= 0 && f < filas && c >= 0 && c < columnas)
                    if (celdas[f][c].esMina())
                        count++;

        return count;
    }

    public Celda getCelda(int f, int c) {
        return celdas[f][c];
    }

    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
}
