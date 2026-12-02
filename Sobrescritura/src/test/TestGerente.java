package test;

import domain.*;

public class TestGerente {
    static void main(String[] args) {
        /*String[] sucursales = {"Teotihuacan", "Colon"};
        Gerente gerente1 = new Gerente("Alexis Villa", 27, "Mexico", "Dental", sucursales);
        gerente1.agregarSucursales(sucursales);
        //System.out.println("gerente1 = " + gerente1.traerInfo());

        // Con polimorfismo
        imprimir(gerente1);
        // Multiples comportamientos
        Empleado empleado1 = new Empleado("Rodrigo Siordia", 27, "Estado de Mexico");
        imprimir(empleado1);*/
        
        Empleado empleado2;
        empleado2 = new Escritor("Jessi", 19, "Otumba", TipoEscritura.MODERNO);
        System.out.println("empleado2 = " + empleado2);

        System.out.println(empleado2.traerInfo());

        // Downcasting
        //((Escritor)empleado2).getTipoEscritura();
        Escritor escritor = (Escritor) empleado2;
        ((Escritor) empleado2).getTipoEscritura();

        // Upcasting
        Empleado empleado3 = escritor;
        System.out.println("empleado3 = " + empleado3.traerInfo());

    }

    public static void imprimir(Empleado empleado) {
        System.out.println("empleado = " + empleado.traerInfo());
    }


}
