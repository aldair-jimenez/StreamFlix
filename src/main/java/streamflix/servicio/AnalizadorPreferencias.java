package streamflix.servicio;

import streamflix.modelo.Pelicula;
import streamflix.modelo.Usuario;
import java.util.*;

public class AnalizadorPreferencias {
    public Map<String, Integer> contarGeneros(Usuario usuario, List<Pelicula> peliculas) {
        Map<String, Integer> conteo = new LinkedHashMap<>();
        for (Map.Entry<Integer, Double> e : usuario.getCalificaciones().entrySet()) {
            if (e.getValue() >= 4) {
                peliculas.stream().filter(p -> p.getId() == e.getKey()).findFirst()
                    .ifPresent(p -> p.getGeneros().forEach(g -> conteo.merge(g, 1, Integer::sum)));
            }
        }
        return conteo;
    }

    public void mostrar(Usuario usuario, List<Pelicula> peliculas) {
        System.out.println("\nPreferencias de " + usuario.getNombre() + ":");
        Map<String, Integer> datos = contarGeneros(usuario, peliculas);
        if (datos.isEmpty()) System.out.println("No hay suficientes valoraciones positivas.");
        else datos.forEach((genero, cantidad) ->
            System.out.println("- " + genero + ": " + cantidad + " coincidencia(s)"));
    }
}
