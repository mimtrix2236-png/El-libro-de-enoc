# QA preliminar de ilustraciones 66–70 — 29 de diciembre de 2026

**Tipo de control:** inspección del código SVG, metadatos accesibles, composición descrita y correspondencia con los borradores; comparación de los archivos editoriales con los assets Android por SHA del blob Git. No se hizo renderizado en navegador ni inspección visual de píxeles en esta ejecución. Por tanto, este documento es una auditoría estructural y semántica preliminar, no aprobación artística final.

| Capítulo | Motivo específico descrito por el SVG | Correspondencia con el borrador | Asset Android |
|---|---|---|---|
| 66 | Ángel junto a una compuerta en una caverna, conteniendo aguas subterráneas | Alta a nivel conceptual: el borrador trata de los ángeles custodios de las aguas y la orden de mantenerlas contenidas. | SHA idéntico al editorial: `a4aa88f1d61005bcca1ac8ae95184a5bbf820bc2`. |
| 67 | Noé/estructura de madera y valle mineral con fuego | Alta a nivel conceptual: coincide con la promesa de preservación y el valle de castigo. Debe revisarse que la estructura no se rotule como arca terminada si el texto sólo habla de construcción. | SHA idéntico: `57891eaba9949cbcd0db7b13f4691081a0c38b5e`. |
| 68 | Miguel y Rafael en cámara celestial ante luz/rollo | Parcial-alta: representa el diálogo sobre el juicio; el borrador también incluye la entrega del libro a Noé, que no parece estar expresada en el motivo accesible del SVG. Considerar una señal secundaria del rollo/libro o mantener la escena como selección de 68:2–5, explicitándolo en el pie. | SHA idéntico: `927a34c77406eade7f18c24968ae826815fab2a9`. |
| 69 | Juramento cósmico, anillo/estrellas y escribas celestiales | Alta a nivel conceptual: corresponde al juramento que sostiene el cosmos y al registro de transgresores. Evitar que el diseño sugiera que los bloques entre corchetes de Charles son texto indiscutido. | SHA idéntico: `fa692673471e4627c1d296113a02afeebafae7cb`. |
| 70 | Enoc elevado en carro espiritual entre corrientes de viento, con camino celeste | Alta a nivel conceptual: corresponde a la elevación, los vientos y el lugar medido. La ambigüedad del sujeto en 70:1–2 debe quedar en el pie editorial, no resolverse sólo mediante la imagen. | SHA idéntico: `0128b06de70dcf487732c1f4b8d710cee04a5435`. |

## Controles estructurales observados
- Los cinco SVG usan un lienzo vertical `viewBox="0 0 512 720"`, con marco ornamental y paleta de pergamino/sepia.
- Cada archivo tiene `aria-label` distinto y nombra un motivo propio del capítulo; no son simples copias del mismo ornamento.
- Los cinco assets de `app/src/main/assets/illustrations/` tienen el mismo SHA de blob que sus equivalentes en `assets/illustrations/`. Esto confirma igualdad binaria en Git, no que Android los renderice correctamente.
- La inspección de fragmentos SVG mostró gradientes, patrones de tramado y geometría vectorial propia. No se validó XML/SVG con un renderizador ni se comprobó legibilidad en pantalla pequeña.

## Correcciones/acciones pendientes
1. Renderizar los cinco SVG en navegador/Android y comprobar recortes, contraste, tipografía ausente, escalado y artefactos.
2. Para 68, decidir si se añade una referencia secundaria a la transmisión del libro a Noé o si el pie identifica la escena como selección de 68:2–5.
3. Para 67, comprobar que el motivo de madera no sugiera detalles narrativos no afirmados por el texto.
4. Confirmar que los pies de imagen y nombres de archivo se mantienen enlazados al cambiar de capítulo en el lector.
5. No usar estos SVG 512×720 como masters de imprenta sin una prueba de resolución y detalle. No se localizaron masters raster de alta resolución en este control.

**Resultado:** cinco ilustraciones específicas y sincronizadas con Android a nivel de archivo; QA visual final, validación del render y calidad de imprenta siguen pendientes.
