package streamflix.servicio;

import streamflix.modelo.Pelicula;
import java.util.*;

public class ExploradorRecursivo {
    public void recorrer(List<Pelicula> peliculas, int indice) {
        if (indice >= peliculas.size()) return; // Caso base
        Pelicula actual = peliculas.get(indice);
        System.out.println("Categorías de " + actual.getTitulo() + ": "
                + String.join(", ", actual.getGeneros()));
        recorrer(peliculas, indice + 1); // Llamada recursiva
    }
}
