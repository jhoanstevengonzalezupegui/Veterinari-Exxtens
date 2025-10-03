
package co.edu.uniquindio.poo.veterinariajfx.viewController;

import co.edu.uniquindio.poo.veterinariajfx.App;
import co.edu.uniquindio.poo.veterinariajfx.controller.ConsultaVeterinariaController;
import co.edu.uniquindio.poo.veterinariajfx.model.ConsultaVeterinaria;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class ConsultaVeterinariaViewController {

    ConsultaVeterinariaController consultaController;
    ObservableList<ConsultaVeterinaria> listConsultas = FXCollections.observableArrayList();
    ConsultaVeterinaria selectedConsulta;

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtDescripcion;

    @FXML
    private TextField txtFecha;

    @FXML
    private TextField txtMascota;

    @FXML
    private Button btnLimpiar;

    @FXML
    private TableView<ConsultaVeterinaria> tblListConsultas;

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnActualizarConsulta;

    @FXML
    private TableColumn<ConsultaVeterinaria, String> tbcCodigo;

    @FXML
    private TableColumn<ConsultaVeterinaria, String> tbcDescripcion;

    @FXML
    private TableColumn<ConsultaVeterinaria, String> tbcFecha;

    @FXML
    private TableColumn<ConsultaVeterinaria, String> tbcMascota;

    @FXML
    private Button btnAgregarConsulta;

    private App app;

    @FXML
    void onAgregarConsulta() {
        agregarConsulta();
    }

    @FXML
    void onActualizarConsulta() {
        actualizarConsulta();
    }

    @FXML
    void onLimpiar() {
        limpiarSeleccion();
    }

    @FXML
    void onEliminar() {
        eliminarConsulta();
    }

    @FXML
    void initialize() {
        consultaController = new ConsultaVeterinariaController(app.veterinaria);
        initView();
    }

    private void initView() {
        initDataBinding();
        obtenerConsultas();
        tblListConsultas.setItems(listConsultas);
        listenerSelection();
    }

    private void initDataBinding() {
        tbcCodigo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCodigo()));
        tbcDescripcion.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDescripcion()));
        tbcFecha.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFecha()));
        tbcMascota.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMascota().getNombre()));
    }

    private void obtenerConsultas() {
        listConsultas.addAll(consultaController.obtenerListaConsultas());
    }

    private void listenerSelection() {
        tblListConsultas.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            selectedConsulta = newSelection;
            mostrarInformacionConsulta(selectedConsulta);
        });
    }

    private void mostrarInformacionConsulta(ConsultaVeterinaria consulta) {
        if (consulta != null) {
            txtCodigo.setText(consulta.getCodigo());
            txtDescripcion.setText(consulta.getDescripcion());
            txtFecha.setText(consulta.getFecha());
            txtMascota.setText(consulta.getMascota().getNombre());
        }
    }

    private void agregarConsulta() {
        ConsultaVeterinaria consulta = buildConsulta();
        if (consultaController.crearConsulta(consulta)) {
            listConsultas.add(consulta);
            limpiarCamposConsulta();
        }
    }

    private ConsultaVeterinaria buildConsulta() {
        return new ConsultaVeterinaria();
    }}
