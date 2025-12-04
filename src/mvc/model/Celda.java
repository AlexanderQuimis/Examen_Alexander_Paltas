package mvc.model;

public class Celda {
    private boolean esMina;
    private boolean revelada;
    private boolean marcada;
    private int minasAlrededor;

    public boolean esMina() { return esMina; }
    public void setMina(boolean v) { this.esMina = v; }

    public boolean estaRevelada() { return revelada; }
    public void setRevelada(boolean v) { this.revelada = v; }

    public boolean estaMarcada() { return marcada; }
    public void setMarcada(boolean v) { this.marcada = v; }

    public int getMinasAlrededor() { return minasAlrededor; }
    public void setMinasAlrededor(int v) { this.minasAlrededor = v; }
}
