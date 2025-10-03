package co.edu.uniquindio.poo.veterinariajfx.model;

public enum TamanoPerro {
    PEQUENO(0), MEDIANO(1), GRANDE(2);

    private final int valor;

    TamanoPerro(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }}