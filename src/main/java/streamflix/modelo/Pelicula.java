package streamflix.modelo;

import java.util.Set;

public class Pelicula {
    private final int id;
    private final String titulo;
    private final Set<String> generos;
    private final String director;
    private final int anio;
    private final double popularidad;

    public Pelicula(int id, String titulo, Set<String> generos,
                    String director, int anio, double popularidad) {
        this.id = id;
        this.titulo = titulo;
        this.generos = Set.copyOf(generos);
        this.director = director;
        this.anio = anio;
        this.popularidad = popularidad;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public Set<String> getGeneros() { return generos; }
    public String getDirector() { return director; }
    public int getAnio() { return anio; }
    public double getPopularidad() { return popularidad; }

    @Override
    public String toString() {
        return titulo + " | " + String.join(", ", generos)
                + " | " + anio + " | Popularidad: " + popularidad;
    }
}
