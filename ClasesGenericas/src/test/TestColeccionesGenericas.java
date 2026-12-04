package test;

import java.util.*;

public class TestColeccionesGenericas {
    static void main(String[] args) {
        List<String> miLista = new ArrayList<>();
        miLista.add("Lunes");
        miLista.add("Martes");
        miLista.add("Miercoles");
        miLista.add("Jueves");
        miLista.add("Viernes");

        imprimir(miLista);

        Set<String> miSet = new HashSet<>();
        miSet.add("Lunes");
        miSet.add("Martes");
        miSet.add("Miercoles");
        miSet.add("Jueves");
        miSet.add("Viernes");

//        imprimir(miSet);

        Map<String, String> miMapa = new HashMap<>();
        miMapa.put("valor1", "Rodrigo");
        miMapa.put("valor2", "Jessi");
        miMapa.put("valor3", "Lizbeth");

        String elemento = miMapa.get("valor1");
//        System.out.println("elemento = " + elemento);

//        imprimir(miMapa.keySet());
//        imprimir(miMapa.values());
//        imprimir(miMapa.entrySet());

    }

    public static void imprimir(Collection<String> coleccion) {
        coleccion.forEach(elemento -> {
            System.out.println("elemento = " + elemento);
        });
    }
}
