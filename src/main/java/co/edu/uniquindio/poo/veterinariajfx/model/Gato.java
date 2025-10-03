package co.edu.uniquindio.poo.veterinariajfx.model;

class Gato extends Mascota {
    private boolean esIndoor;
    private int horasSuenoPromedio;
    private String nivelIndependencia;

    public Gato(String nombre, Enum especie, String raza, int edad, String numIdentificacion, Propietario propietario, boolean esIndoor, int horasSuenoPromedio, String nivelIndependencia) {
        super(nombre, especie, raza, edad, numIdentificacion, propietario);
        this.esIndoor = esIndoor;
        this.horasSuenoPromedio = horasSuenoPromedio;
        this.nivelIndependencia = nivelIndependencia;
    }

    public boolean isEsIndoor() {
        return esIndoor;
    }

    public void setEsIndoor(boolean esIndoor) {
        this.esIndoor = esIndoor;
    }

    public int getHorasSuenoPromedio() {
        return horasSuenoPromedio;
    }

    public void setHorasSuenoPromedio(int horasSuenoPromedio) {
        this.horasSuenoPromedio = horasSuenoPromedio;
    }

    public String getNivelIndependencia() {
        return nivelIndependencia;
    }

    public void setNivelIndependencia(String nivelIndependencia) {
        this.nivelIndependencia = nivelIndependencia;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Es Indoor: " + (esIndoor ? "Sí" : "No") +
                " | Horas de Sueño: " + horasSuenoPromedio +
                " | Independencia: " + nivelIndependencia;
    }
}
