package ec.edu.espoch.javafxmvc_imc.modelo.implementacion;

import ec.edu.espoch.javafxmvc_imc.modelo.interfaz.InterfazOperacion;
import ec.edu.espoch.javafxmvc_imc.modelo.objeto.Operacion;

public class Operaciones implements InterfazOperacion {

    @Override
    public double calcular(Operacion operacion) {
        return operacion.getNum1() / (operacion.getNum2() * operacion.getNum2());
    }
}
