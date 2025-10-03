package co.edu.uniquindio.poo.veterinariajfx.model;

public enum TipoHabitat {
    TERRESTRE(0), ACUATICO(1), MIXTO(2);

    private final int valor;

    TipoHabitat(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}
