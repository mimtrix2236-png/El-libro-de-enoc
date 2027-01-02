# Registro de progreso

## 21 de noviembre de 2026 — corrección de cambio de capítulo para ilustración 107
- En la función de actualización del WebView, el asset de 107 se cargaba como chapter_107.svg aunque al crear el WebView se usaba chapter_107_generated.svg. Corregí el selector para que los capítulos 106 y 107 usen el asset generado en ambos caminos (creación y cambio de capítulo).
- La corrección está en MainActivity.kt; verificación de CI pendiente. No se ha probado en un teléfono.

## 21 de noviembre de 2026 — arte generado e integración del capítulo 89
- Generé una ilustración original específica para 1 Enoc 89: el rebaño y carnero guía, depredadores, casa/torre y Enoc como escriba; es una composición simbólica de la alegoría extensa, no una escena literal única.
- Reemplacé el asset SVG del capítulo 89 en el directorio editorial y en Android por un preview JPEG embebido (128×192), para uso offline. Archivado el vector conceptual anterior como assets/illustrations/chapter_89_vector_concept.svg.
- Actualicé el borrador 89 y el inventario de assets con procedencia, resolución y estado de integración. El master 1024×1536 todavía no está archivado en el repositorio; la preview no es calidad de imprenta.
- **Pendiente de verificación:** CI/build tras los cambios de arte; no se comprobó en dispositivo ni el render SVG ni la calidad en pantalla.
- Próximo foco: hacer CI del cambio de asset, seguir el QA de ilustraciones 76–108 y revisar el lector/app antes de la edición PDF.

## 19 de noviembre de 2026 — revisión documental de capítulos 76–82
- Revisé los siete borradores 76–82 y sus fuentes citadas; añadí notas de testigos, variantes, numeración y límites del cotejo a los archivos individuales.
- Creé `docs/auditoria_76-82_fuentes.md` con resumen de la revisión y referencias.
- Confirmé en el perfil académico de 4Q210 (Machiela 2023) que los fragmentos corresponden a partes de 1 Enoc 76–78 y que el arameo y el etiópico no son idénticos; registré las asignaciones fragmentarias y la cautela sobre ellas.
- Registré variantes: etimologías de direcciones en 77; 4Q210 frg. 1 iii en 78:6–8; ubicación tentativa de 4Q209 frg. 26 para 78:17–79:2; suplemento de Charles en 79:4; ausencia de fragmento asignado a 80 en la lista consultada; lectura 3/7 “santos” en 81:5; fragmento 4Q209 frg. 28 para 82:9–13.
- No se cotejaron fotografías ni aparatos críticos completos. No se afirma verificación filológica final.
- Siguiente tarea editorial: continuar auditando 83–90 con fuente, fragmentos, variantes, estructura y paráfrasis; después 91–108. Paralelamente, revisar assets y la integración Android/PDF.


## 19 de noviembre de 2026 — capítulos 83–90
- Añadí notas de cotejo documental a las ocho paráfrasis 83–90 y creé `docs/auditoria_83-90_fuentes.md`.
- Confirmé la variante de extensión en 1 Enoc 89:1b–9: el resumen del artículo de Drawnel reporta que 4Q206 frags. 8 I y 9 tienen una versión aramea más corta que la etiópica.
- Registré la cautela de Dugan (2023) sobre la división propuesta en 89:55–58 y la falta de evidencia Qumrán para la “Apocalypse of the Birds” 89:59–90:42 dentro de los fragmentos revisados; no se toma como ausencia concluyente.
- No se cotejaron fotografías ni aparatos críticos completos. Las notas identifican interpretaciones como tales y no presentan el borrador como traducción crítica.
- Se generó una ilustración específica para capítulo 76; se subió al repo como preview comprimido de 160×160, no como arte final ni recurso integrado. Registro: `assets/generated/README.md`.
- Siguiente: continuar cotejo 91–95 y luego 96–108; en paralelo, mejorar resolución/estilo e integrar ilustraciones y revisar lector/build.


## 19 de noviembre de 2026 — capítulos 91–95
- Añadí notas críticas por capítulo 91–95 y un documento de auditoría `docs/auditoria_91-95_fuentes.md`.
- Detecté y corregí una omisión de contenido en capítulo 93: la paráfrasis inicial solo cubría 93:1–10; agregué una paráfrasis de 93:11–14 y registré su vínculo con la Epístola, separado de la Apocalipsis de las Semanas.
- Registré que 4Q212 preserva partes de 91–94 y que el orden Ge'ez de 91–93 difiere del orden reconstruido con el testimonio arameo; las asignaciones son fragmentarias y no se cotejaron fotos directamente.
- 94:1–2 tiene un fragmento asignado; 94:3–11 y 95 no se consideran corroborados por 4Q212 en esta revisión.
- **Siguiente:** auditoría de 96–100, y luego 101–108; todavía faltan cotejos directos de manuscritos, traducción final, app/PDF/APK e ilustraciones finales.


