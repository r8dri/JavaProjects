package test;

import domain.Persona;

public class TestJavaBeans {
    static void main(String[] args) {
        Persona persona = new Persona();
        persona.setNombre("Rodrigo");
        persona.setApellido("Villa");

        System.out.println(persona);

        System.out.println("Persona nombre: " + persona.getNombre());
        System.out.println("Persona apellido: " + persona.getApellido());
    }
}
