package mx.com.gm.peliculas.datos;

import mx.com.gm.peliculas.domain.Pelicula;

import java.util.List;

public interface IAccesoDatos {
    boolean existe(String nombreArchivo);
    List<Pelicula> listar(String nombrePelicula);
    void escribir(Pelicula pelicula, String nombreArchivo, boolean anexar);
    String buscar(String nombreArchivo, String buscar);
    void crear(String nombreArchivo);
    void borrar(String nombreArchivo);
}
