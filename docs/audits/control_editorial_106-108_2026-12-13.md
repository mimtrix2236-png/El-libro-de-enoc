# Control editorial focal: capítulos 106–108 — 13 de diciembre de 2026

## Alcance

Se releen los borradores canónicos 106–108 en `docs/chapters/` y se comparan sus afirmaciones internas con las notas de fuentes que cada archivo declara. Es un control de coherencia editorial y de integridad documental; no es una colación de manuscritos ni una certificación de traducción.

## Hallazgos verificables en los borradores

### Capítulo 106 — nacimiento de Noé

- El archivo conserva explícitamente el orden tipográfico de Charles 1917: 106:17 aparece después de 106:14 y antes de 106:15–16. No debe “corregirse” ordenando automáticamente los números en una edición digital sin una decisión editorial visible.
- Las expresiones que Charles marca como corruptas en 106:2–3 no se reconstruyen. La repetición narrativa de 106:11 se mantiene en vez de suprimirse como duplicación.
- El suplemento entre corchetes de 106:16 se deja fuera del núcleo de la paráfrasis y se registra como intervención editorial.
- Las asignaciones de 4Q204, Chester Beatty–Michigan XII y Royal Ms. 5 E XIII se presentan como rangos fragmentarios citados de Stuckenbruck; el borrador no afirma inspección propia de los fragmentos.
- El *Genesis Apocryphon* (1Q20) y 4Q534–536 se identifican como tradiciones paralelas sobre Noé, no como copias de 1 Enoc 106.

**Control para integración:** el índice/lector debe preservar las referencias versiculares impresas y explicar el orden editorial, sin convertir el 17 en 15 ni alterar el contenido para que la secuencia numérica parezca continua.

### Capítulo 107 — cierre breve y nombre de Noé

- El borrador distingue la promesa de una generación justa (107:1) del episodio familiar de Lamec, Matusalén y Enoc (107:2–3).
- Las alternativas de traducción registradas para una partícula y para términos como “justicia” y “bien” se mantienen como datos del aparato secundario consultado; no se presentan como variantes manuscritas comprobadas por inspección.
- La mención de un fragmento 106:19–107:1 de procedencia no arqueológica comprobada no debe incorporarse al inventario de Qumrán como testimonio seguro.
- La ilustración conceptual que incluye un arca distante se identifica como contexto narrativo de la historia de Noé, no como escena expresamente narrada en 107.

**Control de recursos:** el borrador menciona tanto `chapter_107.svg` como `chapter_107_generated.svg`. Esta revisión no verificó el árbol completo, por lo que la ruta activa debe resolverse mediante inventario real y prueba del selector Android/PDF; no se debe inferir que ambos archivos existen.

### Capítulo 108 — admonición escatológica

- Se conserva como unidad literaria independiente, no como continuación indiferenciada del relato de Noé.
- La lectura de 108:4 marcada como dañada y la sintaxis difícil de 108:7 permanecen sin reconstrucción conjetural.
- Las imágenes de oscuridad, fuego, resplandor y destino se resumen sin imponer equivalencias doctrinales posteriores.
- La clasificación como transmitido en Ge'ez dentro del mapa de testigos consultado se formula como límite de la bibliografía revisada, no como prueba absoluta de que jamás existiera otra forma textual.

## Decisiones y tareas concretas

1. Mantener las tres paráfrasis etiquetadas como provisionales y no convertir sus notas en afirmaciones de colación directa.
2. En la app, representar 106:17 con su número original aunque su posición editorial en Charles sea no consecutiva; añadir una nota de orden para evitar confusión.
3. Resolver por inspección del repositorio la ruta real de la lámina 107 y comprobar que lector Android y generador PDF seleccionan el mismo archivo existente.
4. Revisar visualmente las láminas 106–108 y comprobar igualdad entre recursos editoriales y copias offline; registrar dimensiones y hashes. La existencia de un SVG no demuestra calidad de impresión.
5. Mantener separados los apéndices de paralelos noánicos y el capítulo 108; no mezclarlos con el cuerpo como si fueran testimonios equivalentes.

## Fuentes registradas en los borradores

- R. H. Charles, *The Book of Enoch* (SPCK, 1917), capítulos CVI–CVIII, en las transcripciones y enlaces citados individualmente en los borradores.
- Loren T. Stuckenbruck, *1 Enoch 91–108*, CEJL (De Gruyter, 2007), especialmente el comentario a 106:1–107:3 y el mapa de testigos, consultado mediante la vista previa bibliográfica indicada en los archivos.
- Para 107:1, el borrador registra además el PDF de MAQOM/Marquette con notas de variantes; se conserva como fuente secundaria y no como sustituto de una edición crítica completa.

## Límites

No se inspeccionaron fotografías de manuscritos, códices Ge'ez ni aparatos críticos completos. Tampoco se renderizaron las ilustraciones, se compararon hashes de assets, se ejecutó Android/Gradle ni se generó PDF en esta revisión. No se declara verificación filológica definitiva, calidad de imprenta ni build exitoso.
