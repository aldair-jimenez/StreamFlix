package streamflix.util;

import streamflix.modelo.Usuario;
import java.util.Map;

public class Similitud {
    // Correlación coseno sobre las películas calificadas por ambos usuarios.
    public static double coseno(Usuario a, Usuario b) {
        double producto = 0, normaA = 0, normaB = 0;
        int comunes = 0;
        for (Map.Entry<Integer, Double> e : a.getCalificaciones().entrySet()) {
            Double notaB = b.getCalificaciones().get(e.getKey());
            if (notaB != null) {
                producto += e.getValue() * notaB;
                normaA += e.getValue() * e.getValue();
                normaB += notaB * notaB;
                comunes++;
            }
        }
        if (comunes == 0 || normaA == 0 || normaB == 0) return 0;
        return producto / (Math.sqrt(normaA) * Math.sqrt(normaB));
    }
}
