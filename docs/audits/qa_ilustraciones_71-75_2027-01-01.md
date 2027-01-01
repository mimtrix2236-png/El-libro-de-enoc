# QA preliminar de ilustraciones 71–75 — 1 de enero de 2027

**Tipo de control:** lectura de los borradores, inspección estructural de los SVG (metadatos, lienzo y elementos vectoriales) y comparación de SHA de Git entre la carpeta editorial y Android. No se ejecutó un renderizador SVG ni se inspeccionaron píxeles en esta ejecución; por tanto, no es aprobación visual final.

| Capítulo | Motivo específico documentado | Correspondencia con el borrador | Sincronización Android |
|---|---|---|---|
| 71 | Enoc ante la morada celestial, el trono y corrientes de fuego; guardianes en torno al palacio | Alta a nivel conceptual. La imagen se centra en la visión del trono y no debe ilustrar como hecho la reconstrucción entre corchetes de Charles en 71:13 ni resolver visualmente la variante de persona gramatical de 71:14–16. | SHA idéntico: `5d5d423b7cf86130571fb02c56c4c32e6dad7b86`. |
| 72 | Rueda/horizonte con seis puertas del recorrido solar | Alta. Representa el esquema de puertas y el recorrido solar; el pie debe aclarar que se trata de cosmología del texto, no de astronomía moderna. | SHA idéntico: `848f0ce0b54ae3ad07ab65d611eb91828eac19d2`. |
| 73 | Rueda celeste con fases lunares | Alta. La secuencia visual resume el crecimiento y mengua; no debe presentarse como modelo astronómico exacto ni como solución de las fracciones difíciles de 73:5–8. | SHA idéntico: `6f851f9df98a076ffbff6105fa3733169636d89d`. |
| 74 | Rueda calendárica y marcas de ciclos lunares | Alta a nivel de tema. Evitar que la simetría gráfica sugiera que las cuentas internamente difíciles de 74:10–16 ya fueron armonizadas o verificadas. | SHA idéntico: `98ad6ee89084913f32dfabf4a84500482f6ae939`. |
| 75 | Cuatro estrellas guardianas alrededor de una rueda anual y luminares | Alta a nivel conceptual. Los cuatro astros son una representación simbólica de los cuatro días especiales; no deben confundirse con una identificación explícita de cuatro ángeles en el texto. | SHA idéntico: `422cf850a3a9f07080f0e80fc804df2827b4d54f`. |

## Controles estructurales

- Los cinco SVG declaran un lienzo vertical `viewBox="0 0 512 720"` y un `aria-label` distinto y específico.
- Conteo simple de elementos vectoriales detectados: 71 (44), 72 (39), 73 (42), 74 (49), 75 (36). Es una comprobación de diferenciación estructural, no una medida de calidad.
- Los cinco blobs editoriales y los cinco blobs Android tienen SHA idénticos. Esto acredita igualdad binaria en Git, no el correcto renderizado por Android.
- Se identificaron coordenadas fuera de rango en algunos trazados que están compensadas por transformaciones SVG; el chequeo textual no basta para decidir si hay recorte. Se requiere renderizado real.
- No se localizaron ni verificaron masters raster de alta resolución en esta revisión. Los SVG actuales no deben darse por aprobados para imprenta sin prueba de tamaño, contraste y detalle.

## Observaciones editoriales

1. Capítulo 71: mantener en el pie la cautela sobre la laguna y la emendación de Charles en 71:13–16.
2. Capítulos 72–75: conservar la distinción entre el modelo cosmológico/calen­dárico del texto y las reconstrucciones modernas de los fragmentos arameos.
3. Capítulo 74: la ilustración es temática; no sustituye la auditoría aritmética y textual de 74:10–16.
4. Capítulo 75: presentar las cuatro estrellas como símbolo de composición, no como transcripción de una identificación textual.

## Fuentes y límites

- R. H. Charles, *The Book of Enoch* (1917), caps. 71–75; se registran las transcripciones de trabajo en los borradores individuales. Son fuentes de trabajo de dominio público, no una edición crítica moderna.
- Loren T. Stuckenbruck, *1 Enoch 91–108* (De Gruyter, 2007), vista previa de la introducción consultada en esta ejecución: https://api.pageplace.de/preview/DT0400.9783110204131_A19081741/preview-9783110204131_A19081741.pdf. Su mapa de testigos de 91–108 se usa sólo para el bloque final y no se extrapola a 71–75.
- Henryk Drawnel, “An Introductory Bibliography for the Study of 1 Enoch” (2018), tabla de manuscritos astronómicos y referencias a 4Q208–4Q211: https://czasopisma.kul.pl/ba/article/download/3244/3947#page=3.

No se inspeccionaron fotografías de manuscritos, aparatos críticos completos ni renderizados de estos cinco SVG. El QA queda clasificado como **estructural/semántico preliminar**.

**Resultado:** cinco ilustraciones de motivo diferenciado y sincronizadas binariamente con Android; aprobación visual, pruebas de dispositivo y calidad de imprenta pendientes.
