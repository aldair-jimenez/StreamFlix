package streamflix.servicio;

import streamflix.modelo.Pelicula;
import streamflix.modelo.Usuario;
import java.util.*;

public class RecomendadorHibrido {
    private final FiltradoColaborativo colaborativo = new FiltradoColaborativo();
    private final AnalisisContenido contenido = new AnalisisContenido();

    private double normalizar(double valor, double maximo) {
        return Math.max(0.0, Math.min(1.0, valor / maximo));
    }

    public Map<Integer, Double> recomendar(Usuario usuario, List<Usuario> usuarios,
                                           List<Pelicula> peliculas) {
        Map<Integer, Double> cf = colaborativo.recomendar(usuario, usuarios);
        Map<Integer, Double> cb = contenido.recomendar(usuario, peliculas);
        Set<Integer> ids = new HashSet<>();
        ids.addAll(cf.keySet());
        ids.addAll(cb.keySet());

        Map<Integer, Double> combinado = new HashMap<>();
        for (int id : ids) {
            // Ponderación: 50% filtrado colaborativo y 50% contenido.
            double puntuacion = 0.5 * normalizar(cf.getOrDefault(id, 0.0), 5)
                              + 0.5 * Math.min(1.0, cb.getOrDefault(id, 0.0) / 2.0);
            combinado.put(id, puntuacion);
        }
        return combinado;
    }
}
