module ec.edu.espoch.javafxmvc_imc {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens ec.edu.espoch.javafxmvc_imc.controlador.interfaz to javafx.fxml;
    exports ec.edu.espoch.javafxmvc_imc;
    exports ec.edu.espoch.javafxmvc_imc.controlador.interfaz;
}
