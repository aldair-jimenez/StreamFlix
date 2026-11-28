package streamflix.servicio;

import streamflix.modelo.Pelicula;
import streamflix.modelo.Usuario;
import java.util.*;

public class AnalisisContenido {
    public Map<Integer, Double> recomendar(Usuario usuario, List<Pelicula> peliculas) {
        Map<String, Double> perfil = new HashMap<>();
        for (Map.Entry<Integer, Double> e : usuario.getCalificaciones().entrySet()) {
            Pelicula p = buscar(peliculas, e.getKey());
            if (p != null && e.getValue() >= 3) {
                for (String genero : p.getGeneros()) {
                    perfil.merge(genero, e.getValue() / 5.0, Double::sum);
                }
            }
        }

        Map<Integer, Double> resultado = new HashMap<>();
        for (Pelicula p : peliculas) {
            if (usuario.haVisto(p.getId())) continue;
            double total = 0;
            for (String genero : p.getGeneros()) total += perfil.getOrDefault(genero, 0.0);
            double puntuacion = perfil.isEmpty() ? 0 : total / p.getGeneros().size();
            if (puntuacion > 0) resultado.put(p.getId(), puntuacion);
        }
        return resultado;
    }

    private Pelicula buscar(List<Pelicula> peliculas, int id) {
        return peliculas.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }
}
