package co.edu.uniquindio.poo.veterinariajfx.model;

public enum TipoPlumaje {
    COLORIDO(0), OPACO(1), BRILLANTE(2);

    private final int valor;

    TipoPlumaje(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}
