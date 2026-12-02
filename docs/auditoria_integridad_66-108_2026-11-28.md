# Auditoría de integridad documental y visual — capítulos 66–108

**Fecha:** 28 de noviembre de 2026  
**Editor:** Mauro Iván Maidana  
**Alcance:** inspección del árbol Git recursivo de la rama `main`, comparación de nombres/SHA de assets y lectura de los SVG para identificar previews raster embebidas. No equivale a evaluación estética experta ni a revisión del texto fuente.

## Integridad de archivos

- **43/43** archivos de paráfrasis individual existen: `docs/chapters/66_capitulo_66_parafrasis.md` hasta `docs/chapters/108_capitulo_108_parafrasis.md`, con prefijo de tres dígitos para 100–108.
- **43/43** SVG editoriales existen en `assets/illustrations/chapter_N.svg`.
- **43/43** copias Android existen en `app/src/main/assets/illustrations/chapter_N.svg`.
- Los SHA de blob de las 43 parejas editorial/Android coinciden: no se detectaron copias desactualizadas.
- Esta comprobación confirma presencia e identidad de archivos, no que cada dibujo represente con precisión todos los detalles del capítulo.

## Previews generadas integradas

Se detectaron doce capítulos con imagen raster generada incorporada al recurso activo del lector:

| Capítulo | Forma de integración |
|---|---|
| 89 | JPEG embebido en `chapter_89.svg` |
| 92 | `chapter_92_generated.svg`, seleccionado por el lector |
| 94 | JPEG embebido en `chapter_94.svg` |
| 95 | JPEG embebido en `chapter_95.svg` |
| 97 | `chapter_97_generated.svg`, seleccionado por el lector |
| 99 | JPEG embebido en `chapter_99.svg` |
| 100 | JPEG embebido en `chapter_100.svg` |
| 102 | JPEG embebido en `chapter_102.svg` |
| 104 | JPEG embebido en `chapter_104.svg` |
| 105 | JPEG embebido en `chapter_105.svg` |
| 106 | `chapter_106_generated.svg`, seleccionado por el lector |
| 107 | `chapter_107_generated.svg`, seleccionado por el lector |
| 108 | JPEG embebido en `chapter_108.svg` |

El capítulo 76 tiene además `assets/generated/chapter_76_winds_gates_preview.jpg`, pero el inventario indica que no está integrado en el lector.

## Capítulos cuyo recurso principal sigue siendo vectorial

No se encontró raster embebido ni archivo alternativo `*_generated.svg` activo para:  
**66–88, 90–91, 93, 96, 98, 101 y 103** (30 capítulos).

Estos SVG son composiciones vectoriales específicas de capítulo; no se los clasifica como ilustraciones generadas ni como masters de imprenta. Deben pasar revisión visual y, donde el concepto no sea suficientemente específico, rediseño antes de aprobarse.

## Límites de calidad y producción

1. Las previews generadas son pequeñas y se diseñaron para el lector móvil; no sustituyen masters de 300 dpi ni archivos de impresión.
2. El master generado 1024×1536 del capítulo 108 se conserva temporalmente en el entorno de trabajo como `/mnt/data/chapter_108_master.jpg`, pero no está archivado en GitHub.
3. Los masters de otros capítulos generados tampoco se consideran archivados por el mero hecho de existir una preview SVG.
4. No se realizó inspección de todas las imágenes en una pantalla física ni prueba de impresión.
5. La presencia de una ilustración no valida la interpretación textual; cada escena debe contrastarse con su paráfrasis y sus notas.

## Próxima prioridad visual

- Revisar los 30 capítulos con SVG vectorial solamente, empezando por los capítulos 103, 101, 98, 96 y 93.
- Mantener los conceptos anteriores cuando se genere una lámina nueva, con nombres `*_vector_concept.svg`.
- Archivar masters de alta resolución y registrar tamaño, SHA-256, licencia/procedencia y estado de aprobación antes de preparar el PDF.


## Addendum — 29 de noviembre de 2026

- Se generó una ilustración original específica para el capítulo 105 y se integró como preview JPEG 128×192 embebida en los SVG editorial y Android. El concepto vectorial anterior se conserva como `chapter_105_vector_concept.svg`.
- La escena representa la transmisión de sabiduría a los hijos de la tierra: un maestro entrega un rollo a tres jóvenes oyentes en un patio antiguo. No fija una identidad doctrinal para «mi Hijo».
- Recuento actualizado: 13 capítulos con preview raster generada integrada; 30 capítulos mantienen SVG vectorial como recurso principal. La auditoría es de presencia e identidad de archivos, no una aprobación estética o crítica.
- El master 1024×1536 sigue fuera del repositorio; la preview no es apta para imprenta.


## Addendum — 2 de diciembre de 2026

- Se generó una lámina específica para el capítulo 66: ángel alado que contiene una compuerta de piedra y bronce frente a las aguas subterráneas. La preview JPEG de 128×192 px está embebida en `assets/illustrations/chapter_66.svg` y en la copia Android; el vector conceptual previo se preservó como `chapter_66_vector_concept.svg` en ambos árboles.
- El inventario actualizado cuenta **16/43** capítulos con preview raster generada integrada: 66, 89, 92, 94, 95, 97, 99, 100, 101, 102, 103, 104, 105, 106, 107 y 108. Permanecen **27/43** con SVG vectorial como recurso principal: 67–88, 90, 91, 93, 96 y 98.
- La preview de 76 continúa como archivo separado no integrado. Las previews son recursos de pantalla, no masters de imprenta.
- Master de capítulo 66: PNG 1024×1536, SHA-256 `ddc24efe54bedd53b370fae729f583ec0606e41c9580217a7414645f63bfeec0`; no archivado en GitHub. Preview embebida: SHA-256 `b4b417ad0b60e9e85b00bcbfc05cbe65e55d0c18543987cf55c8bf394a3df8a8`.
- Esta auditoría comprueba presencia, ruta y hash de preview, no aprobación artística, fidelidad textual ni calidad de impresión. El QA de pantalla física y la revisión de las 43 escenas siguen pendientes.
