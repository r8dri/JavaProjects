package cpjlaboratoriofinal;

import mx.com.gm.peliculas.negocio.CatalogoPeliculasImpl;
import mx.com.gm.peliculas.negocio.ICatalogoPeliculas;

import java.util.Scanner;

public class CPJLaboratorioFinal {
    static void main(String[] args) {
        int opcion = -1;
        var entrada = new Scanner(System.in);
        ICatalogoPeliculas catalogo = new CatalogoPeliculasImpl();

        while(opcion != 0) {
            System.out.println("Menu: \n"
                + "1.-Iniciar catalogo peliculas\n"
                + "2.-Agregar pelicula\n"
                + "3.-Listar Peliculas\n"
                + "4.-Buscar Pelicula\n"
                + "0.-Salir");
            opcion = Integer.parseInt(entrada.nextLine());

            switch (opcion) {
                case 1:
                    catalogo.iniciarCatalogoPeliculas();
                    break;
                case 2:
                    catalogo.agregarPelicula();
                    break;
                case 3:
                    catalogo.listarPeliculas();
                    break;
                case 4:
                    catalogo.buscarPelicula();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no encontrada");
                    break;
            }
        }
    }
}
