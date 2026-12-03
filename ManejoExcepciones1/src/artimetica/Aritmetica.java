package artimetica;

import excepciones.OperacionExcepcion;

public class Aritmetica {
    public static double division(double numerador, double denominador) throws OperacionExcepcion {
        if(denominador == 0) {
            throw new OperacionExcepcion("Division entre cero");
        }

        return numerador / denominador;
    }
}
