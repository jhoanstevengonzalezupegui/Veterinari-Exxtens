module co.edu.uniquindio.empresajfx {
    requires javafx.controls;
    requires javafx.fxml;




    opens co.edu.uniquindio.poo.veterinariajfx to javafx.fxml;
    exports co.edu.uniquindio.poo.veterinariajfx;


    exports co.edu.uniquindio.poo.veterinariajfx.viewController;
    opens co.edu.uniquindio.poo.veterinariajfx.viewontroller to javafx.fxml;


    exports co.edu.uniquindio.poo.veterinariajfx.controller;
    opens co.edu.uniquindio.poo.veterinariajfx.controller to javafx.fxml;
}
