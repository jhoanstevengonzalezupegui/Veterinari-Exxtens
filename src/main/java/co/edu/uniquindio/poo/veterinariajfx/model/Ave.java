package co.edu.uniquindio.poo.veterinariajfx.model;

class Ave extends Mascota {
    private TipoPlumaje tipoPlumaje;
    private boolean capacidadVuelo;
    private int cantidadPalabrasImita;

    public Ave(String nombre, Enum especie, String raza, int edad, String numIdentificacion, Propietario propietario, TipoPlumaje tipoPlumaje, boolean capacidadVuelo, int cantidadPalabrasImita) {
        super(nombre, especie, raza, edad, numIdentificacion, propietario);
        this.tipoPlumaje = tipoPlumaje;
        this.capacidadVuelo = capacidadVuelo;
        this.cantidadPalabrasImita = cantidadPalabrasImita;
    }

    public TipoPlumaje getTipoPlumaje() {
        return tipoPlumaje;
    }

    public void setTipoPlumaje(TipoPlumaje tipoPlumaje) {
        this.tipoPlumaje = tipoPlumaje;
    }

    public boolean isCapacidadVuelo() {
        return capacidadVuelo;
    }

    public void setCapacidadVuelo(boolean capacidadVuelo) {
        this.capacidadVuelo = capacidadVuelo;
    }

    public int getCantidadPalabrasImita() {
        return cantidadPalabrasImita;
    }

    public void setCantidadPalabrasImita(int cantidadPalabrasImita) {
        this.cantidadPalabrasImita = cantidadPalabrasImita;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Plumaje: " + tipoPlumaje +
                " | Vuela: " + (capacidadVuelo ? "Sí" : "No") +
                " | Palabras que imita: " + cantidadPalabrasImita;
    }
}
