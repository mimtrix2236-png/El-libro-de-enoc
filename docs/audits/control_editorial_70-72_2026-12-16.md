# Control editorial y de recursos — capítulos 70–72

**Fecha:** 16 de diciembre de 2026  
**Rama consultada:** `main`  
**Alcance:** lectura de los tres borradores y comparación de los SVG editoriales con sus copias Android. Este control no constituye una nueva colación de Ge'ez ni verificación de manuscritos.

## Resultado por capítulo

### 1 Enoc 70 — elevación de Enoc
- El borrador conserva la ambigüedad de 70:1–2 entre la referencia al nombre de Enoc y la del Hijo del Hombre. No se debe elegir un antecedente pronominal sin cotejar la sintaxis y el testimonio Ge'ez.
- La diferencia Charles/Laurence sobre “dos vientos” frente a “dos espíritus” queda correctamente etiquetada como diferencia de traducción en las fuentes citadas, no como variante manuscrita demostrada.
- La imagen específica representa carro, corrientes de viento y morada celestial; no debe leerse como reconstrucción literal de una geografía celeste.

### 1 Enoc 71 — palacio celestial e identificación
- El borrador distingue la laguna reconstruida por Charles en 71:13 de texto conservado.
- Mantiene separada la emendación de Charles a tercera persona en 71:14–16 de la lectura en segunda persona reportada para el Ge'ez. La identidad del personaje no se resuelve editorialmente.
- La ilustración del palacio, trono y guardianes corresponde al episodio, pero no representa la laguna ni toma partido sobre la lectura “tú eres”.

### 1 Enoc 72 — puertas del sol
- El borrador presenta las seis puertas y las proporciones de día/noche como cosmología antigua del texto, no como astronomía moderna.
- La afirmación de 364 días queda atribuida al modelo del capítulo. No se debe armonizar automáticamente con calendarios de Jubileos ni con los fragmentos astronómicos de Qumrán.
- La nota distingue la presencia de material arameo astronómico en Qumrán de la ausencia, en las asignaciones citadas en este proyecto, de un fragmento identificado aquí como copia directa de 72:1–37.

## Correspondencia de ilustraciones

Se recuperaron los tres SVG de `assets/illustrations/` y sus homólogos en `app/src/main/assets/illustrations/`. GitHub devolvió el mismo SHA de blob para cada pareja:

| Capítulo | Asset editorial / Android | SHA de blob |
|---|---|---|
| 70 | `chapter_70.svg` | `0128b06de70dcf487732c1f4b8d710cee04a5435` |
| 71 | `chapter_71.svg` | `5d5d423b7cf86130571fb02c56c4c32e6dad7b86` |
| 72 | `chapter_72.svg` | `848f0ce0b54ae3ad07ab65d611eb91828eac19d2` |

Esto verifica igualdad de contenido almacenado entre los dos directorios, no render visual, calidad de impresión ni carga en un dispositivo.

## Límites y tareas abiertas
1. Cotejar 70–71 con una edición crítica de Ge'ez y su aparato, en particular antecedentes pronominales, 71:13–17 y la emendación de Charles.
2. Revisar los cómputos y transiciones de puertas de 72 versículo por versículo contra una edición crítica; comparar 4Q208–4Q211 sin adjudicar paralelos indirectos como copias directas.
3. Renderizar y revisar visualmente los tres SVG en el WebView Android y en la maquetación PDF.
4. Continuar secuencialmente con 73–75; después completar el QA de 66–108 y la reconciliación con el catálogo offline.

**Estado:** borradores provisionales existentes; tres conceptos SVG específicos sincronizados editorial/Android. No se generó arte raster nuevo, no se ejecutó build, no se produjo PDF/APK y no se hizo cotejo directo de manuscritos en esta revisión.
