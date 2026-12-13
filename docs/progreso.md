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


## 1 de diciembre de 2026 — ilustración generada del capítulo 103- Se generó una lámina original específica: trabajadores bajo yugo presentan una petición rechazada; al fondo, un banquete de una casa acomodada y un nicho con piedras memoriales y lámparas. El contenido visual corresponde al contraste de 103:3–8 y al lamento de 103:9–15.
- Preview JPEG 96×144 embebida en los SVG editorial y Android; el concepto vectorial previo se conserva. SHA-256 de preview: `92696b7b4d3eeb6c92c9899ddef789995a928508c233a76f5eb00fd969ff49a8`.
- Master JPEG 1024×1536 generado localmente, SHA-256 `4a427216d58378cd536e97d2e5b51ae9a9ff96367bafcf90bb640976d0ac6c66`; todavía no archivado en GitHub. No usar la preview como arte final de imprenta.
- Actualizados el borrador 103, la auditoría 101–105 y el inventario de imágenes. No se modificó el contenido textual ni se afirma nueva verificación filológica.
- Pendientes: CI, render en dispositivo, QA de impresión, integrar láminas en el PDF y cotejo crítico de los 108 capítulos.


## Verificación CI — 1 de diciembre de 2026

- [x] Android: run [46656733931](https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/46656733931), commit `133ef3dc3f5c811d58c1a3479dafc3610cb9947c`. Pasaron `:app:testDebugUnitTest` y `:app:assembleDebug`; ambos reportaron `BUILD SUCCESSFUL`. Artifact APK debug ID `15492705948`, 9.320.151 bytes; digest del ZIP `sha256:eb0ca89f38156ff44fe31760a46d2d67b21a6f3ed9f63adf0985eb2b1bcf5e36`. No es release firmado ni prueba en teléfono físico.
- [x] PDF de prueba: run [46656696087](https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/46656696087), commit `b626c88948edced8ae1e6a972b74058fa12f5f9a`. El script verificó 108 capítulos y 231 páginas; artifact ID `15492765721`, 362.567 bytes. Es una prueba editorial; no incluye todavía las láminas individuales de capítulo y no es el PDF imprimible final.
- [ ] Pendientes sin cambio: archivar el master de 103 en GitHub, QA de impresión, integrar ilustraciones individuales en PDF, revisar visualmente el resto de las láminas, cotejo crítico completo, prueba física y APK release firmado.


## 1 de diciembre de 2026 — lector inmersivo y lanzador con icono de libro
- Se incorporó una experiencia de lectura alternativa en `BookExperience.kt`: portada independiente, botón Abrir, página individual a pantalla completa dentro del área útil del teléfono, texto serif sepia sobre pergamino y navegación por gesto horizontal y controles discretos de página. El lector toma el contenido offline del catálogo de capítulos y conserva el último capítulo.
- Se sustituyó la entrada de la actividad principal para abrir la nueva experiencia, sin encabezado permanente de aplicación encima de la página. El objetivo de interacción es pasar la hoja con el dedo y usar los controles laterales como alternativa.
- Se agregó un icono vectorial de libro abierto con fondo cuero y páginas pergamino, y se declaró en el Manifest como icono launcher y round icon. El nombre visible de la app queda como “Libro de Enoc”.
- Cambios realizados en rama `feature/immersive-book-reader`; requieren revisión de CI. No se afirma aún que compile, que la animación física de doblado esté terminada (el gesto cambia página, la simulación de curvatura aún es básica), ni que el icono se haya comprobado en un dispositivo. Tampoco se ha probado el lector en pantalla pequeña.
- Próximo: compilar y corregir errores, mejorar la transición para que el pliegue sea visible y ocupe toda la carilla, completar portada/prólogo real y QA en Android; después integrar en main si pasa las pruebas.


