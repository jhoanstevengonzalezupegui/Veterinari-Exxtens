package co.edu.uniquindio.poo.veterinariajfx.model;

public enum NivelPeligrosidad {
    INOFENSIVO(0), MEDIO(1), ALTO(2);

    private final int valor;

    NivelPeligrosidad(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}
