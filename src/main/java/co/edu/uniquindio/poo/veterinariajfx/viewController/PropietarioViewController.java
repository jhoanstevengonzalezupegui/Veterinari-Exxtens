package co.edu.uniquindio.poo.veterinariajfx.viewController;

import co.edu.uniquindio.poo.veterinariajfx.App;
import co.edu.uniquindio.poo.veterinariajfx.controller.PropietarioController;
import co.edu.uniquindio.poo.veterinariajfx.model.Propietario;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class PropietarioViewController {

    PropietarioController propietarioController;
    ObservableList<Propietario> listPropietarios = FXCollections.observableArrayList();
    Propietario selectedPropietario;

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtCedula;

    @FXML
    private TextField txtTelefono;

    @FXML
    private Button btnLimpiar;

    @FXML
    private TableView<Propietario> tblListPropietarios;

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnActualizarPropietario;

    @FXML
    private TableColumn<Propietario, String> tbcNombre;

    @FXML
    private TableColumn<Propietario, String> tbcCedula;

    @FXML
    private TableColumn<Propietario, String> tbcTelefono;

    @FXML
    private Button btnAgregarPropietario;

    private App app;

    @FXML
    void onAgregarPropietario() {
        agregarPropietario();
    }

    @FXML
    void onActualizarPropietario() {
        actualizarPropietario();
    }

    @FXML
    void onLimpiar() {
        limpiarSeleccion();
    }

    @FXML
    void onEliminar() {
        eliminarPropietario();
    }

    @FXML
    void initialize() {
        propietarioController = new PropietarioController(app.veterinaria);
        initView();
    }

    private void initView() {
        initDataBinding();
        obtenerPropietarios();
        tblListPropietarios.setItems(listPropietarios);
        listenerSelection();
    }

    private void initDataBinding() {
        tbcNombre.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNombre()));
        tbcCedula.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCedula()));
        tbcTelefono.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTelefono()));
    }

    private void obtenerPropietarios() {
        listPropietarios.addAll(propietarioController.obtenerListaPropietarios());
    }

    private void listenerSelection() {
        tblListPropietarios.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            selectedPropietario = newSelection;
            mostrarInformacionPropietario(selectedPropietario);
        });
    }

    private void mostrarInformacionPropietario(Propietario propietario) {
        if (propietario != null) {
            txtNombre.setText(propietario.getNombre());
            txtCedula.setText(propietario.getCedula());
            txtTelefono.setText(propietario.getTelefono());
        }
    }

    private void agregarPropietario() {
        Propietario propietario = buildPropietario();
        if (propietarioController.crearPropietario(propietario)) {
            listPropietarios.add(propietario);
            limpiarCamposPropietario();
        }
    }

    private Propietario buildPropietario() {
        return new Propietario(
                txtNombre.getText(),
                txtCedula.getText(),
                txtTelefono.getText()
        );
    }

    private void eliminarPropietario() {
        if (propietarioController.eliminarPropietario(txtCedula.getText())) {
            listPropietarios.remove(selectedPropietario);
            limpiarCamposPropietario();
            limpiarSeleccion();
        }
    }

    private void actualizarPropietario() {
        if (selectedPropietario != null &&
                propietarioController.actualizarPropietario(selectedPropietario.getCedula(), buildPropietario())) {

            int index = listPropietarios.indexOf(selectedPropietario);
            if (index >= 0) {
                listPropietarios.set(index, buildPropietario());
            }

            tblListPropietarios.refresh();
            limpiarSeleccion();
            limpiarCamposPropietario();
        }
    }

    private void limpiarSeleccion() {
        tblListPropietarios.getSelectionModel().clearSelection();
        limpiarCamposPropietario();
    }

    private void limpiarCamposPropietario() {
        txtNombre.clear();
        txtCedula.clear();
        txtTelefono.clear();
    }

    public void setApp(App app) {
        this.app = app;
    }
}
