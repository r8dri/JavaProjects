package test;

import excepciones.OperacionExcepcion;

import static artimetica.Aritmetica.division;

public class TestExcepciones {
    static void main(String[] args) {
        double resultado = 0;
        try {
            resultado = division(5, 0);
        } catch (OperacionExcepcion e) {
            System.out.println("Ocurrio un error:");
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Ocurrio un error:");
            //e.printStackTrace(System.out);
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Se reviso la division entre cero");
        }
        
        System.out.println("resultado = " + resultado);
    }
}
