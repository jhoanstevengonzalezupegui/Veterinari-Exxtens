package co.edu.uniquindio.poo.veterinariajfx.model;
public enum NivelAdiestramiento {
    BASICO(0), INTERMEDIO(1), AVANZADO(2);

    private final int valor;

    NivelAdiestramiento(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}

