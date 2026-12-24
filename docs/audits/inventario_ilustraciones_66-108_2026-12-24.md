# Inventario técnico de ilustraciones 66–108

**Fecha:** 24 de diciembre de 2026  
**Responsable editorial:** Mauro Iván Maidana  
**Alcance:** inspección del árbol Git de la rama `main`; no equivale a revisión visual de cada lámina.

## Resultado de presencia y sincronización

Se inspeccionó el árbol recursivo de GitHub (`git/trees/main?recursive=1`) y se compararon los SHA de blobs de los archivos base por capítulo.

| Comprobación | Resultado |
|---|---:|
| Capítulos del rango 66–108 | 43 |
| SVG base en `assets/illustrations/` | 43/43 |
| SVG base en `app/src/main/assets/illustrations/` | 43/43 |
| Pares editorial/Android con SHA idéntico | 43/43 |
| SHA distintos entre los 43 SVG base | 43 |
| SVG base faltantes en cualquiera de las dos ubicaciones | 0 |

**Conclusión limitada:** no hay faltantes de archivo base y las copias editoriales/Android coinciden byte a byte en el HEAD inspeccionado. Los 43 SHA distintos demuestran que no se reutilizó un mismo archivo idéntico para todos los capítulos; no demuestran por sí solos que cada composición sea iconográficamente adecuada o suficientemente distinta. Eso requiere inspección visual capítulo por capítulo.

## Recursos adicionales identificados

El árbol contiene variantes o conceptos adicionales, entre ellos:

- `chapter_89_vector_concept.svg`;
- `chapter_92_generated.svg` y `chapter_92_vector_concept.svg`;
- `chapter_97_generated.svg`;
- `chapter_100_generated_preview.jpg` y `chapter_100_vector_concept.svg`;
- conceptos alternativos 101–105 y 108;
- `chapter_106_generated.svg` y `chapter_107_generated.svg`;
- `chapter_102_generated.svg`, `chapter_103`–`chapter_105` con conceptos vectoriales alternativos.

El README de arte registra previews raster embebidos en SVG para varios capítulos, en resoluciones pequeñas (por ejemplo 64×96, 96×144, 128×192 o 160×240). Esas previews sirven como recursos de lectura, no como masters de imprenta.

## Capítulo 80 — generación reciente no archivada

Se generó una ilustración original específica de 1 Enoc 80, en 1024×1536, con Uriel señalando el desorden de luminares sobre campos secos y cosechas demoradas. El archivo de trabajo no se transfirió a GitHub en esta ejecución. Por tanto:

- no aparece en el árbol Git;
- no tiene ruta versionada ni SHA de repositorio;
- no se considera integrada al lector;
- el SVG capítulo 80 existente sigue siendo el recurso offline conocido.

## QA todavía pendiente

1. Abrir/renderizar visualmente los 43 SVG base y comprobar que los sujetos y símbolos correspondan a cada capítulo, no solo que los archivos sean distintos.
2. Revisar legibilidad, márgenes, contraste sepia y consistencia de pergamino a tamaño de teléfono y de página impresa.
3. Revisar las variantes generadas y conservar los conceptos previos sin sobrescribirlos.
4. Archivar los masters raster de alta resolución que aún existen solo como previews embebidos o archivos temporales.
5. Verificar que el selector del lector cargue el archivo esperado para cada capítulo y que no haya rutas rotas; la igualdad de los blobs no prueba el comportamiento del WebView.
6. Ejecutar build Android y prueba en dispositivo; exportar y revisar PDF de imprenta.

**Limitación:** esta auditoría fue de estructura y hashes del árbol Git, no de renderizado gráfico, manuscritos, PDF ni ejecución Android.
