package co.edu.uniquindio.poo.veterinariajfx.model;

class Reptil extends Mascota {
    private TipoHabitat tipoHabitat;
    private double temperaturaOptima;
    private NivelPeligrosidad nivelPeligrosidad;

    public Reptil(String nombre, Enum especie, String raza, int edad, String numIdentificacion, Propietario propietario, TipoHabitat tipoHabitat, double temperaturaOptima, NivelPeligrosidad nivelPeligrosidad) {
        super(nombre, especie, raza, edad, numIdentificacion, propietario);
        this.tipoHabitat = tipoHabitat;
        this.temperaturaOptima = temperaturaOptima;
        this.nivelPeligrosidad = nivelPeligrosidad;
    }


    public TipoHabitat getTipoHabitat() {
        return tipoHabitat;
    }

    public void setTipoHabitat(TipoHabitat tipoHabitat) {
        this.tipoHabitat = tipoHabitat;
    }

    public double getTemperaturaOptima() {
        return temperaturaOptima;
    }

    public void setTemperaturaOptima(double temperaturaOptima) {
        this.temperaturaOptima = temperaturaOptima;
    }

    public NivelPeligrosidad getNivelPeligrosidad() {
        return nivelPeligrosidad;
    }

    public void setNivelPeligrosidad(NivelPeligrosidad nivelPeligrosidad) {
        this.nivelPeligrosidad = nivelPeligrosidad;
    }}
