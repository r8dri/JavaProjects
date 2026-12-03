package test;

import accesodatos.*;

public class TestInterfaces {
    static void main(String[] args) {
        IAccesoDatos datos = new ImplementacionMySql();
        imprimir(datos);

        datos = new ImplementacionOracle();
        imprimir(datos);
    }

    public static void imprimir(IAccesoDatos datos) {
        datos.listar();
    }
}
