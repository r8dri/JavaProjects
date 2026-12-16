package test;

import static manejoarchivos.ManejoArchivos.*;

public class TestManejoArchivos {
    static void main(String[] args) {
        var nombreArchivo = "Prueba.txt";
//        crearArchivo(nombreArchivo);

        /*anexarArchivo(nombreArchivo, "Hola gatito Eugenio");
        anexarArchivo(nombreArchivo, "Eres un gordito");*/

        leerArchivo(nombreArchivo);
    }
}
