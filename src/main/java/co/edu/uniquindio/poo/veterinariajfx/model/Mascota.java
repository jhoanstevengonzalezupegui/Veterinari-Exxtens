package co.edu.uniquindio.poo.veterinariajfx.model;

public  abstract class Mascota {
    private String nombre;
    private Enum especie;
    private String raza;
    private int edad;
    private String numIdentificacion;
    private Propietario propietario;

    public Mascota(String nombre, Enum especie, String raza, int edad, String numIdentificacion, Propietario propietario) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.numIdentificacion = numIdentificacion;
        this.propietario = propietario;
    }

    // --- Métodos Getters y Setters ---
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Enum getEspecie() { return especie; }
    public void setEspecie(Enum especie) { this.especie = especie; }
    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getNumIdentificacion() { return numIdentificacion; }
    public void setNumIdentificacion(String numIdentificacion) { this.numIdentificacion = numIdentificacion; }
    public Propietario getPropietario() { return propietario; }
    public void setPropietario(Propietario propietario) { this.propietario = propietario; }



    @Override
    public String toString() {
        return nombre + " (" + especie + ", " + raza + "), Edad: " + edad + ", Dueño: " + propietario.getNombre();
    }
}
