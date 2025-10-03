package co.edu.uniquindio.poo.veterinariajfx.model;


public class Perro extends Mascota {


    private Enum tamanho;
    private int nivelAdiestramineto;
    private int paseosDiarios;


    public Perro(Enum tamanho,int nivelAdiestramineto,int paseosDiarios,String nombre, Enum especie, String raza, int edad, String numIdentificacion, Propietario propietario) {
        super(nombre, especie, raza, edad, numIdentificacion, propietario);
        this.tamanho = tamanho;
        this.nivelAdiestramineto = nivelAdiestramineto;
        this.paseosDiarios = paseosDiarios;
    }

    public Enum getTamanho() {
        return tamanho;
    }

    public void setTamanho(Enum tamanho) {
        this.tamanho = tamanho;
    }

    public int getNivelAdiestramineto() {
        return nivelAdiestramineto;
    }

    public void setNivelAdiestramineto(int nivelAdiestramineto) {
        this.nivelAdiestramineto = nivelAdiestramineto;
    }

    public int getPaseosDiarios() {
        return paseosDiarios;
    }

    public void setPaseosDiarios(int paseosDiarios) {
        this.paseosDiarios = paseosDiarios;
    }
}
