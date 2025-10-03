package co.edu.uniquindio.poo.veterinariajfx.controller;

import co.edu.uniquindio.poo.veterinariajfx.model.Mascota;
import co.edu.uniquindio.poo.veterinariajfx.model.Veterinaria;

import java.util.LinkedList;

public class MascotaController {

    private Veterinaria empresa;

    public MascotaController(Veterinaria empresa) {
        this.empresa = empresa;
    }

    // Crear
    public boolean crearMascota(Mascota mascota) {
        return empresa.agregarMascota(mascota);
    }

    // Obtener todas
    public LinkedList<Mascota> obtenerListaMascotas() {
        return empresa.getMascotas();
    }

    // Eliminar
    public boolean eliminarMascota(String codigo) {
        return empresa.eliminarMascota(codigo);
    }

    // Actualizar
    public boolean actualizarMascota(String codigo, Mascota mascota) {
        return empresa.actualizarMascota(codigo, mascota);
    }
}