## 2 de diciembre de 2026 — revisión estructural, lámina 101 y lector
- Se revalidó la secuencia editorial: los 43 borradores de los capítulos 66–108 existen en archivos numerados consecutivos; los 43 contienen marcas de provisionalidad, fuentes y una referencia de ilustración. Se verificaron además 43 SVG editoriales y 43 copias offline Android. Es una comprobación de integridad estructural, no una colación crítica ni una certificación de calidad de todas las láminas.
- Se generó una ilustración específica para 1 Enoc 101 y se integró un preview JPEG 128×192 en los SVG editorial y Android. El concepto vectorial anterior quedó preservado. El master 1024×1536 está en el entorno de trabajo, pero todavía no está archivado en GitHub.
- Se amplió `BookExperience.kt`: portada SVG de cuero marrón, prólogo e introducción de la front matter, índice con búsqueda y filtro de marcadores, guardado de capítulo/página, marcadores persistentes, tamaño de letra, modo nocturno, control del ambiente sonoro y transición animada de vuelta de página. La implementación es nueva y **aún no se considera verificada por CI ni por prueba física**.
- Se corrigió el recurso de fondo de los iconos adaptativos mediante un recurso de color Android válido y se refinó el vector del libro para el launcher.
- La rama `feature/immersive-book-reader` y el PR #1 siguen pendientes de CI y QA. No se declara compilación ni integración en `main`.
- Próximos pasos: revisar el resultado de CI y corregir errores; probar el pliegue, el índice y el desbordamiento en pantallas pequeñas; archivar los masters de ilustración; completar las láminas que aún solo tienen conceptos; integrar las ilustraciones en el PDF imprimible y ejecutar QA editorial y de impresión.


