
package co.edu.uniquindio.poo.veterinariajfx;

import co.edu.uniquindio.poo.veterinariajfx.controller.MascotaController;
import co.edu.uniquindio.poo.veterinariajfx.controller.PropietarioController;
import co.edu.uniquindio.poo.veterinariajfx.controller.ConsultaVeterinariaController;
import co.edu.uniquindio.poo.veterinariajfx.model.Mascota;
import co.edu.uniquindio.poo.veterinariajfx.model.Propietario;
import co.edu.uniquindio.poo.veterinariajfx.model.ConsultaVeterinaria;
import co.edu.uniquindio.poo.veterinariajfx.model.Veterinaria;
import co.edu.uniquindio.poo.veterinariajfx.primary.PrimaryController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private Stage primaryStage;

    // Instancia única de la veterinaria
    public static Veterinaria veterinaria = new Veterinaria("Clínica Vida Animal", "NIT123", "Calle 40 #22-15", 40000);

    @Override
    public void start(Stage primaryStage) throws IOException {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Gestión Veterinaria");
        openViewPrincipal();
    }

    /**
     * Vista principal
     */
    private void openViewPrincipal() {
        inicializarData();
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(App.class.getResource("/co/edu/uniquindio/poo/veterinariajfx/primary/primary.fxml"));
            VBox rootLayout = loader.load();

            PrimaryController primaryController = loader.getController();
            primaryController.setApp(this);

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Abrir CRUD de Mascotas
     */
    public void openCrudMascota() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(App.class.getResource("/co/edu/uniquindio/poo/veterinariajfx/mascota/mascota.fxml"));
            AnchorPane rootLayout = loader.load();

            MascotaController mascotaController = loader.getController();
            mascotaController.setApp(this);

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Abrir CRUD de Propietarios
     */
    public void openCrudPropietario() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(App.class.getResource("/co/edu/uniquindio/poo/veterinariajfx/propietario/propietario.fxml"));
            AnchorPane rootLayout = loader.load();

            PropietarioController propietarioController = loader.getController();
            propietarioController.setApp(this);

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Abrir CRUD de Consultas Veterinarias
     */
    public void openCrudConsultaVeterinaria() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(App.class.getResource("/co/edu/uniquindio/poo/veterinariajfx/consultaveterinaria/consultaveterinaria.fxml"));
            AnchorPane rootLayout = loader.load();

            ConsultaVeterinariaController consultaController = loader.getController();
            consultaController.setApp(this);

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Inicializar datos de prueba
     */
    public void inicializarData() {
        Propietario propietario = new Propietario("123", "Juan", "Perez");
        Mascota mascota = new Mascota("Firulais", "Perro", 3, propietario);
        ConsultaVeterinaria consulta = new ConsultaVeterinaria("01-10-2025", mascota, "Vacunación");

        veterinaria.agregarPropietario(propietario);
        veterinaria.agregarMascota(mascota);
        veterinaria.agregarConsulta(consulta);
    }

    public static void main(String[] args) {
        launch();
    }
}
