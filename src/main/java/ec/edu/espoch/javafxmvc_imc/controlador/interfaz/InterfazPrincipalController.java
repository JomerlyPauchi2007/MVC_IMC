package ec.edu.espoch.javafxmvc_imc.controlador.interfaz;

import ec.edu.espoch.javafxmvc_imc.controlador.modelo.ControladorModelo;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class InterfazPrincipalController {

    ControladorModelo controladorModelo = new ControladorModelo();

    @FXML
    private TextField Nombre;

    @FXML
    private TextField Num1;

    @FXML
    private TextField Num2;

    @FXML
    private Label Resultado;

    @FXML
    private Label Mensaje;

    @FXML
    private TextArea Historial;

    @FXML
    private Button Calcular;

    @FXML
    private Button Limpiar;

    @FXML
    private void Calcular() {
        String nom = Nombre.getText();
        String num1 = Num1.getText();
        String num2 = Num2.getText();

        String res = controladorModelo.controlarOperacion(nom, num1, num2);
        String lista = controladorModelo.obtenerHistorial();

        Mostrar(res, lista);
    }

    @FXML
    private void Limpiar() {
        Nombre.clear();
        Num1.clear();
        Num2.clear();
        Resultado.setText("0");
        Mensaje.setText("");
    }

    public void Mostrar(String res, String lista) {
        System.out.println("La respuesta es: " + res);
        Resultado.setText(res);
        Historial.setText(lista);
    }
}
