# Registro de progreso

## 23 de diciembre de 2026 — capítulo 80: control de fuentes y arte específico
- Reabrí el borrador 80 y la auditoría 76–82 antes de continuar la secuencia. El borrador ya separaba los suplementos de Charles en 80:5 y 80:7; amplié la nota de fuente para registrar una segunda transcripción pública consultada (Open Scroll) y evitar que diferencias de segmentación digital se armonicen sin revisar una edición impresa.
- Añadí una descripción iconográfica explícita, vinculada a 80:1–8: Uriel, luminares fuera de sus trayectorias y cosechas demoradas. La escena se define como simbólica, no como reconstrucción histórica ni predicción astronómica.
- Se generó una ilustración original de capítulo 80 en 1024×1536 PNG y una reducción de lectura de 256×384. La generación ocurrió el 23-12-2026. **No se transfirió el binario al repositorio GitHub en esta ejecución**; por ello no se considera asset versionado ni integrado. El SVG conceptual previo sigue siendo el asset del repo. No afirmar que la ilustración raster esté instalada en Android.
- Commit del borrador 80: `bdd0031805448a126d6fd66315172b60abb29cd1`.
- Se consultaron Charles 1917 y la transcripción Open Scroll para 80. No se inspeccionaron manuscritos Ge'ez/arameos ni aparato crítico completo. No se afirma verificación filológica.
- Se comprobó el estado combinado de CI del HEAD anterior `4d1e7ea4bd69bc0f3b4399273bebf9a235677fec`: no devolvió estados/checks. El nuevo commit de capítulo 80 tampoco tiene una ejecución de CI comprobada en esta sesión.
- Próxima tarea editorial: seguir el orden pendiente tras 80 y contrastar los capítulos 81–82 contra fuentes impresas/digitales fiables, manteniendo las cautelas de variantes ya registradas. En paralelo, archivar los masters raster en GitHub, auditar los assets 66–108 y comprobar integración/compilación Android.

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
- Se generó una ilustración específica para capítulo 76; se subió al repo como preview 160×160, no como arte final ni recurso integrado. Registro: `assets/generated/README.md`.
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
- La imagen generada para 76 se conserva en el repositorio como preview 160×160; no está integrada en el lector y no es final de imprenta.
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
- CI del conjunto 76–79 está pendiente; la corrección de paréntesis capítulo 66 y el test previo 76–78 habían pasado.
