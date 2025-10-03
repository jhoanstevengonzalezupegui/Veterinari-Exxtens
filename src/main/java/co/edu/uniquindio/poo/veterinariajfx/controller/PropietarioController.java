package co.edu.uniquindio.poo.veterinariajfx.controller;

import co.edu.uniquindio.poo.veterinariajfx.model.Propietario;
import co.edu.uniquindio.poo.veterinariajfx.model.Veterinaria;

import java.util.LinkedList;

public class PropietarioController {

    private Veterinaria empresa;

    public PropietarioController(Veterinaria empresa) {
        this.empresa = empresa;
    }

    // Crear
    public boolean crearPropietario(Propietario propietario) {
        return empresa.agregarPropietario(propietario);
    }

    // Obtener todos
    public LinkedList<Propietario> obtenerListaPropietarios() {
        return empresa.getPropietarios();
    }

    // Eliminar
    public boolean eliminarPropietario(String nombre) {
        return empresa.eliminarPropietario(nombre);
    }

    // Actualizar
    public boolean actualizarPropietario(String nombre, Propietario propietario) {
        return empresa.actualizarPropietario(nombre, propietario);
    }
}
