package co.edu.uniquindio.poo.veterinariajfx.model;

public enum TipoConsulta {
    CONSULTAGENERAL(0),CONTROLRUTINARIO(1), URGENCIA(2),VACUNACION(3);

    private final int valor;

    TipoConsulta(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}