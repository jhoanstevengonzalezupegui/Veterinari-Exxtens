package co.edu.uniquindio.poo.veterinariajfx.controller;

import co.edu.uniquindio.poo.veterinariajfx.model.ConsultaVeterinaria;
import co.edu.uniquindio.poo.veterinariajfx.model.Veterinaria;

import java.util.LinkedList;

public class ConsultaVeterinariaController {

    private Veterinaria empresa;

    public ConsultaVeterinariaController(Veterinaria empresa) {
        this.empresa = empresa;
    }

    // Crear
    public boolean crearConsulta(ConsultaVeterinaria consulta) {
        return empresa.agregarConsulta(consulta);
    }

    // Obtener todas
    public LinkedList<ConsultaVeterinaria> obtenerListaConsultas() {
        return empresa.getConsultas();
    }

    // Eliminar
    public boolean eliminarConsulta(String codigo) {
        return empresa.eliminarConsulta(codigo);
    }

    // Actualizar
    public boolean actualizarConsulta(String codigo, ConsultaVeterinaria consulta) {
        return empresa.actualizarConsulta(codigo, consulta);
    }
}



