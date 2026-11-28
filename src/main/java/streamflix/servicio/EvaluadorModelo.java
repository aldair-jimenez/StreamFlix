
package streamflix.servicio;

import streamflix.modelo.Pelicula;
import streamflix.modelo.Usuario;
import streamflix.datos.DatosPrueba;
import java.util.*;

public class EvaluadorModelo {

    private final RecomendadorHibrido recomendador =
            new RecomendadorHibrido();

    private static final int K = 3;
    private static final int FOLDS = 5;

    public void evaluarClasificacion(
            List<Pelicula> peliculas, Usuario usuario) {

        System.out.println("\n--- EVALUACION DEL SISTEMA ---");

        ejecutarValidacionCruzada(peliculas, usuario);
    }

    public void validacionCruzadaIlustrativa() {
        System.out.println(
                "\nLa validacion cruzada 5-Fold "
                + "ya fue ejecutada."
        );
    }

    private void ejecutarValidacionCruzada(
            List<Pelicula> peliculas, Usuario usuario) {

        Map<Integer, Double> calificaciones =
                new HashMap<>(usuario.getCalificaciones());

        List<Integer> ids =
                new ArrayList<>(calificaciones.keySet());

        if (ids.size() < FOLDS) {
            System.out.println(
                    "Se necesitan al menos cinco calificaciones."
            );
            return;
        }

        Collections.shuffle(ids, new Random(42));

        List<Set<Integer>> particiones = new ArrayList<>();

        for (int i = 0; i < FOLDS; i++) {
            particiones.add(new HashSet<>());
        }

        for (int i = 0; i < ids.size(); i++) {
            particiones.get(i % FOLDS).add(ids.get(i));
        }

        int totalAciertos = 0;
        int totalRelevantes = 0;

        double sumaNdcg = 0;

        System.out.println(
                "\n--- VALIDACION CRUZADA 5-FOLD ---"
        );

        System.out.println(
                "Evaluacion de las " + K
                + " primeras recomendaciones."
        );

        for (int fold = 0; fold < FOLDS; fold++) {

            Set<Integer> prueba = particiones.get(fold);

            Set<Integer> entrenamiento =
                    new HashSet<>(ids);

            entrenamiento.removeAll(prueba);

            Usuario usuarioEntrenamiento =
                    crearUsuarioTemporal(
                            usuario,
                            calificaciones,
                            entrenamiento
                    );

            // Peliculas relevantes conocidas en el conjunto de prueba.
            Set<Integer> relevantes = new HashSet<>();

            for (int id : prueba) {
                if (calificaciones.get(id) >= 4.0) {
                    relevantes.add(id);
                }
            }

            // Generar recomendaciones para todo el catalogo disponible.
            Map<Integer, Double> puntuaciones =
                    recomendador.recomendar(
                            usuarioEntrenamiento,
                            construirUsuarios(
                                    usuarioEntrenamiento,
                                    usuario
                            ),
                            peliculas
                    );

            // Obtener las K mejores sin filtrar por el conjunto de prueba.
            List<Integer> topK =
                    obtenerTopK(puntuaciones, K);

            int aciertos = 0;

            for (int id : topK) {
                if (relevantes.contains(id)) {
                    aciertos++;
                }
            }

            double precision =
                    (double) aciertos / K;

            double recall =
                    division(aciertos, relevantes.size());

            double f1 =
                    division(
                            2 * precision * recall,
                            precision + recall
                    );

            double ndcg =
                    calcularNdcg(topK, relevantes);

            totalAciertos += aciertos;
            totalRelevantes += relevantes.size();
            sumaNdcg += ndcg;

            System.out.printf(
                    "Fold %d | Relevantes: %d | "
                    + "Aciertos: %d | Precision@%d: %.2f | "
                    + "Recall@%d: %.2f | F1: %.2f | NDCG@%d: %.2f%n",
                    fold + 1,
                    relevantes.size(),
                    aciertos,
                    K, precision,
                    K, recall,
                    f1,
                    K, ndcg
            );
        }

        // Metricas globales de los cinco folds.
        double precisionGlobal =
                (double) totalAciertos / (FOLDS * K);

        double recallGlobal =
                division(totalAciertos, totalRelevantes);

        double f1Global =
                division(
                        2 * precisionGlobal * recallGlobal,
                        precisionGlobal + recallGlobal
                );

        double ndcgPromedio =
                sumaNdcg / FOLDS;

        System.out.println("\n--- RESULTADOS GLOBALES ---");

        System.out.printf(
                "Precision@%d global: %.2f%n",
                K, precisionGlobal
        );

        System.out.printf(
                "Recall@%d global: %.2f%n",
                K, recallGlobal
        );

        System.out.printf(
                "F1-Score global: %.2f%n",
                f1Global
        );

        System.out.printf(
                "NDCG@%d promedio: %.2f%n",
                K, ndcgPromedio
        );

        System.out.println(
                "Aciertos totales: " + totalAciertos
        );

        System.out.println(
                "Peliculas relevantes evaluadas: "
                + totalRelevantes
        );
    }

    private List<Usuario> construirUsuarios(
            Usuario temporal, Usuario original) {

        List<Usuario> lista = new ArrayList<>();

        for (Usuario u : DatosPrueba.usuarios()) {
            if (u.getId() != original.getId()) {
                lista.add(u);
            }
        }

        lista.add(temporal);

        return lista;
    }

    private Usuario crearUsuarioTemporal(
            Usuario original,
            Map<Integer, Double> calificaciones,
            Set<Integer> entrenamiento) {

        Usuario temporal =
                new Usuario(
                        original.getId(),
                        original.getNombre()
                );

        for (int id : entrenamiento) {
            temporal.calificar(id, calificaciones.get(id));
        }

        return temporal;
    }

    private List<Integer> obtenerTopK(
            Map<Integer, Double> puntuaciones,
            int cantidad) {

        List<Map.Entry<Integer, Double>> lista =
                new ArrayList<>(puntuaciones.entrySet());

        lista.sort((a, b) -> {
            int comparacion =
                    Double.compare(b.getValue(), a.getValue());

            if (comparacion == 0) {
                return Integer.compare(a.getKey(), b.getKey());
            }

            return comparacion;
        });

        List<Integer> resultado = new ArrayList<>();

        for (int i = 0; i < Math.min(cantidad, lista.size()); i++) {
            resultado.add(lista.get(i).getKey());
        }

        return resultado;
    }

    private double calcularNdcg(
            List<Integer> recomendaciones,
            Set<Integer> relevantes) {

        double dcg = 0.0;

        for (int i = 0; i < recomendaciones.size(); i++) {

            if (relevantes.contains(recomendaciones.get(i))) {
                dcg += 1.0 / (Math.log(i + 2) / Math.log(2));
            }
        }

        int cantidadIdeal =
                Math.min(K, relevantes.size());

        double idcg = 0.0;

        for (int i = 0; i < cantidadIdeal; i++) {
            idcg += 1.0 / (Math.log(i + 2) / Math.log(2));
        }

        return idcg == 0 ? 0 : dcg / idcg;
    }

    public void comparar(
            int totalBasico, int totalHibrido) {

        System.out.println(
                "\n--- COMPARACION DE SISTEMAS ---"
        );

        System.out.println(
                "Peliculas disponibles en sistema basico: "
                + totalBasico
        );

        System.out.println(
                "Peliculas disponibles en sistema hibrido: "
                + totalHibrido
        );

        System.out.println(
                "Estos valores representan cantidades, "
                + "no una comparacion de precision."
        );
    }

    private double division(double a, double b) {
        return b == 0 ? 0 : a / b;
    }
}
