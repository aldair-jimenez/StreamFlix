package streamflix.modelo;

import java.util.HashMap;
import java.util.Map;

public class Usuario {
    private final int id;
    private final String nombre;
    private final Map<Integer, Double> calificaciones = new HashMap<>();

    public Usuario(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public void calificar(int peliculaId, double nota) {
        if (nota < 1 || nota > 5) throw new IllegalArgumentException("La nota debe estar entre 1 y 5.");
        calificaciones.put(peliculaId, nota);
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public Map<Integer, Double> getCalificaciones() { return calificaciones; }
    public boolean haVisto(int peliculaId) { return calificaciones.containsKey(peliculaId); }
}
