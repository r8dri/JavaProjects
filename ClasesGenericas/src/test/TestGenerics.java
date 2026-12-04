package test;

import genericos.ClaseGenerica;

public class TestGenerics {
    static void main(String[] args) {
        ClaseGenerica<Integer> objetoInt = new ClaseGenerica(27);
        objetoInt.obtenerTipo();

        ClaseGenerica<String> objetiString = new ClaseGenerica("Rodrigo");
        objetiString.obtenerTipo();
    }
}
