package streamflix.servicio;

import streamflix.modelo.Usuario;
import streamflix.util.Similitud;
import java.util.*;

public class FiltradoColaborativo {
    public Map<Integer, Double> recomendar(Usuario objetivo, List<Usuario> usuarios) {
        Map<Integer, Double> numeradores = new HashMap<>();
        Map<Integer, Double> denominadores = new HashMap<>();

        for (Usuario otro : usuarios) {
            if (otro.getId() == objetivo.getId()) continue;
            double similitud = Similitud.coseno(objetivo, otro);
            if (similitud <= 0) continue;

            for (Map.Entry<Integer, Double> nota : otro.getCalificaciones().entrySet()) {
                if (!objetivo.haVisto(nota.getKey()) && nota.getValue() >= 3.5) {
                    numeradores.merge(nota.getKey(), similitud * nota.getValue(), Double::sum);
                    denominadores.merge(nota.getKey(), similitud, Double::sum);
                }
            }
        }

        Map<Integer, Double> resultado = new HashMap<>();
        numeradores.forEach((id, valor) ->
            resultado.put(id, valor / denominadores.get(id)));
        return resultado;
    }
}
