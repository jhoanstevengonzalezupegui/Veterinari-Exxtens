package co.edu.uniquindio.poo.veterinariajfx.model;


public enum CategoriaEdad {
    CACHORRO(0), JOVEN(1), ADULTO(2),SENIOR(3);

    private final int valor;

    CategoriaEdad(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}