## 19 de noviembre de 2026 — capítulos 96–100
- Añadí notas de testigos/lagunas a las paráfrasis 96–100 y creé `docs/auditoria_96-100_fuentes.md`.
- Identifiqué el testimonio griego Chester Beatty-Michigan XII como parcial: 97:6–104:13 (con lagunas) y 106:1–107:3; no cubre 96 ni 97:1–5. El catálogo 4care se consultó, no se leyeron imágenes del papyrus.
- Registré que no se asigna un testimonio Qumrán arameo directo a 96–100 en la lista consultada; no se afirma corroboración manuscrita de esos capítulos.
- Próxima tarea: 101–105 y luego 106–108; verificar el contenido de 105 y 108 (tradición Ge'ez), el apéndice de nacimiento de Noé y la continuidad de los testigos griegos/latinos.


## 19 de noviembre de 2026 — capítulos 101–105
- Añadí notas de testigos y límites de cotejo a 101–105 y creé `docs/auditoria_101-105_fuentes.md`.
- Registré el rango parcial del papyrus griego Chester Beatty-Michigan XII (97:6–104:13 y 106:1–107:3) y el fragmento arameo 4Q204 asignado a 104:13–105:2; no se afirma que se hayan leído directamente los manuscritos.
- En capítulo 105 anoté que su ausencia del papyrus griego no prueba interpolación tardía, pues hay un testimonio arameo fragmentario; la frase “su hijo” queda sin interpretación doctrinal definitiva.
- Próxima tarea: audit 106–108, birth-of-Noah appendix and eschatological admonition, then source/copyright review and app integration.


## 19 de noviembre de 2026 — capítulos 106–108
- Añadí notas de testigos y límites a 106–108 y creé `docs/auditoria_106-108_fuentes.md`.
- Registré el alcance fragmentario de 4Q204, Greek Chester Beatty-Michigan y Latin Royal Ms. 5 E XIII para 106–107. Las tradiciones de 1Q20/4Q534–536 se separan como paralelos, no como texto idéntico.
- Capítulo 108 quedó marcado como apéndice independiente y Ethiopic-only en los testigos consultados, sin testimonio Aramaic/Greek/Coptic/Latin identificado; la fecha posterior se presenta como hipótesis.
- **Hito de borradores:** 108 archivos de capítulos están presentes; las paráfrasis 66–108 ahora llevan notas críticas de fuente y límites de evidencia (esto no equivale a traducción versicular final ni cotejo directo de manuscritos).
- Próxima tarea: auditar 1–108 de forma integral, normalizar índice, revisar capítulos 1–65, apéndices, bibliografía, derechos, integrar contenido al Android reader, completar arte de capítulos, PDF y build APK.


## 19 de noviembre de 2026 — auditoría combinada 66–108 y corrección CI
- Actualicé `docs/auditoria_capitulos_66-108.md` con seis informes nuevos (76–82, 83–90, 91–95, 96–100, 101–105 y 106–108), límites de testigos y referencias.
- Los 108 archivos de capítulo están presentes. 66–108 tienen notas de cotejo documental, pero son paráfrasis provisional y las notas no equivalen a cotejo directo de manuscritos.
- La imagen generada para 76 se conserva en el repositorio como preview 160×160; no está integrada al lector y no es final de imprenta.
- CI falló en `LaterEnocContent66_80.kt` por un paréntesis faltante después de capítulo 66; corregido en commit `78a256b5d5433821be2063e3001142ecf1532047`. La verificación de esa corrección aún está pendiente.
- Próximo foco: confirmar build, revisar catálogo Android 66–108 (notas de capítulo y unidades completas), auditar fuentes 1–65 y cerrar contenido de preliminares, glosario, apéndices y PDF.


## 19 de noviembre de 2026 — expansión versicular 76–78
- Expandí 76 (14 unidades), 77 (8) y 78 (17) a paráfrasis originales por referencia de versículo, usando Charles 1917 como texto de trabajo y conservando notas de restauraciones, variantes y numerales inciertos.
- Integré esas unidades en el catálogo Android offline (`LaterEnocContent66_80.kt`) para lectura y añadí un test de catálogo que verifica el número y la secuencia de referencias.
- La build anterior con fix de paréntesis capítulo 66 (`78a256b`) pasó; la compilación de los nuevos cambios de 76–78 está pendiente de CI.
- Próximo capítulo en secuencia: 79. No se afirma traducción directa ni cotejo crítico final.


## 19 de noviembre de 2026 — expansión versicular capítulo 79
- Expandí capítulo 79 a seis paráfrasis por referencia y lo integré al catálogo Android offline.
- Registré la restauración editorial de 79:4 y el cálculo de 177 días/25 semanas + 2 días como datos transmitidos con cautela, no como reconstrucción segura.
- El test de catálogo ahora verifica 76–79 (14, 8, 17 y 6 unidades).
- CI del conjunto 76–79 está pendiente; la corrección de paréntesis del catálogo ya pasó en run 44543772744.
- Siguiente: capítulo 80.


## 19 de noviembre de 2026 — expansión versicular capítulo 80
- Expandí capítulo 80 a ocho paráfrasis por referencia e integré el contenido en el lector offline.
- Conservé como suplementos editoriales (no lecturas seguras) las frases que Charles marca entre corchetes en 80:5 y 80:7; anoté que no se asigna fragmento arameo directo a 80 en el mapeo consultado.
- El test de catálogo ahora verifica 76–80 (14, 8, 17, 6 y 8 unidades).
- CI de los cambios 76–80 sigue pendiente; el fix de sintaxis anterior está verificado exitosamente.
- Siguiente: capítulo 81, tablas celestiales y misión.


## 19 de noviembre de 2026 — expansión versicular capítulos 81–82
- Expandí 81 a 10 paráfrasis y 82 a 20 paráfrasis por referencia, y los integré en el catálogo Android offline.
- En 81:5 la paráfrasis no fija “tres” o “siete” seres porque la fuente secundaria informa una variante; en 82:9–13 anoté el testimonio fragmentario 4Q209 frg. 28 y las variantes de nombres/numerales.
- El test de catálogo ahora verifica capítulos 76–82 (14, 8, 17, 6, 8, 10 y 20 unidades).
- CI del conjunto sigue pendiente; la compilación con la corrección de paréntesis del capítulo 66 sí pasó previamente.
- Siguiente capítulo: 83, Dream Visions.


## 19 de noviembre de 2026 — expansión versicular capítulos 83–85
- Expandí capítulos 83, 84 y 85 a paráfrasis por versículo (11, 6 y 10 unidades) e integré el texto en el lector offline.
- En 83 anoté la ausencia de testimonio Qumrán directo en el catálogo consultado; 84:3 deja fuera un suplemento editorial de Charles; 85 se mantiene alegoría sin fijar identificaciones históricas.
- El test de catálogo ahora verifica 76–85 (14, 8, 17, 6, 8, 10, 20, 11, 6 y 10 unidades).
- Próxima tarea: capítulo 86, la caída de estrellas y los gigantes.


## 19 de noviembre de 2026 — expansión versicular capítulos 86–88
- Expandí capítulos 86, 87 y 88 a paráfrasis por versículo (6, 4 y 3 unidades) e integré al catálogo offline.
- La alegoría se conserva sin fijar identificaciones históricas; 88:3 tiene asignación fragmentaria 4Q206 en una fuente secundaria, no cotejada directamente.
- El test de catálogo ahora verifica 76–88 con conteos por capítulo.
- Próxima tarea: capítulo 89, el diluvio y la historia alegórica, que requiere dividirse en unidades para no resumir demasiado.


## 19 de noviembre de 2026 — capítulo 89 dividido por unidades
- Reorganicé el borrador extenso de capítulo 89 en 13 rangos narrativos, del diluvio hasta el registro de los pastores, y lo integré al lector offline.
- La diferencia aramea/Ge'ez de 89:1b–9 queda anotada: 4Q206 frags. 8 I y 9 se reportan como versión aramea más corta; el resumen por rangos no sustituye el cotejo versicular.
- Añadí test para verificar la secuencia exacta de rangos del capítulo 89.
- Próximo: capítulo 90 y cierre del bloque 83–90.


## 19 de noviembre de 2026 — capítulo 90 y cierre de Dream Visions
- Dividí capítulo 90 (42 versículos) en seis rangos narrativos y lo integré al lector offline.
- Los capítulos 83–88 están en paráfrasis por versículo; 89 y 90 son resúmenes por unidades/rangos por su extensión. Las referencias no equivalen a una traducción versicular completa.
- Añadí test para la secuencia de rangos de capítulo 90 y actualicé el informe 83–90 con los rangos 89 y 90.
- Próximo bloque: 91–95, especialmente 91/93 (orden de las semanas) y completar las paráfrasis por versículo donde aún sean resúmenes.


## Revisión documental 106–108 y arte — 20 de noviembre de 2026
- Revisé Charles 1917, fichas de manuscritos y estudios sobre el Nacimiento de Noé y la Admonición escatológica; amplié las paráfrasis 106–108 por rangos y añadí límites de evidencia.
- Corregí la referencia del capítulo 108: una reproducción basada en Charles 1912 consultada antes no lo incluía; la fuente de trabajo se cambió a la edición SPCK 1917 y la transcripción pública de Project Gutenberg #77935/Open Scroll.
- Precisé las asignaciones parciales: 4Q204 (104:13–106:2 y 106:13–107:2, según bibliografía), Greek Chester Beatty–Michigan XII (106:1–107:3) y Latin Royal Ms. 5 E XIII (106:1–18). No se leyeron fotos/aparatos críticos.
- Separé un fragmento reportado 106:19–107:1 de procedencia no arqueológica comprobada; no lo cuento como Qumrán seguro.
- Generé una ilustración original del nacimiento de Noé, la incorporé como preview SVG con PNG embebido de 160×240 y la integré en el lector Android para capítulo 106. El SVG conceptual original se conserva. No es master de impresión.
- CI previo a estos cambios: run 299 exitoso para commit efc00173564331d1bc3bcfe0822307639368698a; artifact debug APK 9,218,655 bytes. Este checkpoint no verifica los cambios de hoy; queda pendiente la nueva ejecución.
- Próximo: auditar los capítulos 1–108 y la integración de ilustraciones; cotejo crítico completo, revisión visual del lector, PDF y APK final aún pendientes.


## Verificación de compilación tras el arte de capítulo 106 — 20 de noviembre de 2026
- [x] CI run 312 para commit ebdd9e2de0f7ed723bea6f2bbdf3a2d253f0e8a3 completó correctamente: pruebas unitarias del catálogo, assembleDebug y subida del artifact.
- [x] Artifact debug APK verificado: 9,229,448 bytes; enlace de ejecución https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/44743101905; expiración 20-12-2026 13:18 UTC.
- [x] Se comprobó en el árbol GitHub: 108 archivos de capítulo consecutivos; 43 SVG de capítulo 66–108; el preview generado de capítulo 106 existe en source y app assets; MainActivity referencia el asset especial en ambas ramas de carga.
- [ ] No se probó el WebView/ilustración ni audio en dispositivo físico. Este artifact es debug/intermedio, no release final. El PDF completo y la revisión crítica 1–108 siguen pendientes.


## Integración de paráfrasis 106–108 al catálogo Android — 20 de noviembre de 2026
- [x] El catálogo offline ya no muestra una sola paráfrasis genérica para 106–108: 106 usa cuatro rangos, 107 sus tres versículos, 108 cuatro rangos.
- [x] Se incorporaron notas de testigos y límites de evidencia; 106 apunta al preview generado; 108 se rotula como admonición final Ge'ez-only según fuentes consultadas.
- [x] Añadí test de regresión para rangos y notas. CI nueva pendiente.


## Build tras integración al catálogo 106–108 — 20 de noviembre de 2026
- [x] CI run 317, commit ff195efe91850f5c3625c79805dc71b43f166e5f: tests del catálogo, assembleDebug y upload artifact, todos exitosos. APK debug 9,229,830 bytes; run https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/44743708994.
- [x] CI run 320, commit bf53c357b74a38f5a5572982706f070c36abd221 (incluye actualización documental posterior): éxito y artifact debug APK 9,229,829 bytes; run https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/44743746076; expiración 20-12-2026 13:24 UTC.
- [ ] No se probó runtime en dispositivo. Los APK son debug temporales, no release final.


## 22 de noviembre de 2026 — revisión del capítulo 92 e ilustración generada
- Revisé el texto del capítulo 92 en Charles 1917 (CCEL) y Open Scroll: la unidad tiene cinco versículos; 92:1 incluye una frase entre corchetes que Charles marca como interpolación editorial. Reescribí el borrador en cinco unidades para no ocultar esa nota ni presentar una traducción literal.
- Registré que el orden de Charles organiza XCII antes de XCI 1–10, 18–19; XCIII 1–10; XCI 12–17; y XCIV–CIV. No fijé el orden crítico como definitivo.
- La asignación fragmentaria 4Q212 a 92:1–2 está documentada en Stuckenbruck; no se inspeccionaron fotografías del fragmento.
- Generé arte específico para capítulo 92 (Enoc en sendero de sombra hacia amanecer con rollo abierto). Master 1024×1536 JPG en archivo de trabajo; preview 128×192 integrado como SVG con raster embebido, tanto en assets editoriales como en Android. El SVG conceptual anterior se conserva.
- Actualicé la selección de asset de MainActivity para cargar el preview generado al abrir/cambiar a capítulo 92. Build/CI y render en dispositivo siguen pendientes.
- Próximo: seguir con QA de capítulos 93–108 y el lector, y preparar comprobaciones de CI, PDF y APK final. No se declara terminada la edición.

## 22 de noviembre de 2026 — aclaración editorial de 1 Enoc 93
- Separé la paráfrasis de 93:1–10 (siete semanas) del poema 93:11–14 en el borrador y en el catálogo offline Android.
- Charles 1917 imprime 93:11–14 entre corchetes, pero Stuckenbruck asigna fragmentos de 4Q212 a esa unidad; por tanto, los corchetes son un juicio editorial y no prueba de interpolación tardía. Se documenta la cautela.
- La ilustración de 93 sigue siendo SVG conceptual de siete arcos/columnas; no se reemplazó con una imagen generada genérica. Build y prueba de render siguen pendientes.

## 23 de noviembre de 2026 — expansión del capítulo 94 y arte generado
- Amplié `docs/chapters/94_capitulo_94_parafrasis.md` a paráfrasis provisional por los 11 versículos, separando 94:1–5 (exhortación) de 94:6–11 (ayes). No se presenta como traducción literal.
- Revisé Charles 1917, capítulo XCIV, a través de la transcripción Project Gutenberg #77935 (Fish the Right) y Charles 1912 (Margins). La frase final de 94:5 se marca difícil; el suplemento entre corchetes de 94:7 se conserva como nota editorial y no se incorpora a la paráfrasis base.
- Consulté un extracto digital de Stuckenbruck 2007: el mapeo de 4Q212 incluye 94:1–2, no todo el capítulo; la ausencia de asignación no se trata como prueba de inexistencia. No se inspeccionaron fotos ni aparato crítico completo.
- Integré once unidades al catálogo Android offline `LaterEnocContent81_95.kt`; la fuente y el estado provisional quedan visibles.
- Generé arte específico para 94: Enoc en un cruce de caminos, senda clara versus edificio oscuro/riqueza. Reemplacé ambos SVG de capítulo 94 por un wrapper con imagen JPEG embebida 128×192; archivé el concepto vectorial anterior en `assets/illustrations/chapter_94_vector_concept.svg`. El master 1024×1536 existe en el espacio de trabajo, no en el repo; no es lámina de imprenta y debe descargarse/archivarse por separado.
- Commits: paráfrasis `5edb5ad`; catálogo `a4d0cbe`; audit `0b5e1e2`; archivo concepto `487458e`; SVG editorial `a5277aa`; SVG Android `d9256bc`.
- **CI y render:** la build posterior a estos commits todavía debe verificarse; no se probó en dispositivo. El PDF, APK release y cotejo crítico final siguen pendientes.


## 26 de noviembre de 2026 — expansión editorial del capítulo 99
- Convertí docs/chapters/99_capitulo_99_parafrasis.md de un resumen único a 16 paráfrasis originales, una por versículo según Charles 1917. El texto se rotula provisional y no se presenta como traducción literal.
- Incorporé las 16 unidades al catálogo Android offline LaterEnocContent96_108.kt y añadí una prueba de regresión para referencias, estado provisional y cautelas textuales.
- Consulté Charles 1917, cap. XCIX, y el comentario de Loren T. Stuckenbruck, 1 Enoch 91–108 (2007), pp. 357–371 y 415–416. Se documentaron: la estructura 99:1–2 / 3–5 / 6–9 / 10 / 11–16; variantes de persona en 99:1; ley/alianza eterna en 99:2 y 99:14; la ausencia de 99:11–12 en el manuscrito griego Chester Beatty–Michigan; y la tensión «medidas falsas» / «fundamento de pecado y engaño» en 99:12.
- Corregí la auditoría: la lista anterior de lagunas griegas en 99:4, 5b–6, 8–9 y 16 no se había cotejado directamente y queda marcada como pendiente; no se afirma inspección del papiro, de manuscritos Ge'ez ni del aparato completo de Bonner.
- Se generó arte específico de capítulo 99: Enoc con el rollo de testimonio, balanza falsa, ídolo, familia vulnerable y casa construida mediante trabajo ajeno. La integración SVG y el archivo raster de preview están en proceso; el concepto vectorial previo se conserva. El master de impresión no está archivado en GitHub y el preview no debe usarse como lámina final.
- La nueva prueba del catálogo quedó añadida; la compilación de CI posterior a estos cambios aún debe verificarse. No se ha probado el render en un dispositivo físico.
- Próximo capítulo en la secuencia: 100. Siguen pendientes QA de las ilustraciones, cotejo crítico 1–108, front matter y apéndices, PDF imprimible y APK release firmado.

## 29 de noviembre de 2026 — ilustración 105 y pruebas editoriales

- Se generó una lámina original específica para 1 Enoc 105: un maestro anciano entrega un rollo a tres jóvenes oyentes en un patio antiguo. La preview JPEG 128×192 está embebida en los SVG editorial y Android; el concepto vectorial anterior se conserva. El master 1024×1536 no está archivado en GitHub y no debe usarse como arte final de imprenta sin preparación y QA.
- La auditoría 66–108 registra ahora 13 previews raster generadas integradas y 30 capítulos cuyo recurso principal continúa siendo vectorial. Los 43 borradores 66–108 siguen presentes, pero son paráfrasis provisionales; no equivalen a traducción crítica ni cotejo directo del Ge'ez.
- CI Android: run 46267046998, commit `3501dfbf80c70d187a6dd6924859d384689819b0`, tests del catálogo, `assembleDebug` y upload-artifact exitosos. APK debug de 9.317.040 bytes, artifact `15312687074`. No es release firmado ni prueba física.
- PDF de prueba: run 46267046959, 231 páginas y 108 capítulos; artifact `15311723834` (362.397 bytes). Se corrigió el texto de estado del PDF: los dos apéndices preliminares sí están incluidos como borradores separados; el aparato crítico completo y la colación directa siguen pendientes. La maquetación todavía no integra las ilustraciones individuales de los capítulos.
- Intentos de generación raster para el capítulo 103 produjeron escenas genéricas ajenas al contenido y fueron descartados; el SVG capítulo-específico existente se mantiene sin reemplazo.
- Próximas tareas: archivar masters de alta resolución; revisar visualmente los 43 SVG; generar/revisar ilustraciones raster específicas donde aporten valor; integrar las láminas en el PDF; completar notas y glosario; cotejar los 108 capítulos con ediciones y testigos; prueba en dispositivo y APK release firmado.


## 1 de diciembre de 2026 — ilustración generada del capítulo 103
- Se generó una lámina original específica: trabajadores bajo yugo presentan una petición rechazada; al fondo, un banquete de una casa acomodada y un nicho con piedras memoriales y lámparas. El contenido visual corresponde al contraste de 103:3–8 y al lamento de 103:9–15.
- Preview JPEG 96×144 embebida en los SVG editorial y Android; el concepto vectorial previo se conserva. SHA-256 de preview: `92696b7b4d3eeb6c92c9899ddef789995a928508c233a76f5eb00fd969ff49a8`.
- Master JPEG 1024×1536 generado localmente, SHA-256 `4a427216d58378cd536e97d2e5b51ae9a9ff96367bafcf90bb640976d0ac6c66`; todavía no archivado en GitHub. No usar la preview como arte final de imprenta.
- Actualizados el borrador 103, la auditoría 101–105 y el inventario de imágenes. No se modificó el contenido textual ni se afirma nueva verificación filológica.
- Pendientes: CI, render en dispositivo, QA de impresión, integrar láminas en el PDF y cotejo crítico de los 108 capítulos.


## Verificación CI — 1 de diciembre de 2026

- [x] Android: run [46656733931](https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/46656733931), commit `133ef3dc3f5c811d58c1a3479dafc3610cb9947c`. Pasaron `:app:testDebugUnitTest` y `:app:assembleDebug`; ambos reportaron `BUILD SUCCESSFUL`. Artifact APK debug ID `15492705948`, 9.320.151 bytes; digest del ZIP `sha256:eb0ca89f38156ff44fe31760a46d2d67b21a6f3ed9f63adf0985eb2b1bcf5e36`. No es release firmado ni prueba en teléfono físico.
- [x] PDF de prueba: run [46656696087](https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/46656696087), commit `b626c88948edced8ae1e6a972b74058fa12f5f9a`. El script verificó 108 capítulos y 231 páginas; artifact ID `15492765721`, 362.567 bytes. Es una prueba editorial; no incluye todavía las láminas individuales de capítulo y no es el PDF imprimible final.
- [ ] Pendientes sin cambio: archivar el master de 103 en GitHub, QA de impresión, integrar ilustraciones individuales en PDF, revisar visualmente el resto de las láminas, cotejo crítico completo, prueba física y APK release firmado.


## 15 de diciembre de 2026 — revisión del capítulo 66
- Amplié el borrador 66 desde un resumen general a tres paráfrasis originales alineadas con los tres versículos de Charles 1917.
- Consulté el texto de Charles 1917 en Sacred Texts y la reproducción pública de su nota crítica: 66:1 conserva entre corchetes la adición editorial “abide and”; 66:2 presenta una lectura transmitida corrupta (“hands”) que Charles corrige a “waters”; 66:3 mantiene el cambio de marco narrativo “I went away from the presence of Enoch”.
- No resolví la identidad del hablante ni atribuí fragmentos Qumrán a estos versículos sin evidencia directa. La hipótesis de Charles de que 65–69:25 conserva material del Libro de Noé se registra como propuesta composicional, no como prueba de autoría ni de un manuscrito independiente.
- Fuente consultada: R. H. Charles, *The Book of Enoch* (1917), cap. LXVI, https://original.sacred-texts.com/bib/boe/boe069.htm; edición/transcripción pública. No se inspeccionaron fotografías Ge'ez ni manuscritos; no es cotejo filológico final.
- Se conserva el concepto de ilustración capítulo-específico `assets/illustrations/chapter_66.svg`; no se generó una nueva lámina raster en esta actualización.
- Siguiente control editorial: continuar el repaso de 67–75 y comprobar correspondencia entre borradores, assets editoriales y copias Android; la auditoría integral y el QA visual de 66–108 siguen pendientes.


## 16 de diciembre de 2026 — control editorial y sincronización de assets 70–72
- Añadí `docs/audits/control_editorial_70-72_2026-12-16.md` (commit `17ce48b956f4d89bf2274088760b7eec4d89270f`).
- Revisé los borradores 70–72 sin convertirlos en traducciones: se mantienen abiertas la ambigüedad pronominal de 70:1–2, la laguna y emendación de Charles en 71:13–16, y la condición de cosmología antigua del esquema de seis puertas de 72.
- Comparé los SVG editoriales con sus copias Android: capítulos 70, 71 y 72 tienen SHA de blob idénticos por pareja. Esto confirma igualdad de archivos en GitHub, no render visual ni prueba en dispositivo.
- No generé arte nuevo ni inspeccioné manuscritos; tampoco ejecuté build Android ni generé PDF/APK en esta revisión.
- Próximo bloque secuencial: capítulos 73–75; luego QA de las 43 ilustraciones 66–108, sincronización con el catálogo offline, cotejo crítico y pruebas de publicación.


## 17 de diciembre de 2026 — control documental de capítulos 73–75
- Creé `docs/audits/control_editorial_73-75_2026-12-17.md` con una revisión focal de los borradores existentes y fuentes académicas consultadas.
- Precisée la cautela textual: 4Q208 conserva material del calendario sincronístico; las relaciones con 1 Enoc 73:4–8 y 74:3–9 son descritas en la bibliografía como comparación, resumen o relación propuesta, no como identidad textual directa demostrada.
- Añadí el estudio de Olivier Dardare (2025) sobre 1 Enoc 74 y 4Q209 7 como hipótesis académica reciente que requiere evaluación completa, no como reconstrucción adoptada.
- Se mantienen los capítulos 73–75 como paráfrasis provisionales. No se inspeccionaron fotografías de manuscritos ni el aparato crítico completo; no se declara cotejo filológico final.
- No se generaron ilustraciones nuevas ni se ejecutaron compilaciones Android o PDF en este cambio.
- Próxima tarea: revisar 73–75 frente a edición crítica y Ge'ez; continuar luego con el siguiente bloque editorial incompleto y QA real de assets 66–108.


## 18 de diciembre de 2026 — precisión léxica del capítulo 67
- Amplié las notas del borrador 67 para separar diferencias entre traducciones inglesas y variantes de manuscrito todavía no demostradas.
- Dejé neutrales tres zonas: el objeto de madera de 67:2 (Charles “wooden (building)” frente a la formulación de Laurence sobre árboles), la identificación de metales en 67:4–5 (Charles “soft metal/tin” frente a versiones que explicitan zinc) y el vocabulario cuerpo/espíritu de 67:8–13 (“lust/revelry” y “death/lust” según la traducción).
- Fuentes comparadas en esta revisión: transcripción de Charles 1917 y traducción de Laurence 1883 con versificación comparada; también se consultó una reproducción con notas que registra alternativas de traducción. No se inspeccionó Ge'ez, manuscritos ni el aparato crítico de Knibb; no es cotejo filológico final.
- No se alteró la paráfrasis narrativa ni se generó arte nuevo. El SVG capítulo-específico 67 permanece como concepto vectorial, no como master raster de imprenta.
- Siguiente tarea: aplicar el mismo control a 68–69 y luego verificar correspondencia de contenido y recursos 66–108 en el lector Android.


## 19 de diciembre de 2026 — control de fuentes 68–69
- Consulté las transcripciones de Charles 1917 para 1 Enoc 68 y 69 en Quodlibet Canon; la página identifica la base como Project Gutenberg eBook 77935, cotejado por su proveedor con escaneos de Internet Archive, y publica la clave de corchetes/restauraciones.
- Ajusté `docs/chapters/69_capitulo_69_parafrasis.md`: ahora queda explícito que Charles marca entre corchetes el bloque completo 69:2–3, tanto la lista de veintiún nombres como la mención de rangos jerárquicos. No se presenta como lectura Ge'ez indiscutida.
- Creé `docs/audits/control_editorial_68-69_2026-12-19.md` con notas por capítulo, alcance de las fuentes y límites de la comprobación.
- Comprobé en GitHub que los SVG 68 y 69 son idénticos entre `assets/illustrations/` y `app/src/main/assets/illustrations/` (SHA de blob coincidentes en cada pareja). Esto no es QA de render ni de impresión.
- Consulté la ficha académica de Dimant sobre la ausencia de las Parábolas en los fragmentos de Qumrán y el resumen de VanderKam; no se leyó el aparato crítico completo ni se cotejaron manuscritos Ge'ez.
- No se generaron nuevas ilustraciones raster, PDF ni APK; no se ejecutó una build en este avance. Los capítulos 68–69 siguen siendo paráfrasis provisionales.
- Próximo paso: avanzar secuencialmente con 73–75 y realizar después el QA visual y de integración 66–108.

## 20 de diciembre de 2026 — nota de consistencia numérica en capítulo 72
- Añadí a `docs/chapters/72_capitulo_72_parafrasis.md` una nota sobre la discordancia interna de Charles 1917 en 72:10: “by a ninth part” aparece junto a las cifras explícitas de diez partes para el día y ocho para la noche, cuya diferencia es de dos partes.
- La paráfrasis conserva 10/8 y ahora deja visible la anomalía; no la corrige en silencio ni la presenta como variante manuscrita Ge'ez.
- Cotejé la transcripción de Charles en CCEL y BibleLectio para el pasaje 72:8–14. No se consultó Ge'ez ni aparato crítico, por lo que el origen de la discordancia queda abierto.
- No se generó ilustración ni se ejecutó build Android/PDF. Próxima tarea: continuar QA de los capítulos 73–75 y el control integral de recursos 66–108.


## 21 de diciembre de 2026 — precisión textual y aritmética de capítulos 73–75
- Actualicé `docs/chapters/74_capitulo_74_parafrasis.md`: se explicita la tensión entre los 30 días atribuidos al excedente solar/lunar en 74:10–11 y los 50 días de retraso en cinco años de 74:14. No se armoniza ni se atribuye automáticamente a variante Ge'ez.
- Comprobé las sumas explícitas de 74:13–16: series solares 1.092/1.820/2.912 y lunares 1.062/1.770/2.832; la diferencia de ocho años es 80 días. Charlesworth registra variantes A/B/C (A: 30; B/C: 50 en el punto señalado), corrupción en B/C en 74:14–15 y propone que 74:10–16 podría ser una inserción fragmentaria posterior. Se conserva como juicio editorial secundario, no como certeza.
- Fuentes consultadas: Charles 1917; notas de Charlesworth, *OTP* vol. 1; Duke y Goff 2014 para contexto de 4Q208–4Q209. No se inspeccionaron manuscritos ni aparato completo; los capítulos siguen provisionales.
- Creé `docs/audits/control_editorial_73-75_2026-12-21.md`, que registra límites de evidencia para 73 (fracciones/relación con fragmentos), 74 (variantes y cálculo) y 75 (cuatro días/cláusula entre corchetes).
- No se generaron ilustraciones nuevas ni se ejecutaron builds, render PDF o pruebas en dispositivo. Los conceptos SVG 73–75 aún requieren QA visual y verificación de integración.
- Próximo paso: continuar con el bloque 76–82 y ejecutar inventario de borradores/assets editoriales y Android; cotejo crítico, PDF final y APK release siguen pendientes.

## 22 de diciembre de 2026 — precisión textual del capítulo 76
- Volví a consultar la transcripción de R. H. Charles (1917), cap. LXXVI, §§1–14, en Wikisource. Añadí al borrador 76 una nota que distingue la explicación direccional de 76:2 (este/“face”, sur/“right”, norte/“left”) de la secuencia dañada de 76:3, donde Charles imprime el signo † y una aclaración entre corchetes. También quedó explícito que “[four]” en 76:12 es inserción editorial de la traducción.
- No se regularizó el orden de las puertas ni se presentó la anomalía como variante Ge'ez demostrada. Se consultó la transcripción pública; no se inspeccionaron manuscritos ni aparato crítico completo.
- Fuente: R. H. Charles, *The Book of Enoch* (1917), cap. LXXVI, https://en.wikisource.org/wiki/The_Book_of_Enoch_(Charles)/Chapter_76 (consulta 22-12-2026).
- Commit del borrador: a5d185f1f64d4ef852034c8eaac6c1886f5a4290.
- Próximo paso secuencial: continuar control textual de 77–82 y luego auditar los 43 recursos gráficos 66–108 en ambas ubicaciones. No se generó arte nuevo ni se ejecutaron build Android/PDF en esta actualización.

## 22 de diciembre de 2026 — precisión textual del capítulo 77
- Consulté la transcripción de Charles 1917, cap. LXXVII, §§1–8, en Wikisource. Añadí al borrador 77 una nota que identifica con precisión las marcas editoriales: †west† en 77:5, la restauración entre signos angulares “two of them to” en 77:7 y la alternativa entre corchetes “and some say: into the desert”.
- La paráfrasis no presenta esas intervenciones como variantes manuscritas verificadas ni traduce los mares antiguos a fronteras modernas. No se inspeccionaron manuscritos ni aparato crítico completo.
- Fuente: R. H. Charles, *The Book of Enoch* (1917), cap. LXXVII, https://en.wikisource.org/wiki/The_Book_of_Enoch_(Charles)/Chapter_77 (consulta 22-12-2026).
- Commit del borrador: 712bda6f80c3a5f4a8f3d558332277732c073c4e.
- Próximo paso: continuar con 78–82 y luego comprobar visualmente los assets específicos de cada capítulo y su copia Android. No se generó arte nuevo ni se ejecutaron build Android/PDF en esta actualización.


## 23 de diciembre de 2026 — capítulo 80: control de fuentes y arte específico
- Reabrí el borrador 80 y la auditoría 76–82. El borrador separa los suplementos de Charles en 80:5 y 80:7; amplié la nota de fuente con una segunda transcripción pública consultada (Open Scroll). Las diferencias de segmentación digital deben resolverse contra una edición impresa, no armonizarse automáticamente.
- Añadí una descripción iconográfica explícita vinculada a 80:1–8: Uriel, luminares fuera de sus trayectorias y cosechas demoradas. Es una composición simbólica, no reconstrucción histórica ni predicción astronómica.
- Se generó una ilustración original para el capítulo 80 en 1024×1536 PNG y una reducción de lectura de 256×384. **No se transfirió el binario al repositorio GitHub en esta ejecución**; por ello no se considera asset versionado ni integrado. El SVG conceptual previo sigue siendo el asset del repo.
- Commit del borrador 80: bdd0031805448a126d6fd66315172b60abb29cd1.
- Fuentes consultadas: Charles 1917, https://en.wikisource.org/wiki/The_Book_of_Enoch_(Charles)/Chapter_80 y Open Scroll, https://openscrollproject.org/app/ancient/1EN-80. No se inspeccionaron manuscritos Ge'ez/arameos ni aparato crítico completo.
- Se consultó el estado CI del HEAD anterior 4d1e7ea4bd69bc0f3b4399273bebf9a235677fec: no devolvió estados/checks. No se comprobó una ejecución CI del commit nuevo.
- Próxima tarea: continuar control textual secuencial 81–82, archivar masters raster en GitHub, auditar assets 66–108 y comprobar integración/compilación Android.


## 24 de diciembre de 2026 — control editorial de capítulos 80–81
- Reabrí y amplié la paráfrasis provisional del capítulo 80 con la lectura de estructura literaria propuesta por James C. VanderKam: 80 tiene función escatológica inusual dentro del Libro de los Luminares; 81:1–82:3 sirve de marco narrativo de transmisión y 82:4–20 vuelve a la astronomía. Se registra como interpretación, no como certeza redaccional.
- Actualicé el capítulo 81:5 para distinguir la cifra “seven” en Charles 1917 de “three” en la edición impresa de la Iglesia Ortodoxa Etíope descrita por The Scriptorium/Beta maṣāḥǝft. La paráfrasis conserva “los seres celestiales” y no adjudica ninguna cifra a un manuscrito no inspeccionado.
- Añadí un addendum 80–81 a docs/auditoria_76-82_fuentes.md con las fuentes y los límites del cotejo. Se consultaron la vista previa de VanderKam, el resumen de Nickelsburg–VanderKam, The Scriptorium y la guía bibliográfica de Baynes.
- Fuentes web consultadas el 24-12-2026: VanderKam, https://brill.com/previewpdf/book/edcoll/9789047410287/BP000020.xml; Nickelsburg–VanderKam, https://www.jstor.org/stable/j.ctvb9363g.29; The Scriptorium, https://threemagipress.com/third-lamp/education/geez; Baynes, https://intertextual.bible/guide/tablet-of-destinies-to-book-of-life.
- No se cotejaron directamente manuscritos ni aparatos críticos completos. La ilustración raster original del capítulo 80 (1024×1536) se generó, pero no se logró transferir al repositorio; no se considera archivada, versionada ni integrada. El SVG existente sigue siendo el asset conocido.
- No se ejecutaron compilaciones Android, pruebas en dispositivo ni exportación PDF en esta actualización.
- Siguiente tarea: continuar el control textual del capítulo 82 y luego inventariar/validar assets 66–108 en el directorio editorial y en Android. El borrador sigue siendo provisional; quedan pendientes arte raster archivado, integración offline, PDF y APK verificables.


## 24 de diciembre de 2026 — corrección de numeración y jerarquía en capítulo 82
- Al cotejar la transcripción de Charles 1917, cap. LXXXII, detecté un error en el borrador: el contenido de 82:12 había sido desplazado a 82:13 y se había afirmado erróneamente que el capítulo saltaba de 82:13 a 82:15.
- Corregí la secuencia: 82:11 jerarquía general; 82:12 jefes de millares intercalados; 82:13 cuatro dirigentes estacionales; 82:14 sus dirigentes/subordinados y una cláusula jerárquica de sintaxis incierta; 82:15 comienza la descripción del primer período estacional. Se dejó constancia de que no se afirma laguna de 82:14 en Charles.
- También se añadió cautela a 82:15: Charles marca como corrupta/incierta la forma “Tam’âinî” y la expresión “sun”; no se propuso una reconstrucción.
- Fuente consultada directamente el 24-12-2026: Charles 1917, https://en.wikisource.org/wiki/The_Book_of_Enoch_(Charles)/Chapter_82. No se cotejó el manuscrito Ge'ez ni el aparato crítico completo.
- Commits: capítulo 82 `880e412630f0d943bf61968cb59b5daa85c6077e`; auditoría 76–82 `707e0d88abc9ccd3e1f4d1d761865e9e026f3bf2`.
- No se generó una ilustración nueva para 82 ni se ejecutó PDF o APK en esta actualización.


## 24 de diciembre de 2026 — inventario técnico de ilustraciones 66–108
- Inspeccioné el árbol Git recursivo de main y comparé SHA por pares: 43/43 SVG base existen en assets/illustrations y 43/43 en app/src/main/assets/illustrations; los 43 pares tienen SHA idéntico y los 43 archivos base poseen hashes distintos.
- Creé docs/audits/inventario_ilustraciones_66-108_2026-12-24.md y actualicé assets/illustrations/README.md con el resultado. La sincronización binaria no demuestra por sí sola que cada imagen sea iconográficamente adecuada; falta renderizado y QA visual de las 43 escenas.
- El raster generado para capítulo 80 (1024×1536) sigue fuera de GitHub; no se declara archivado ni integrado. El SVG existente permanece como recurso offline conocido.
- Commits de este inventario: auditoría `6ef79dd8d2d003ff56b3058712cfcc34a6bddf4f`; README `da2293e43ffb3d4db8b23d56689e14d68520578a`.
- La ejecución Android Build del commit de registro previo `fb13a6db691d56fdc0913ec73a0899a8649560d7` quedó en cola al consultar Actions; no se dispone aún de resultado de compilación. Tampoco se generó ni verificó PDF/APK en esta ejecución.
- Próxima tarea: QA visual por grupos de capítulos, empezando 66–75, y comprobación del selector de assets en el lector; mantener pendientes la integración de masters raster, PDF de imprenta y APK release verificado.


## 25 de diciembre de 2026 — revisión literaria focalizada de capítulos 83–84
- Reabrí los borradores 83 y 84 y el informe 83–90. Añadí a 83 la distinción entre el sueño de colapso cósmico (83:3–5) y la interpretación de Mahalalel (83:6–9), así como el marco retrospectivo anterior al matrimonio de Enoc.
- Añadí a 84 la función de la oración como súplica por un remanente y la observación de Nickelsburg sobre una posible relación literaria con 1 Enoc 9. Se marcó expresamente como propuesta interpretativa, no variante textual.
- La consulta académica sobre 83–84 describe la primera visión como visión del diluvio y señala que no está preservada en las versiones arameas de Qumrán conocidas en ese estudio. No se extrapoló esa observación a manuscritos no examinados.
- Fuentes consultadas: Nickelsburg, *1 Enoch 1* (registro JSTOR, sección 83–84); Andrew B. Perrin, “Dream Visions (1 Enoch 83–84)” (2019); resumen académico del Libro de los Sueños; R. H. Charles 1917, capítulos 83–84. Se consultaron resúmenes/transcripciones, no libros completos, fotografías ni aparatos críticos completos.
- Commits: capítulo 83 `e048b18b6b1599c6dc0a70608560f28c4b8c292c`; capítulo 84 `badb008efd9b823d3770efb3e8af35c3c5e65716`; informe 83–90 pendiente de confirmación en este registro.
- Próxima tarea secuencial: control focalizado de 85–86 y correspondencia iconográfica de sus ilustraciones; luego QA visual de assets y verificación de CI. No se generó PDF ni APK release en esta actualización.


## 26 de diciembre de 2026 — control textual focalizado de capítulos 85–86
- Reabrí las paráfrasis 85 y 86, y la auditoría 83–90. Añadí al capítulo 85 la dificultad de 85:4: la nota de *Selections from 1 Enoch* (St Mary's University, p. 119) considera extraño el orden de los verbos “hirió/embistió” y “persiguió” y ofrece posibilidades editoriales sin resolverlas. El borrador conserva la lectura superficial de Charles con advertencia explícita.
- Añadí al capítulo 86 las cautelas de 86:1–3: diferencia de formulación aramea/etiópica en 86:1, apoyo desigual de una lectura verbal en 86:2 y traducción incierta de 86:3 según las notas de la selección académica consultada.
- Consulté la ficha metodológica de Theosis Library para 83–90: alinea Dillmann 1851, Charles 1917 y fotografías del códice Rylands Ethiopic MS 23; advierte que el texto Ge'ez digital no es transcripción diplomática del códice. No inspeccioné directamente las imágenes de 85–86 ni las fotografías de Qumrán.
- Actualicé `docs/auditoria_83-90_fuentes.md` para registrar esas variantes y límites de evidencia. Las paráfrasis siguen siendo provisionales; no se afirma cotejo directo ni verificación filológica propia.
- Fuentes consultadas el 26-12-2026: *Selections from 1 Enoch*, St Mary's University, pp. 119–121 (https://palimpsest.stmarytx.edu/thanneken/forbiddenbooks/1Enoch-Selections.pdf); Theosis Library, “1 Enoch 83–90: The Book of Dream Visions (Ethiopic)” (https://theosislibrary.com/library/verified-enoch-ethiopic-dream-visions); Charles 1917, capítulos 85–86 (https://openscrollproject.org/app/ancient/1EN-85 y https://fishtheright.com/writings/enoch/86/).
- Commits: capítulo 85 `fb7043e7d2efa6c15f05293a79d30994e00ebb87`; capítulo 86 `aab13312a0ee20382aac8dd37252fea18ecd9cc2`; auditoría 83–90 `1207d260477e5103fe0bf151cbf254a99b3be716`.
- Próximo foco: revisión textual y de estructura de 87–88; luego QA de los resúmenes extensos 89–90 y correspondencia real entre ilustraciones por capítulo y contenido. No se generó PDF ni APK release en esta actualización.


## 26 de diciembre de 2026 — control textual focalizado de capítulos 87–88
- Amplié las notas de 87:1–4: se conserva la descripción de los seres como figuras «con apariencia de hombres blancos», la secuencia de cuatro más tres y el hecho de que los tres últimos elevan a Enoc. No se añaden nombres ni identidades angelológicas no expresadas en el pasaje.
- Amplié las notas de 88:1–3: confinamiento de la primera estrella, entrega de la espada a los híbridos y encadenamiento de las estrellas restantes. La asignación de 4Q206 frg. 4 col. I a parte de 88:3 sigue identificada como información secundaria no cotejada contra la edición ni la fotografía del fragmento.
- Actualicé `docs/auditoria_83-90_fuentes.md` para registrar los controles de 87–88 y sus límites.
- Fuente consultada el 26-12-2026: *Selections from 1 Enoch*, St Mary's University, “1 Enoch 86:5—88:3”, pp. 120–121: https://palimpsest.stmarytx.edu/thanneken/forbiddenbooks/1Enoch-Selections.pdf; Dugan (2023), resumen del capítulo 3 sobre 4Q204–207: https://doi.org/10.3366/edinburgh/9781399508650.003.0004.
- Commits: capítulo 87 `a943546e1bd94a43db11331da8d74933cb8c89c1`; capítulo 88 `19b086bad12cbc0239eeef29d1b3c3b52cf0cd9a`; auditoría 83–90 `00013fa4d24e2138505e503a2832ef4755810bb8`.
- Próximo foco: comprobar la cobertura narrativa y la documentación de los resúmenes 89–90, y continuar QA de las ilustraciones específicas. No se generó PDF ni APK release en esta actualización.


## 27 de diciembre de 2026 — precisión textual de 90:1
- Añadí al borrador 90 una nota sobre la cifra de pastores: Selections from 1 Enoch imprime «treinta y cinco» en 90:1 y registra «treinta y siete» como lectura del testigo base; la nota remite a Tiller. Charles también imprime «treinta y cinco» en 89:1 con la variante «treinta y siete».
- La paráfrasis no usa esta cifra como cronología firme. Se consultaron la transcripción y las notas de St Mary's University y la transcripción pública de Charles; no se inspeccionaron manuscritos ni se leyó íntegramente el comentario de Tiller.
- Fuente: https://palimpsest.stmarytx.edu/thanneken/forbiddenbooks/1Enoch-Selections.pdf (secciones 89:1 y 90:1); https://en.wikisource.org/wiki/The_Book_of_Enoch_(Charles)/Chapter_90.
- CI: el último build consultado para el commit previo 217d931cce18e18bdc473dac2341930aca5ae937 terminó correctamente (run 728, Android build). El nuevo commit editorial requiere su propia ejecución; no se presume su resultado.
- Próxima prioridad: revisión crítica de 91–95 y auditoría de los recursos visuales; los 108 borradores existen, pero su existencia no equivale a una edición crítica final. PDF imprimible, masters gráficos, integración completa y APK de publicación siguen pendientes de verificación.


## 28 de diciembre de 2026 — auditoría focalizada de capítulos 91–97
- Releí los borradores 91–97 desde la rama `main` y preparé `docs/audits/auditoria_91-97_2026-12-28.md`.
- El control registra por separado: la reordenación de 91:11–17 respecto de la exhortación; la frase suplementaria entre corchetes de 92:1; el poema 93:11–14 marcado editorialmente por Charles sin inferir que sea interpolación demostrada; la cobertura fragmentaria de 4Q212 en 94:1–2; el estado dañado de 95:2; el suplemento editorial de 96:2; y el inicio fragmentario del papyrus griego Chester Beatty–Michigan XII en medio de 97:6, junto con dificultades de 97:9d–e y 97:10.
- Fuentes públicas consultadas en esta ejecución: Charles 1917, capítulo 92 (Open Scroll Project); extracto de OTP alojado por Hebrew University; *The Epistle of Enoch*, selección de St Mary's University; transcripción pública de Charles 94–97; ficha bibliográfica/índice de Stuckenbruck, *1 Enoch 91–108*. Los enlaces y el alcance de consulta constan en el informe.
- Límite explícito: no se inspeccionaron fotografías de manuscritos ni aparatos críticos completos; esta auditoría no certifica colación filológica ni convierte las paráfrasis en traducciones exactas.
- Commit del informe: a6031403441dd945980ce256ba789b2bbbabfad9.
- Próxima tarea: continuar el control textual 98–100; luego QA visual individual de los assets 91–108 y comprobar qué masters de alta resolución existen realmente. PDF final, integración completa del arte y APK release firmado/verificado siguen pendientes.


## 29 de diciembre de 2026 — auditoría focalizada de capítulos 98–100
- Releí los borradores 98–100 y creé `docs/audits/auditoria_98-100_2026-12-29.md`.
- En 98 registré las diferencias Ge'ez/griego de 98:1–3 y las lagunas griegas de 98:3b–4a y 98:11b–12a, además de la omisión de 98:15, según el resumen textual de Stuckenbruck. Se mantiene la cautela sobre la frase difícil de 98:4–5.
- En 99 reforcé la advertencia de que la cobertura del Chester Beatty–Michigan XII es fragmentaria y que «ley»/«alianza» y «medida»/«fundamento» no deben armonizarse ni atribuirse a testigos sin aparato específico.
- En 100 documenté que el rango general 97:6–104:13 no significa conservación continua: Stuckenbruck registra pérdidas importantes en 100:1 y 100:10, y omisiones de 100:11 y 100:13. El borrador debe entenderse como dependiente principalmente del texto etiópico en esos lugares.
- Fuentes consultadas el 29-12-2026: Online Critical Pseudepigrapha (ficha de 1 Enoch y condiciones de reutilización); Nickelsburg, *1 Enoch 1* (ficha y sección de manuscritos); introducción de Nickelsburg/VanderKam; vista previa de Stuckenbruck, *1 Enoch 91–108*; Charles 1917, capítulos 98–100. Se registraron enlaces y límites de consulta en la auditoría.
- Límite explícito: no se inspeccionaron fotografías de manuscritos ni aparatos críticos completos; no se copiaron traducciones modernas ni reconstrucciones protegidas. Los tres capítulos siguen siendo paráfrasis provisionales.
- Commit de la auditoría: `f69d6ad8bd75ade2a62d2f3dd3141de19376717a`.
- Próximo foco: control de 101–108, luego QA visual individual de las ilustraciones 66–108. Los 108 borradores existen según el registro previo, pero falta la auditoría integral de consistencia y cobertura. PDF de imprenta, integración completa de masters, pruebas en dispositivo y APK release verificado siguen pendientes.


## 29 de diciembre de 2026 — QA estructural de ilustraciones 66–70
- Inspeccioné los SVG editoriales y los borradores 66–70, y comparé cada asset con su equivalente en `app/src/main/assets/illustrations/`.
- Los cinco SVG tienen lienzo vertical 512×720, marco y paleta sepia/pergamino; sus etiquetas accesibles y motivos son distintos por capítulo. Los SHA de Git coinciden entre el directorio editorial y Android para 66, 67, 68, 69 y 70.
- Correspondencia semántica preliminar: 66 aguas bajo custodia; 67 Noé y valle de fuego; 68 Miguel/Rafael ante el juicio; 69 juramento cósmico; 70 elevación de Enoc. Para 68 queda una diferencia de alcance: el borrador también incluye la entrega del libro a Noé, mientras que el motivo principal visible en el SVG representa el diálogo sobre el juicio.
- El informe `docs/audits/qa_ilustraciones_66-70_2026-12-29.md` aclara que fue inspección de código/etiquetas y comparación de blobs, no renderizado visual ni prueba en dispositivo. No se certifica calidad de imprenta.
- Commits de esta ejecución: auditoría textual 98–100 `f69d6ad8bd75ade2a62d2f3dd3141de19376717a`; QA gráfico 66–70 `74f5e7d208ce00396814c015372d5142aae6cd02`.
- El workflow de GitHub consultado para el commit del registro no devolvió ejecuciones asociadas en el evento push; no se afirma que CI haya corrido ni que compile.
- Próxima tarea: continuar QA estructural/semántico con ilustraciones 71–75, luego renderizar el grupo 66–75 y revisar el selector/runtime Android. PDF, masters de imprenta y APK release siguen pendientes.


## 30 de diciembre de 2026 — auditoría focalizada de capítulos 101–108
- Releí los borradores 101–108 y creé `docs/audits/auditoria_101-108_2026-12-30.md`.
- El control registra el alcance no continuo del papiro griego Chester Beatty–Michigan XII en 97:6–104:13; la cautela de no armonizar las formas etiópica y griega en 102; el cambio de voz y las marcas editoriales de 103; la asignación fragmentaria de 4Q204 a 104:13–105:2; las diferencias de división editorial en 105; el orden impreso de Charles en 106 (106:17 aparece después de 106:14); el carácter fragmentario de los testimonios de 106–107; y la condición separada de 108 como admonición escatológica transmitida en la tradición Ge'ez según el mapa consultado.
- Fuentes consultadas el 30-12-2026: Charles/Oesterley 1917, Project Gutenberg eBook 77935; vista previa de Stuckenbruck, *1 Enoch 91–108*; Online Critical Pseudepigrapha; CJHNTdigital; y una tesis académica de Edinburgh Research Archive sobre 108. Enlaces, alcance y derechos se detallan en la auditoría.
- Límite explícito: no se inspeccionaron fotografías de manuscritos ni aparatos críticos completos. No se afirma colación diplomática ni verificación filológica definitiva; los capítulos siguen siendo paráfrasis provisionales.
- Commit de auditoría: `cf84b0a819d04e29329296626763225ce88cb14e`.
- El último workflow push consultado, para el commit previo `88a00149a25406377ea83ceab27e07be6c7fa5dc`, terminó con éxito (Android build, run 736). Esto no acredita la compilación del nuevo commit de auditoría.
- Próxima prioridad: auditoría transversal de capítulos 66–108; luego QA renderizado 71–75 y comprobación de masters raster. PDF final, integración completa y APK release firmado/verificado siguen pendientes.


## 31 de diciembre de 2026 — matriz de testigos 91–108 y ajustes de estructura
- Consulté la vista previa de la introducción de Loren T. Stuckenbruck, *1 Enoch 91–108* (De Gruyter, 2007), y el extracto editorial de Gurtner (2022).
- Creé `docs/audits/matriz_testigos_91-108_2026-12-31.md` con el orden analítico de las cinco unidades y los rangos fragmentarios de 4Q212, 4Q204, Chester Beatty–Michigan, Antinoë y Royal Ms. 5 E XIII.
- Añadí al capítulo 91 una distinción visible entre Exhortación (91:1–10, 18–19) y Apocalipsis de las Semanas (91:11–17), sin imponer una reordenación del texto.
- Añadí al capítulo 108 una tabla de testigos y una formulación cautelosa: en el mapa bibliográfico consultado no se asigna testimonio paralelo arameo, griego, copto o latino a 108:1–15; ello no prueba que nunca haya existido otra versión.
- Fuentes consultadas: Stuckenbruck (2007), vista previa de introducción; De Gruyter (ficha editorial); Gurtner (2022), extracto editorial. No se inspeccionaron fotos de manuscritos ni se leyó el comentario completo.
- Pendiente: QA de las ilustraciones 71–75, revisión transversal 66–108, verificación integral de los capítulos 1–65, masters gráficos, preliminares/apéndices, integración final offline, PDF de imprenta y APK release verificados.


## 1 de enero de 2027 — QA estructural/semántico de ilustraciones 71–75
- Inspeccioné los borradores 71–75 y los SVG editoriales/Android. Los cinco tienen lienzo 512×720, etiquetas accesibles distintas y motivos específicos: palacio celestial (71), seis puertas solares (72), fases lunares (73), rueda de ciclos lunares (74) y cuatro estrellas/días especiales (75).
- Comparé los SHA de los cinco SVG editoriales con sus equivalentes Android: todos coinciden exactamente. Conteo estructural simple de elementos vectoriales: 44, 39, 42, 49 y 36, respectivamente. Esto no equivale a inspección de píxeles ni a prueba de renderizado.
- Registré cautelas para que las imágenes no conviertan las reconstrucciones de Charles de 71:13–16 ni las cuentas difíciles de 73–75 en afirmaciones textuales seguras. En 75, las cuatro estrellas se describen como símbolo compositivo, no como identificación explícita de cuatro ángeles.
- Creé `docs/audits/qa_ilustraciones_71-75_2027-01-01.md`. No se ejecutó un renderizador SVG ni se probaron estos recursos en dispositivo; no se aprueba calidad de imprenta.
- Fuente académica consultada en esta ejecución: vista previa de la introducción de Stuckenbruck, *1 Enoch 91–108* (2007), útil para el bloque 91–108, y bibliografía de Drawnel (2018) sobre los manuscritos astronómicos 4Q208–4Q211. No se extrapolaron esos testigos a capítulos no cubiertos.
- Commit QA: `6498d9d3a5379fda4a2bdee7132311e2534492ce`.
- Próxima tarea: renderizar y revisar visualmente el grupo 66–75; corregir cualquier recorte/contraste observado, después continuar 76–80. En paralelo, mantener prioridad en la revisión integral de borradores 66–108 y la integración Android. PDF de imprenta y APK release siguen pendientes de generación y verificación.


## 2 de enero de 2027 — control de fuentes y corrección de secuencia 82:11–20
- Reabrí los borradores 76–82 y la auditoría documental. Confirmé que el borrador 82 ya conserva la secuencia 82:11–20 de la transcripción Charles 1917, incluida 82:14; la afirmación anterior en la auditoría que describía un salto 13→15 quedó explícitamente reemplazada por una nota correctiva.
- Añadí un addendum a `docs/auditoria_76-82_fuentes.md` con límites de reutilización de Online Critical Pseudepigrapha: sus transcripciones griegas/latinas y sus reconstrucciones arameas no comparten automáticamente el mismo permiso; no reutilizar reconstrucciones entre corchetes sin permiso.
- Registré la advertencia metodológica de McCarron (publicación en línea 19-03-2024, CC BY 4.0) sobre reconstrucciones retrospectivas de fragmentos arameos a partir de versiones posteriores. Su estudio trata 4QEnᵃ y 1:1–9; se cita como cautela metodológica, no como evidencia directa para 76–82.
- Registré que CJHNTdigital todavía describe la nueva edición Erho–Stuckenbruck como “in preparation” con expectativa 2027; no se la cita como edición ya publicada.
- No se inspeccionaron facsímiles de Qumrán ni manuscritos Ge'ez. Los capítulos 76–82 siguen siendo paráfrasis provisionales y no traducciones críticas.
- **Siguiente foco:** QA visual real de los assets de 76–80 (el informe previo 71–75 no sustituye esa revisión); después continuar 81–85 y verificar en Android. Los SVG y previews existentes no se presentan como masters de imprenta.
