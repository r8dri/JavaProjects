package test;

import domain.*;

public class TestEmpleado {
    static void main(String[] args) {
        Empleado empleado1 = new Empleado(27, "Rodrigo");
        Empleado empleado2 = new Empleado(27, "Rodrigo");

        if(empleado1 == empleado2) {
            System.out.println("La referencia en memoria es la misma.");
        } else {
            System.out.println("La referencia en memoria no es la misma.");
        }

        if(empleado1.equals(empleado2)) {
            System.out.println("El contenido de los objetos es el mismo.");
        } else {
            System.out.println("El contenido de los objetos no es el mismo.");
        }

        if(empleado1.hashCode() == empleado2.hashCode()) {
            System.out.println("El valor de hashcode es igual.");
        } else {
            System.out.println("El valor de hashcode no es igual.");
        }
    }
}
