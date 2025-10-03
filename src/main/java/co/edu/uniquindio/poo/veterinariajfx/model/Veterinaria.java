package co.edu.uniquindio.poo.veterinariajfx.model;
import java.util.List;
import java.util.LinkedList;
import java.time.LocalDate;



public class Veterinaria {
    private String nombre;
    private String ubicacion;
    private String nit;
    private double valorBase;
    private Mascota[] listaMascotas;

    public Veterinaria(String nombre, String ubicacion, String nit, double valorBase) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.nit = nit;
        this.valorBase = valorBase;
        this.listaMascotas = new Mascota[10];
    }

    // --- CRUD Mascotas ---
    public boolean agregarMascota(String nombre, String especie, String raza, int edad, String numIdentificacion, String nombrePropietario) {
        Propietario propietario = new Propietario(nombrePropietario, "1234", "calle 43");
        Mascota nuevaMascota = new Mascota(nombre, especie, raza, edad, numIdentificacion, propietario);

        for (int i = 0; i < listaMascotas.length; i++) {
            if (listaMascotas[i] != null && listaMascotas[i].getNumIdentificacion().equals(numIdentificacion)) {
                return false; // ya existe
            }
        }
        for (int i = 0; i < listaMascotas.length; i++) {
            if (listaMascotas[i] == null) {
                listaMascotas[i] = nuevaMascota;
                return true;
            }
        }
        return false;
    }

    public Mascota buscarMascota(String numIdentificacion) {
        for (Mascota m : listaMascotas) {
            if (m != null && m.getNumIdentificacion().equals(numIdentificacion)) {
                return m;
            }
        }
        return null;
    }

    public boolean eliminarMascota(String numIdentificacion) {
        for (int i = 0; i < listaMascotas.length; i++) {
            if (listaMascotas[i] != null && listaMascotas[i].getNumIdentificacion().equals(numIdentificacion)) {
                listaMascotas[i] = null;
                return true;
            }
        }
        return false;
    }

    public boolean actualizarMascota(String numIdentificacion, String nuevoNombre, int nuevaEdad) {
        Mascota m = buscarMascota(numIdentificacion);
        if (m != null) {
            m.setNombre(nuevoNombre);
            m.setEdad(nuevaEdad);
            return true;
        }
        return false;
    }

    public String obtenerListaMascotas() {
        StringBuilder sb = new StringBuilder("Lista de Mascotas:\n");
        for (Mascota m : listaMascotas) {
            if (m != null) {
                sb.append(m.toString()).append(" - Valor Consulta: $").append(calcularCosto(m)).append("\n");
            }
        }
        return sb.toString();
    }

    public double calcularCosto(Mascota mascota) {
        double costo = valorBase;
        switch (mascota.getEspecie().toLowerCase()) {
            case "perro": costo += 20000; break;
            case "gato": costo += 15000; break;
            default: costo += 10000;
        }
        if (mascota.getEdad() > 10) {
            costo += 10000;
        }
        return costo;
    }




    private LinkedList<ConsultaVeterinaria> consultas = new LinkedList<>();

    public boolean agregarConsulta(ConsultaVeterinaria consulta) {
        return consultas.add(consulta);
    }

    public LinkedList<ConsultaVeterinaria> getConsultas() {
        return consultas;
    }

    public boolean eliminarConsulta(String codigo) {
        return consultas.removeIf(c -> c.getCodigo().equals(codigo));
    }

    public boolean actualizarConsulta(String codigo, ConsultaVeterinaria consultaNueva) {
        for (int i = 0; i < consultas.size(); i++) {
            if (consultas.get(i).getCodigo().equals(codigo)) {
                consultas.set(i, consultaNueva);
                return true;
            }
        }
        return false;
    }


    // 1. Calcular costo de una consulta
    public double calcularCostoConsulta(ConsultaVeterinaria consulta) {
        double costo = consulta.getValorBase();

        // Especie
        if (consulta.getMascota() instanceof Ave || consulta.getMascota() instanceof Reptil) {
            costo += 20000; // recargo
        }

        // Edad
        if (consulta.getMascota().getCategoriaEdad().equals("Senior")) {
            costo += 15000;
        }

        // Tipo de consulta
        switch (consulta.getTipoConsulta()) {
            case URGENCIA -> costo += 50000;
            case VACUNACION -> costo += 10000;
            case CONTROL -> costo -= 5000; // descuento
        }

        consulta.setCostoFinal(costo);
        return costo;
    }

    // 2. Estimar dosis medicamento
    public double calcularDosis(Mascota mascota, double mgPorKilo) {
        if (mgPorKilo <= 0 || mascota.getPeso() <= 0) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        return mascota.getPeso() * mgPorKilo;
    }

    // 3. Sugerir próxima vacunación
    public LocalDate proximaVacunacion(Mascota mascota, LocalDate ultimaFecha) {
        int meses = 12;
        if (mascota instanceof Ave) meses = 8;
        else if (mascota instanceof Reptil) meses = 18;
        return ultimaFecha.plusMonths(meses);
    }

    // 4. Prioridad de atención
    public int calcularPrioridad(ConsultaVeterinaria consulta) {
        return consulta.getTipoConsulta().equals(TipoConsulta.URGENCIA) ? 1 : 2;
    }

    // 5. Ranking de propietarios
    public List<Propietario> rankingPropietarios() {
        return propietarios.stream()
                .sorted(Comparator.comparingInt(Propietario::getPuntajeFidelidad).reversed())
                .collect(Collectors.toList());
    }
}



