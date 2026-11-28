
package streamflix;

import streamflix.modelo.Pelicula;
import streamflix.modelo.Usuario;
import streamflix.servicio.AnalisisContenido;
import streamflix.servicio.RecomendadorHibrido;
import streamflix.servicio.ArbolDecision;
import streamflix.servicio.FiltradoColaborativo;
import streamflix.servicio.AnalizadorPreferencias;
import streamflix.servicio.EvaluadorModelo;
import streamflix.servicio.ExploradorRecursivo;
import streamflix.datos.DatosPrueba;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        // Configuración de salida para caracteres UTF-8.
        System.setOut(new java.io.PrintStream(
                System.out, true,
                java.nio.charset.StandardCharsets.UTF_8));

        System.setErr(new java.io.PrintStream(
                System.err, true,
                java.nio.charset.StandardCharsets.UTF_8));

        // Cargar datos de prueba.
        List<Pelicula> peliculas = DatosPrueba.peliculas();
        List<Usuario> usuarios = DatosPrueba.usuarios();

        Scanner sc = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("          STREAMFLIX - RECOMENDADOR");
        System.out.println("==============================================");

        // Mostrar usuarios disponibles.
        for (Usuario u : usuarios) {
            System.out.println(u.getId() + ". " + u.getNombre());
        }

        System.out.print("\nSeleccione un usuario (1-"
                + usuarios.size() + "): ");

        int idUsuario;

        try {
            idUsuario = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException ex) {
            System.out.println("Entrada no válida.");
            return;
        }

        // Buscar usuario seleccionado.
        Usuario usuario = usuarios.stream()
                .filter(u -> u.getId() == idUsuario)
                .findFirst()
                .orElse(null);

        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.println("\nUsuario seleccionado: "
                + usuario.getNombre());

        // 1. Análisis de preferencias.
        System.out.println("\n--- 1. ANÁLISIS DE PREFERENCIAS ---");

        new AnalizadorPreferencias().mostrar(usuario, peliculas);

        // 2. Filtrado colaborativo.
        System.out.println("\n--- 2. FILTRADO COLABORATIVO ---");

        Map<Integer, Double> cf =
                new FiltradoColaborativo()
                        .recomendar(usuario, usuarios);

        mostrarPuntuaciones(cf, peliculas);

        // 3. Análisis de contenido.
        System.out.println("\n--- 3. ANÁLISIS DE CONTENIDO ---");

        Map<Integer, Double> cb =
                new AnalisisContenido()
                        .recomendar(usuario, peliculas);

        mostrarPuntuaciones(cb, peliculas);

        // 4. Sistema híbrido.
        System.out.println("\n--- 4. SISTEMA HÍBRIDO ---");

        long inicio = System.nanoTime();

        Map<Integer, Double> hibrido =
                new RecomendadorHibrido()
                        .recomendar(usuario, usuarios, peliculas);

        long tiempo = System.nanoTime() - inicio;

        mostrarPuntuaciones(hibrido, peliculas);

        // 5. Árbol de decisiones.
        System.out.println("\n--- 5. ÁRBOL DE DECISIONES ---");

        ArbolDecision arbol = new ArbolDecision();

        hibrido.keySet().stream()
                .sorted((a, b) -> Double.compare(
                        hibrido.get(b), hibrido.get(a)))
                .limit(5)
                .forEach(id -> {
                    Pelicula p = buscar(peliculas, id);

                    if (p != null) {
                        System.out.println(p.getTitulo()
                                + " -> "
                                + arbol.clasificar(
                                        usuario, p, peliculas)
                                + " prioridad");
                    }
                });

        // 6. Recorrido recursivo.
        System.out.println("\n--- 6. RECORRIDO RECURSIVO ---");

        new ExploradorRecursivo().recorrer(peliculas, 0);

        // 7. Evaluación del modelo.
        System.out.println("\n--- 7. EVALUACIÓN ---");

        EvaluadorModelo evaluador = new EvaluadorModelo();

        evaluador.evaluarClasificacion(peliculas, usuario);

        evaluador.validacionCruzadaIlustrativa();

        // Comparación entre el sistema básico y el híbrido.
        int totalBasico = (int) peliculas.stream()
                .filter(p -> !usuario.haVisto(p.getId()))
                .filter(p -> p.getPopularidad() >= 85)
                .count();

        int totalHibrido = hibrido.size();

        evaluador.comparar(totalBasico, totalHibrido);

        System.out.printf(
                "Tiempo de generación del híbrido: %.3f ms%n",
                tiempo / 1_000_000.0
        );

        // 8. Sistema básico por popularidad.
        System.out.println(
                "\n--- 8. SISTEMA BÁSICO POR POPULARIDAD ---"
        );

        peliculas.stream()
                .filter(p -> !usuario.haVisto(p.getId()))
                .sorted(Comparator.comparingDouble(
                        Pelicula::getPopularidad).reversed())
                .limit(5)
                .forEach(p -> System.out.println(
                        p.getTitulo()
                        + " | Popularidad: "
                        + p.getPopularidad()
                ));

        System.out.println("\nProceso finalizado.");
    }

    // Mostrar las puntuaciones de las películas.
    private static void mostrarPuntuaciones(
            Map<Integer, Double> datos,
            List<Pelicula> peliculas) {

        if (datos.isEmpty()) {
            System.out.println(
                    "No se encontraron recomendaciones "
                    + "con los datos disponibles."
            );
            return;
        }

        datos.entrySet().stream()
                .sorted(Map.Entry
                        .<Integer, Double>comparingByValue()
                        .reversed())
                .limit(5)
                .forEach(e -> {
                    Pelicula p = buscar(peliculas, e.getKey());

                    if (p != null) {
                        System.out.printf(
                                "%s | Puntuación: %.3f%n",
                                p.getTitulo(),
                                e.getValue()
                        );
                    }
                });
    }

    // Buscar una película mediante su identificador.
    private static Pelicula buscar(
            List<Pelicula> peliculas,
            int id) {

        return peliculas.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
