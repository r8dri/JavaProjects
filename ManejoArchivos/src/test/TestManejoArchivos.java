package test;

import static manejoarchivos.ManejoArchivos.*;

public class TestManejoArchivos {
    static void main(String[] args) {
        var nombreArchivo = "Prueba.txt";
//        crearArchivo(nombreArchivo);

        escribirArchivo(nombreArchivo, "Hola gatito Eugenio");
    }
}