## Verificación de automatizaciones — 2 de diciembre de 2026
- Android: GitHub Actions `Android build`, ejecución [#46898989303](https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/46898989303), commit `720f45a09163c93ef669c038451d33df327642b8`: **correcto**. Pasaron `testDebugUnitTest` y `assembleDebug`; se subió el artefacto `el-libro-de-enoc-debug-apk` (9.395.184 bytes; SHA-256 `a3d9159890db59f192fac0be92b51731428b95511e3c4748c85eec16266d9949`; vence el 1 de enero de 2027). Es un APK de depuración, no un APK release firmado ni una prueba en teléfono físico.
- PDF: GitHub Actions `Book PDF editorial proof`, ejecución [#46898702522](https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/46898702522), commit `ef2ebe861c4cf64b71fc64186093ce1d7156e7ca`: **correcto**. El verificador informó 108 capítulos y 232 páginas; se subió `el-libro-de-enoc-pdf-prueba-editorial` (363.533 bytes; SHA-256 `8e8605be3d88b470461f82940464365502d5aa9a44eefda8997aa874f74e358b`; vence el 1 de enero de 2027). Es una prueba editorial automatizada, todavía no la edición imprimible final: falta revisión visual, aparato completo, ilustraciones finales y comprobación tipográfica.
- La rama sigue en el PR #1, en borrador y sin fusionar. El éxito de CI valida compilación y empaquetado debug en GitHub Actions; no sustituye pruebas de uso en un dispositivo.


## 2 de diciembre de 2026 — capítulo 66: paráfrasis versicular e ilustración generada

- Reemplacé el resumen de tres puntos por una paráfrasis original separada en 66:1–3; quedó explícito que no es traducción literal ni edición crítica.
- Registré el suplemento editorial `[abide and]` de Charles en 66:1 y la frase abrupta de 66:3. La lectura de la voz como Noé se presenta como interpretación contextual de Heiser, no como variante ni certeza textual.
- Fuentes de trabajo: Charles 1917, cap. LXVI (Wikisource y ROJC), y el comentario secundario de Michael S. Heiser, vol. II, comentario a 66:1–3. No se cotejó directamente Ge'ez, fotografías de manuscritos ni aparato crítico completo.
- Generé una lámina específica: ángel alado conteniendo una compuerta de las aguas subterráneas. La preview JPEG 96×144 quedó embebida en los SVG editorial y Android; el concepto vectorial anterior se conserva como `chapter_66_vector_concept.svg`.
- Master PNG 1024×1536 SHA-256 `ddc24efe54bedd53b370fae729f583ec0606e41c9580217a7414645f63bfeec0`; no está archivado en GitHub. Preview SHA-256 `1bb55e9bb67bda799420cbc02f6abdb6e1dde374dc75648ba2e3bf248e4cea1a`.
- Actualicé el catálogo Android para identificar el capítulo como paráfrasis provisional y mostrar las tres unidades 66:1–3.
- **Pendiente:** CI tras este commit, QA visual en dispositivo, cotejo filológico y archivo del master de impresión. Siguiente capítulo en secuencia: 67.


## 2 de diciembre de 2026 — reparación de la lámina 66 y del flujo PDF

- Se revisó el resultado real de GitHub Actions para el commit `e66ceddf31ce783a45908e4f82b94661ef0201bd`: Android build correcto (ejecución [46903182979](https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/46903182979)); la prueba PDF falló en el capítulo 66 porque la JPEG incrustada en `chapter_66.svg` tenía un flujo de imagen dañado (ejecución [46903166344](https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/46903166344)).
- Se reemplazó el recurso activo del capítulo 66, tanto en `assets/illustrations/` como en la copia Android, por la lámina SVG vectorial específica ya conservada como `chapter_66_vector_concept.svg`. La escena sigue representando el ángel, la compuerta y las aguas subterráneas; no se usa la preview JPEG defectuosa.
- El generador PDF ahora intenta recurrir al archivo `chapter_NN_vector_concept.svg` si un SVG principal no puede rasterizarse; deja una advertencia visible y falla si tampoco puede renderizar la alternativa. Esto no sustituye la corrección del recurso activo ni convierte un concepto en master de imprenta.
- Se corrigió en el índice de capítulos la referencia con mayúsculas incorrectas a `docs/PROGRESS.md` y se retiró el enlace a un archivo `chapter_107_generated.svg` que no existe en el repositorio.
- **Verificación pendiente:** esperar la nueva ejecución PDF sobre este commit y comprobar si aparecen otras láminas con datos raster dañados. No se declara PDF final, masters archivados, ni edición imprimible terminada.


## 2 de diciembre de 2026 — reemplazo de previews dañadas en cuatro capítulos

- La ejecución PDF [46908234101](https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/46908234101) confirmó que, tras reparar el capítulo 66, las imágenes de 95, 99 y 103 no se podían decodificar y que la preview PNG del 106 fallaba en libpng. El generador pudo recurrir a los SVG de concepto para 95, 99 y 103, pero no existía un concepto separado para 106.
- Se sustituyeron los recursos activos de 95, 99, 103 y 106 por nuevas láminas vectoriales originales y específicas: Enoc y la balanza injusta (95); idolatría, medidas falsas y opresión (99); memoria celestial, banquete de los injustos y lamento de los oprimidos (103); nacimiento de Noé, reacción de Lamec y consulta a Enoc (106). Se actualizaron tanto los SVG editoriales como las copias offline Android.
- Los antiguos conceptos vectoriales se conservaron cuando existían. La preview generada de 106 queda como antecedente no fiable; el PDF debe usar el nuevo `chapter_106.svg` si falla la preview.
- Se actualizó la documentación individual de los cuatro capítulos para describir el recurso activo y dejar constancia de que las previews raster anteriores no se consideran masters de imprenta archivados.
- El generador PDF ahora puede recurrir a un concepto vectorial específico o al SVG principal del mismo capítulo. **Pendiente:** ejecutar nuevamente el PDF y Android CI; inspeccionar todas las páginas ilustradas; archivar masters raster de alta resolución; completar cotejo crítico y edición imprimible. No se declara terminado el libro.


## 2 de diciembre de 2026 — cobertura de CI para cambios de ilustraciones

- Se amplió el filtro de rutas de `Book PDF editorial proof` para incluir `assets/illustrations/**`. Así, las próximas sustituciones o correcciones de láminas dispararán la generación y validación del PDF aunque no cambie el texto de un capítulo.
- El commit de las nuevas láminas 95, 99, 103 y 106 ya está en la rama del PR; queda pendiente observar la nueva ejecución Android/PDF y corregir cualquier SVG adicional que no renderice.


## 2 de diciembre de 2026 — retiro de la preview dañada del capítulo 106

- Se retiró `assets/illustrations/chapter_106_generated.svg`: su PNG incrustado fallaba al ser leído por libpng durante la composición. La ilustración vectorial específica `chapter_106.svg` queda como recurso activo editorial y Android, y el PDF ya puede usarla directamente sin advertencia.
- Se corrigió el índice de capítulos para no enlazar el archivo retirado. La generación PDF se dispara también ante cambios en `assets/illustrations/**`.


## 2 de diciembre de 2026 — QA de PDF y corrección de navegación/activos Android

- En el commit `f794ed374ead45fe565e2a80fd1a08df35a8408d`, GitHub Actions completó **Android build** y **Book PDF editorial proof** correctamente. La prueba editorial produjo 261 páginas, contiene los 108 capítulos e integró 43 ilustraciones; no registró advertencias de renderizado. El PDF sigue siendo una prueba editorial provisional, no una edición crítica final.
- Se descargó e inspeccionó el PDF: portada de cuero, páginas de pergamino, prólogo/introducción, índice y láminas de los capítulos 66, 95, 99, 103, 106 y 108 aparecen en la composición. El APK debug empaqueta la portada y 43 SVG offline.
- La inspección del código detectó un error de ruta que el compilador no podía descubrir: el lector pedía `chapter_106_generated.svg`, una preview retirada por estar dañada. Se corrigió el selector para usar `chapter_106.svg`; también se retiraron referencias antiguas a `chapter_107_generated.svg`, que no existe. Se elimina la copia Android de la preview 106.
- Se corrigió el eje de giro: al avanzar, la hoja pivota por el borde derecho; al retroceder, por el izquierdo, como en un libro físico.
- Se añadió una comprobación automática al workflow Android para verificar la portada y las 43 ilustraciones offline antes de compilar. **Pendiente:** ejecutar CI sobre este ajuste, instalar/probar en un dispositivo real y continuar el cotejo textual y la preparación editorial final.


## 2 de diciembre de 2026 — limpieza del material de apertura

- Se retiró del front matter el encabezado `Dedicatoria` con el texto provisional “Espacio reservado para la dedicatoria del autor”. Al no existir una dedicatoria aprobada, se evita publicar un placeholder; la página podrá incorporarse cuando el autor aporte un texto definitivo.
- El prólogo y la introducción continúan identificados honestamente como borradores editoriales. No se presentan como aparato académico concluido.


## 2 de diciembre de 2026 — verificación de artefactos Android y PDF

- En el commit `5fdaf942aeb0c9485b7e1a8293c773abcb29a49d`, el workflow Android [46910860569](https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/46910860569) terminó correctamente: comprobación de portada y 43 ilustraciones offline, pruebas del catálogo, ensamblado del APK debug y subida del artefacto. El ZIP del APK tiene digest `sha256:8eee84ecab95f3cbf73165ae6e1883517e0bcc5b9c9bfc8efa5035f506225f68`.
- La prueba PDF [46910837971](https://github.com/mimtrix2236-png/El-libro-de-enoc/actions/runs/46910837971) terminó correctamente sin advertencias de renderizado: 261 páginas, 108 capítulos y 43 ilustraciones integradas. SHA-256 del PDF generado: `53f33ece34d6ebce58feb46cc076b62eee53b6ebd6e34630534a07272fbe2baa`.
- Se descargaron y verificaron los dos artefactos. El PDF incluye portada, prólogo, introducción, índice, apéndices I y II, referencias a 4Q212/4Q203 y textos relacionados; ya no contiene el placeholder de dedicatoria. El APK incluye la portada SVG, 43 ilustraciones de capítulo y los recursos adaptive launcher; no contiene las rutas retiradas `chapter_106_generated.svg` ni `chapter_107_generated.svg`.
- **Límite de QA:** el APK es debug y se compiló correctamente, pero aún no se instaló ni probó en un teléfono físico. El PDF sigue siendo prueba editorial, no una edición crítica final ni un PDF de imprenta aprobado.
- **Siguiente tramo:** integrar/crear ilustraciones para capítulos 1–65; continuar la auditoría textual de 1–108 con ediciones y estudios fiables, manteniendo visibles las lagunas y variantes; archivar masters de ilustración de alta resolución; completar pruebas reales de lectura y preparar build release firmado.


## 3 de diciembre de 2026 — auditoría de cobertura 66–108

- Se inventariaron los 43 archivos canónicos de paráfrasis (66–108) y las 43 láminas SVG principales de esos capítulos en la rama del PR. No hay huecos en la secuencia de nombres.
- Se documentó la existencia de un archivo adicional de traducción de trabajo para el capítulo 66, que no debe confundirse con la paráfrasis ni presentarse como traducción validada.
- Se registraron como controles abiertos el salto 82:13→82:15 en Charles 1917, la cuestión textual de 66:1/66:3, la transmisión diferenciada del capítulo 108 y la falta de verificación general de masters de imprenta.
- El informe `docs/audits/auditoria_cobertura_66_108_2026-12-03.md` describe el alcance exacto: inventario de rutas, no colación filológica ni control visual de imprenta.
- **Próximo tramo:** revisión de contenido y fuentes capítulo por capítulo; luego masters/QA de las láminas 66–108 y producción de ilustraciones específicas para 1–65. No se declara completada la edición.


## 4 de diciembre de 2026 — auditoría documental provisional de capítulos 66–75
- Revisé los borradores 66–75 y creé `docs/audits/auditoria_66-75_2026-12-04.md` con cobertura, decisiones editoriales, distinción entre variantes de traducción y variantes manuscritas, y pendientes por capítulo.
- Quedaron destacados como puntos sensibles: el suplemento de Charles en 66:1; la abrupta voz de 66:3; los corchetes y nombres de 69; la ambigüedad de 70:1–2; la laguna/emendación de 71:13–16; y los límites de la correspondencia entre los capítulos astronómicos 72–75 y 4Q208–4Q211.
- Esta revisión se basa en los borradores y las fuentes que estos registran; no se inspeccionaron manuscritos, fotografías ni aparatos críticos completos. No se declara verificación filológica final.
- Los capítulos 66–75 declaran un concepto y un SVG específico cada uno, pero eso no certifica masters de imprenta ni QA visual individual.
- Siguiente tarea: completar la auditoría integrada 66–108 y continuar con la revisión documental 1–65; después, auditar ilustraciones y masters, derechos, integración Android y arte final del libro.


## 6 de diciembre de 2026 — reconciliación de inventario de capítulos 1–10
- Intenté recuperar los cinco primeros archivos canónicos esperados en `docs/chapters/NN_capitulo_NN_parafrasis.md`; GitHub devolvió 404 para cada ruta consultada en la rama.
- Esto contradice la afirmación de la auditoría estructural del 5 de diciembre de que los 65 archivos canónicos estaban presentes. Añadí `docs/audits/reconciliacion_inventario_01-10_2026-12-06.md` y dejé la discrepancia explícita, sin concluir que los borradores no existan.
- No reescribí capítulos ni generé ilustraciones sin recuperar el texto fuente real: hacerlo podría duplicar o sobrescribir trabajo existente y producir arte no vinculado al contenido.
- Estado: ubicación/nomenclatura de los borradores 1–65 pendiente de resolución mediante inventario verificable del árbol Git. No se realizó cotejo filológico ni build en esta ejecución.


## 7 de diciembre de 2026 — revisión focal de capítulos 69–71
- Leí los borradores 69, 70 y 71 y revisé como texto fuente los SVG editoriales correspondientes.
- Creé `docs/audits/revision_focal_69-71_2026-12-07.md` con controles de coherencia entre paráfrasis, cautelas textuales y concepto gráfico.
- Se mantuvieron abiertos los corchetes editoriales y la lista de nombres de 69; la ambigüedad sintáctica de 70:1–2; y la laguna de 71:13 junto con la emendación de tercera persona de Charles en 71:14–16.
- Los tres SVG existen y representan escenas distintas relacionadas con sus capítulos. La revisión fue del código SVG, no una inspección de renderizado ni una certificación de resolución de imprenta. No se generaron masters nuevos.
- No se cotejaron directamente manuscritos ni el Ge'ez; los borradores continúan siendo paráfrasis provisionales. No se afirma verificación filológica.
- Siguiente paso: continuar con 72–75 y después 76–82, priorizando correspondencias fragmentarias y evitando atribuir automáticamente a cada versículo los fragmentos astronómicos de Qumrán.


## 8 de diciembre de 2026 — auditoría focal 72–75
- Revisé los borradores 72–75 y consulté extractos accesibles de Reed (2017), Ratson (2019), el perfil de 4Q210 en *A Handbook of the Aramaic Scrolls from Qumran* y la síntesis del *Oxford Handbook of Biblical Studies*.
- Registré que 4Q208 conserva principalmente un calendario lunar sincronístico sin paralelo textual directo en 1 Enoc 72–82; 4Q210 ofrece paralelos directos en sectores de 76–78, no en 72–75. Las conexiones de 72–75 con el material arameo son indirectas y discutidas.
- Ratson destaca continuidad y pluralidad textual entre 4Q208 y 4Q209; no debe reducirse la diferencia entre testigos a errores de copista ni armonizar el esquema arameo con la versión etiópica.
- Creé `docs/audits/auditoria_focal_72-75_2026-12-08.md` con fuentes consultadas, límites de evidencia y tareas de cotejo.
- No consulté fotografías de manuscritos ni el aparato crítico completo de DJD 36/Drawnel; la revisión no constituye verificación filológica definitiva. No inspeccioné visualmente los SVG ni generé masters nuevos.
- Próximo foco: revisar 72–75 contra ediciones críticas completas y avanzar a 76–82, manteniendo separadas las versiones aramea y etiópica; luego QA visual de ilustraciones, integración Android y edición PDF.


## 9 de diciembre de 2026 — precisión del mapa de testigos 83–90
- Añadí un addendum a `docs/auditoria_83-90_fuentes.md` con las asignaciones fragmentarias específicas de 4Q204, 4Q205, 4Q206 y 4Q207 según la tabla de Drawnel (2019), contrastadas con una síntesis académica de Dawson.
- Se precisó que 4Q207 solo se asigna a 86:1–3; 4Q206 a sectores de 88–89; y 4Q204/205 a fragmentos concretos, no a capítulos completos. La tabla consultada no asigna fragmentos a 85 ni 90; esto no prueba que nunca existieran versiones arameas de esos capítulos.
- Se mantuvo la variante de extensión en 89:1b–9 informada por Drawnel (2023), sin afirmar inspección propia de los fragmentos.
- No se modificaron las paráfrasis ni se generó arte nuevo: la prioridad fue corregir la precisión de las atribuciones manuscritas antes de añadir contenido potencialmente redundante.
- No se leyeron fotografías ni ediciones críticas completas; no se declara cotejo diplomático ni validación filológica final. No se ejecutó build Android/PDF en esta actualización.
- Próximo paso: revisión de los capítulos 91–95 y después 96–108, separando con precisión testigos directos, paralelos y ausencia de evidencia; luego QA visual de assets y verificación de app/PDF.


## 10 de diciembre de 2026 — separación editorial de las unidades del capítulo 91
- Revisé el archivo canónico `docs/chapters/91_capitulo_91_parafrasis.md` y corregí una presentación que mezclaba la exhortación familiar con el Apocalipsis de las Semanas como si fueran un discurso continuo.
- La paráfrasis ahora distingue 91:1–10 y 18–19 de 91:11–17, identifica esta última unidad como las semanas octava a décima y advierte que la numeración/orden etiópico está desplazado respecto de la organización crítica habitual.
- Se mantuvo la naturaleza provisional: 4Q212 se describe como testimonio fragmentario, no como copia completa ni base para reconstruir pasajes ausentes. No se inspeccionaron fotografías ni aparato crítico completo en esta ejecución.
- La ilustración propuesta para 91 queda documentada como composición de dos registros; no se generó ni se certificó un master nuevo.
- Próximo paso: revisar 92–95 en sus archivos canónicos, comprobar que cada resumen distingue unidades literarias y no omite material; después continuar el control 96–108 y la auditoría integral de arte.
- No se ejecutó build Android ni generación PDF en esta revisión.


## 11 de diciembre de 2026 — auditoría focal de capítulos 96–100
- Leí los cinco borradores canónicos 96–100 y añadí `docs/audits/auditoria_focal_96-100_2026-12-11.md`.
- Se preservaron como controles abiertos el suplemento entre corchetes de 96:2; las lecturas difíciles 97:9d–e y 97:10; las variantes de destinatarios y formulación en 98:1–3; la cautela de 98:5; las diferencias «ley/alianza» y «medida/fundamento» de 99; y el alcance no necesariamente continuo del testimonio griego para 100.
- Se verificó la coherencia de las notas y del estado de las ilustraciones a partir de los propios archivos: algunas láminas son SVG conceptuales y otras previews pequeñas; ninguna queda certificada aquí como master de imprenta.
- No se inspeccionaron fotografías de manuscritos, manuscritos Ge'ez ni aparatos críticos completos; esta es una auditoría editorial documental, no una colación filológica.
- Siguiente bloque: revisar 101–108 y la transición textual hacia el relato de Noé; después QA visual de las láminas 96–108 y revisión integral del libro.


## 12 de diciembre de 2026 — auditoría focal de capítulos 101–108
- Leí los ocho borradores canónicos 101–108 y añadí `docs/audits/auditoria_focal_101-108_2026-12-12.md`.
- La revisión conserva las diferencias entre la forma etiópica y la griega en 102; la cobertura parcial del papiro Chester Beatty–Michigan XII; los suplementos/corrupciones editoriales de Charles en 102–104 y 106/108; la división alternativa del cierre 105; el orden de versículos de 106; y el estatuto separado del capítulo 108.
- Se identificó un control de integración pendiente en 107: su borrador menciona `chapter_107_generated.svg` además del concepto anterior; debe verificarse que el selector Android y el PDF usen una ruta existente.
- Los ocho borradores describen escenas específicas, pero esta ejecución no renderizó los SVG, no verificó hashes de copias offline ni archivó masters de alta resolución. La auditoría se limita al contenido documental y a las rutas declaradas.
- No se inspeccionaron manuscritos ni aparatos críticos completos; las paráfrasis siguen siendo provisionales. No se afirma colación filológica ni verificación académica definitiva.
- No se ejecutó compilación Android ni generación PDF en esta actualización.
- Siguiente paso: reconciliar e inventariar los recursos 101–108 (incluida la ruta de 107), luego continuar con QA de ilustraciones y revisión textual integral 66–108; después resolver la ubicación canónica de 1–65, integración y edición final.

## 13 de diciembre de 2026 — control editorial focal 106–108
- Leí los borradores canónicos 106–108 y añadí `docs/audits/control_editorial_106-108_2026-12-13.md` (commit de auditoría: `542b2517a46cbedb8de9cfc25aa40e8712507c39`).
- En 106 confirmé que la paráfrasis conserva el orden impreso por Charles, con 106:17 después de 106:14; no reconstruye las cláusulas corruptas de 106:2–3 ni incorpora como segura la interpolación entre corchetes de 106:16. Se recuerda que 1Q20 y 4Q534–536 son paralelos noánicos, no copias de 1 Enoc 106.
- En 107 se detectó que el borrador menciona dos nombres de recurso (`chapter_107.svg` y `chapter_107_generated.svg`); esta ejecución no inspeccionó el árbol de assets ni el selector, por lo que la ruta activa sigue pendiente de comprobación real.
- En 108 se mantiene la unidad literaria independiente y no se reconstruyen las lecturas dañadas ni la sintaxis difícil.
- No se inspeccionaron manuscritos, fotografías ni aparatos críticos completos. Tampoco se renderizaron SVG, compararon hashes, ejecutaron Gradle/Android ni generaron PDF. No se declara verificación filológica, calidad de imprenta ni build exitoso.
- Próxima tarea técnica: resolver con inventario real la ruta de la lámina 107 y comparar los assets 106–108 entre carpeta editorial y Android; luego ejecutar pruebas de render/CI. La revisión integral 1–108, masters de 1–65, cotejo crítico, release firmado y prueba en dispositivo siguen pendientes.
