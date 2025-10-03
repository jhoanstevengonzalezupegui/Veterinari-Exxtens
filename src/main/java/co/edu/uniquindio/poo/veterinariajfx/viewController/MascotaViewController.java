package co.edu.uniquindio.poo.veterinariajfx.viewController;



import co.edu.uniquindio.poo.veterinariajfx.App;
import co.edu.uniquindio.poo.veterinariajfx.controller.MascotaController;
import co.edu.uniquindio.poo.veterinariajfx.model.Mascota;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class MascotaViewController {

    MascotaController mascotaController;
    ObservableList<Mascota> listMascotas = FXCollections.observableArrayList();
    Mascota selectedMascota;

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtEspecie;

    @FXML
    private TextField txtEdad;

    @FXML
    private TextField txtPropietario;

    @FXML
    private Button btnLimpiar;

    @FXML
    private TableView<Mascota> tblListMascota;

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnActualizarMascota;

    @FXML
    private TableColumn<Mascota, String> tbcNombre;

    @FXML
    private TableColumn<Mascota, String> tbcEspecie;

    @FXML
    private TableColumn<Mascota, String> tbcEdad;

    @FXML
    private TableColumn<Mascota, String> tbcPropietario;

    @FXML
    private Button btnAgregarMascota;

    private App app;

    @FXML
    void onAgregarMascota() {
        agregarMascota();
    }

    @FXML
    void onActualizarMascota() {
        actualizarMascota();
    }

    @FXML
    void onLimpiar() {
        limpiarSeleccion();
    }

    @FXML
    void onEliminar() {
        eliminarMascota();
    }

    @FXML
    void initialize() {
        mascotaController = new MascotaController(app.veterinaria);
        initView();
    }

    private void initView() {
        initDataBinding();
        obtenerMascotas();
        tblListMascota.setItems(listMascotas);
        listenerSelection();
    }

    private void initDataBinding() {
        tbcNombre.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNombre()));
        tbcEspecie.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEspecie()));
        tbcEdad.setCellValueFactory(cellData -> new SimpleStringProperty(String.valueOf(cellData.getValue().getEdad())));
        tbcPropietario.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getPropietario().getNombre()));
    }

    private void obtenerMascotas() {
        listMascotas.addAll(mascotaController.obtenerListaMascotas());
    }

    private void listenerSelection() {
        tblListMascota.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            selectedMascota = newSelection;
            mostrarInformacionMascota(selectedMascota);
        });
    }

    private void mostrarInformacionMascota(Mascota mascota) {
        if (mascota != null) {
            txtNombre.setText(mascota.getNombre());
            txtEspecie.setText(mascota.getEspecie());
            txtEdad.setText(String.valueOf(mascota.getEdad()));
            txtPropietario.setText(mascota.getPropietario().getNombre());
        }
    }

    private void agregarMascota() {
        Mascota mascota = buildMascota();
        if (mascotaController.crearMascota(mascota)) {
            listMascotas.add(mascota);
            limpiarCamposMascota();
        }
    }

    private Mascota buildMascota() {
        return new Mascota(
                txtNombre.getText(),
                txtEspecie.getText(),
                Integer.parseInt(txtEdad.getText()),
                mascotaController.buscarPropietario(txtPropietario.getText()) // busca por nombre o cédula
        );
    }

    private void eliminarMascota() {
        if (mascotaController.eliminarMascota(txtNombre.getText())) {
            listMascotas.remove(selectedMascota);
            limpiarCamposMascota();
            limpiarSeleccion();
        }
    }

    private void actualizarMascota() {
        if (selectedMascota != null &&
                mascotaController.actualizarMascota(selectedMascota.getNombre(), buildMascota())) {

            int index = listMascotas.indexOf(selectedMascota);
            if (index >= 0) {
                listMascotas.set(index, buildMascota());
            }

            tblListMascota.refresh();
            limpiarSeleccion();
            limpiarCamposMascota();
        }
    }

    private void limpiarSeleccion() {
        tblListMascota.getSelectionModel().clearSelection();
        limpiarCamposMascota();
    }

    private void limpiarCamposMascota() {
        txtNombre.clear();
        txtEspecie.clear();
        txtEdad.clear();
        txtPropietario.clear();
    }

    public void setApp(App app) {
        this.app = app;
    }
}
