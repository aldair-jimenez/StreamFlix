# StreamFlix - Prototipo académico

## Requisitos
- JDK 17 o superior
- Apache NetBeans 25

## Abrir
1. Descomprime `StreamFlix.zip`.
2. En NetBeans: File > Open Project.
3. Selecciona la carpeta `StreamFlix` (contiene `pom.xml`).
4. Espera a que Maven cargue el proyecto.
5. Ejecuta `com.streamflix.Main`.

## Datos
Todos los usuarios, películas y calificaciones son ficticios y se utilizan únicamente para demostrar el funcionamiento.

## Componentes
- Análisis de preferencias.
- Filtrado colaborativo con similitud coseno.
- Análisis basado en géneros.
- Combinación híbrida ponderada.
- Clasificación didáctica mediante reglas tipo árbol.
- Recorrido recursivo.
- Métricas demostrativas y esquema de validación cruzada.
- Comparación con ranking por popularidad.

## Limitaciones importantes
Este es un prototipo académico pequeño, no un modelo industrial entrenado con millones de registros. La validación cruzada se muestra como procedimiento y debe implementarse sobre particiones reales antes de afirmar resultados experimentales. Las métricas impresas son demostrativas sobre datos ficticios conocidos. El árbol de decisiones incluido usa reglas explícitas para explicar la clasificación; no es un árbol entrenado automáticamente.
