
package streamflix.datos;

import streamflix.modelo.Pelicula;
import streamflix.modelo.Usuario;
import java.util.*;

public class DatosPrueba {

    public static List<Pelicula> peliculas() {

        return List.of(
            new Pelicula(1, "Interestelar",
                Set.of("Ciencia ficción", "Drama"),
                "Christopher Nolan", 2014, 95),

            new Pelicula(2, "Matrix",
                Set.of("Ciencia ficción", "Acción"),
                "Lana Wachowski", 1999, 92),

            new Pelicula(3, "El origen",
                Set.of("Ciencia ficción", "Suspenso"),
                "Christopher Nolan", 2010, 90),

            new Pelicula(4, "Titanic",
                Set.of("Romance", "Drama"),
                "James Cameron", 1997, 88),

            new Pelicula(5, "Coco",
                Set.of("Animación", "Aventura"),
                "Lee Unkrich", 2017, 91),

            new Pelicula(6, "John Wick",
                Set.of("Acción", "Suspenso"),
                "Chad Stahelski", 2014, 86),

            new Pelicula(7, "Blade Runner 2049",
                Set.of("Ciencia ficción", "Drama"),
                "Denis Villeneuve", 2017, 89),

            new Pelicula(8, "Toy Story",
                Set.of("Animación", "Aventura"),
                "John Lasseter", 1995, 87),

            new Pelicula(9, "El conjuro",
                Set.of("Terror", "Suspenso"),
                "James Wan", 2013, 85),

            new Pelicula(10, "Misión imposible",
                Set.of("Acción", "Aventura"),
                "Christopher McQuarrie", 2018, 84),

            new Pelicula(11, "La llegada",
                Set.of("Ciencia ficción", "Drama"),
                "Denis Villeneuve", 2016, 83),

            new Pelicula(12, "En busca de la felicidad",
                Set.of("Drama"),
                "Gabriele Muccino", 2006, 82)
        );
    }

    public static List<Usuario> usuarios() {

        // Usuario 1: Ana
        Usuario u1 = new Usuario(1, "Ana");

        u1.calificar(1, 5);
        u1.calificar(2, 5);
        u1.calificar(3, 4);
        u1.calificar(4, 2);
        u1.calificar(5, 3);
        u1.calificar(6, 2);
        u1.calificar(7, 5);
        u1.calificar(8, 3);
        u1.calificar(10, 3);
        u1.calificar(11, 5);

        // Usuario 2: Luis
        Usuario u2 = new Usuario(2, "Luis");

        u2.calificar(1, 5);
        u2.calificar(2, 4);
        u2.calificar(3, 5);
        u2.calificar(4, 2);
        u2.calificar(5, 3);
        u2.calificar(6, 4);
        u2.calificar(7, 4);
        u2.calificar(8, 3);
        u2.calificar(10, 4);
        u2.calificar(11, 5);

        // Usuario 3: Maria
        Usuario u3 = new Usuario(3, "Maria");

        u3.calificar(1, 3);
        u3.calificar(2, 2);
        u3.calificar(3, 2);
        u3.calificar(4, 5);
        u3.calificar(5, 5);
        u3.calificar(6, 1);
        u3.calificar(7, 3);
        u3.calificar(8, 5);
        u3.calificar(9, 2);
        u3.calificar(12, 4);

        // Usuario 4: Carlos
        Usuario u4 = new Usuario(4, "Carlos");

        u4.calificar(1, 3);
        u4.calificar(2, 4);
        u4.calificar(3, 3);
        u4.calificar(4, 2);
        u4.calificar(5, 2);
        u4.calificar(6, 5);
        u4.calificar(7, 3);
        u4.calificar(8, 2);
        u4.calificar(9, 2);
        u4.calificar(10, 5);

        // Usuario 5: Sofia
        Usuario u5 = new Usuario(5, "Sofia");

        u5.calificar(1, 4);
        u5.calificar(2, 4);
        u5.calificar(3, 5);
        u5.calificar(4, 3);
        u5.calificar(5, 4);
        u5.calificar(6, 2);
        u5.calificar(7, 5);
        u5.calificar(8, 4);
        u5.calificar(11, 4);
        u5.calificar(12, 3);

        return new ArrayList<>(
                List.of(u1, u2, u3, u4, u5)
        );
    }
}
