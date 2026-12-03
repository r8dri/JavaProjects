package test;

import domain.*;

public class TestClasesAbstractas {
    static void main(String[] args) {
        FiguraGeometrica figura = new Rectangulo("Rectangulo");
        figura.dibujar();

        FiguraGeometrica figura2 = new Circulo(" ");
        figura2.dibujar();
    }
}
