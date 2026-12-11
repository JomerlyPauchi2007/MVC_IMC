package ec.edu.espoch.javafxmvc_imc.controlador.modelo;

import ec.edu.espoch.javafxmvc_imc.modelo.implementacion.Operaciones;
import ec.edu.espoch.javafxmvc_imc.modelo.interfaz.InterfazOperacion;
import ec.edu.espoch.javafxmvc_imc.modelo.objeto.Operacion;

public class ControladorModelo {

    private String historial = "";

    public String controlarOperacion(String nombre, String uno, String dos) {
        try {
            double num1 = Double.parseDouble(uno);
            double num2 = Double.parseDouble(dos);

            Operacion operacion = new Operacion(nombre, num1, num2);
            InterfazOperacion interfazOperacion = new Operaciones();
            double respuesta = interfazOperacion.calcular(operacion);

            String categoria;
            if (respuesta < 18.5) {
                categoria = "Bajo peso";
            } else if (respuesta < 25.0) {
                categoria = "Peso normal";
            } else if (respuesta < 30.0) {
                categoria = "Sobrepeso";
            } else {
                categoria = "Obesidad";
            }

            String res = String.format("%.2f", respuesta) + " (" + categoria + ")";
            historial += operacion.getNombre() + " -> IMC: " + res + "\n";
            return res;
        } catch (Exception e) {
            return "Error";
        }
    }

    public String obtenerHistorial() {
        return historial;
    }
}
