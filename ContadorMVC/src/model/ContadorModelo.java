package model;

public class ContadorModelo {
    private int contador;

    public ContadorModelo() {
        this.contador = 0;
    }

    public void incrementar() {
        contador++;
    }

    public void resetar() {
        contador = 0;
    }

    public int getContador() {
        return contador;
    }
}
