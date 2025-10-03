package co.edu.uniquindio.poo.veterinariajfx.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

public class VeterinariaTest {
    private static final Logger LOG = Logger.getLogger(VeterinariaTest.class.getName());
    @Test
    public void testCostoConsultaGeneralPerroJoven() {
        LOG.info("Inicio de la prueba de costo perro joven");
        double costo = Veterinaria.calcularCostoConsulta("Perro", "Joven", "General", 50000);
        assertEquals(50000, costo);
        LOG.info("Fin de la prueba de costo perro joven");
    }
    @Test
    public void testCostoUrgenciaGatoSenior() {
        double costo = Veterinaria.calcularCostoConsulta("Gato", "Senior", "Urgencia", 50000);
        assertTrue(costo > 50000, "Se le incluyen recargos");
    }
    @Test
    public void testDescuentoControlAveAdulta() {
        double costo = Veterinaria.calcularCostoConsulta("Ave", "Adulto", "Control", 40000);
        assertTrue(costo < 40000, "Se le debe aplicar descuento para aves adultas en control");
    }
    @Test
    public void testVacunaReptilAdulto() {
        double costo = Veterinaria.calcularCostoConsulta("Reptil", "Adulto", "Vacunacion", 60000);
        assertEquals(60000, costo);
    }
    @Test
    public void testCalculoDosis() {
        double dosis = Veterinaria.calcularDosis(10.0, 5.0); // 10 kg * 5 mg/kg
        assertEquals(50.0, dosis);
    }
    @Test
    public void testDosisParametrosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> {
            Veterinaria.calcularDosis(-5, 5);
        });
    }
    @Test
    public void testProximaVacunacionPerro() {
        LocalDate fecha = LocalDate.of(2024, 1, 1);
        LocalDate esperado = LocalDate.of(2025, 1, 1);
        assertEquals(esperado, Veterinaria.proximaVacunacion("Perro", fecha));
    }
    @Test
    public void testProximaVacunacionAve() {
        LocalDate fecha = LocalDate.of(2024, 1, 1);
        LocalDate esperado = LocalDate.of(2024, 9, 1);
        assertEquals(esperado, Veterinaria.proximaVacunacion("Ave", fecha));
    }
    @Test
    public void testPrioridadUrgencia() {
        int prioridad = Veterinaria.calcularPrioridad("Urgencia");
        assertEquals(1, prioridad);
    }
    @Test
    public void testResponsableMasFrecuente() {
        List<String> responsables = Arrays.asList("Ana", "Luis", "Ana", "Pedro", "Ana");
        String top = Veterinaria.responsableMasFrecuente(responsables);
        assertEquals("Ana", top);
    }
}