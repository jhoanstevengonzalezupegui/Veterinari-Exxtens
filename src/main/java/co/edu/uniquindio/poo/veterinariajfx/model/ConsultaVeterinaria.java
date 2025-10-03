package co.edu.uniquindio.poo.veterinariajfx.model;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ConsultaVeterinaria {
    private String id;
    private LocalDate fecha;
    private List<Mascota> listaMascotas;
    private Enum tipoConsulta;
    private double valorBase;
    private double valorTotal;
    private List<Propietario> listaPropietarios;

    public ConsultaVeterinaria(String id, LocalDate fecha, List<Mascota> listaMascotas, Enum tipoConsulta, double valorBase, double valorTotal) {
        this.id = id;
        this.fecha = fecha;
        this.listaMascotas =new ArrayList<Mascota>() ;
        this.listaPropietarios=new ArrayList<Propietario>();
        this.tipoConsulta = tipoConsulta;
        this.valorBase = valorBase;
        this.valorTotal = valorTotal;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public List<Mascota> getListaMascotas() {
        return listaMascotas;
    }

    public void setListaMascotas(List<Mascota> listaMascotas) {
        this.listaMascotas = listaMascotas;
    }

    public Enum getTipoConsulta() {
        return tipoConsulta;
    }

    public void setTipoConsulta(Enum tipoConsulta) {
        this.tipoConsulta = tipoConsulta;
    }

    public double getValorBase() {
        return valorBase;
    }

    public void setValorBase(double valorBase) {
        this.valorBase = valorBase;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
}




