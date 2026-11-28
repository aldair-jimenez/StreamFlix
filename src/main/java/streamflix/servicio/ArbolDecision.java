package streamflix.servicio;

import streamflix.modelo.Pelicula;
import streamflix.modelo.Usuario;
import java.util.*;

public class ArbolDecision {
    public String clasificar(Usuario usuario, Pelicula pelicula, List<Pelicula> catalogo) {
        Set<String> generosPreferidos = new HashSet<>();
        for (Map.Entry<Integer, Double> e : usuario.getCalificaciones().entrySet()) {
            if (e.getValue() >= 4) {
                catalogo.stream().filter(p -> p.getId() == e.getKey()).findFirst()
                    .ifPresent(p -> generosPreferidos.addAll(p.getGeneros()));
            }
        }

        // Árbol de reglas: coincidencia de género -> popularidad -> clasificación.
        boolean coincide = pelicula.getGeneros().stream().anyMatch(generosPreferidos::contains);
        if (coincide) {
            if (pelicula.getPopularidad() >= 85) return "ALTA";
            return "MEDIA";
        }
        if (pelicula.getPopularidad() >= 90) return "MEDIA";
        return "BAJA";
    }
}
