# Auditoría de cobertura de los capítulos 66–108

**Fecha:** 3 de diciembre de 2026  
**Proyecto:** *El Libro de Enoc* — edición de trabajo de Mauro Iván Maidana  
**Rama auditada:** `feature/immersive-book-reader`

## Resultado de inventario

- Se localizaron los 43 archivos canónicos `docs/chapters/NN_capitulo_NN_parafrasis.md` para los capítulos 66 a 108, sin huecos en la secuencia de nombres.
- Se localizaron 43 láminas principales `assets/illustrations/chapter_NN.svg`, una por cada capítulo 66–108.
- El inventario de recursos principales no demuestra por sí solo que cada ilustración tenga master raster de alta resolución archivado, ni que cada composición haya sido revisada a tamaño de imprenta.
- La rama contiene además `66_capitulo_66_traduccion_de_trabajo.md`; no debe confundirse con el archivo canónico de paráfrasis ni tratarse como traducción validada.
- Existen archivos históricos con nombres abreviados (por ejemplo, `02.md`, `03.md`); la app y los procesos editoriales deben seguir usando la serie canónica con número y sufijo explícitos.

## Controles editoriales que deben permanecer abiertos

1. **No declarar traducción literal:** los 43 textos son borradores de paráfrasis. La presencia de una referencia bibliográfica en cada archivo no equivale a cotejo del Ge'ez o de manuscritos.
2. **Capítulo 82:** el borrador conserva el salto 82:13→82:15 de Charles 1917 y no inventa 82:14. La formulación calendárica debe continuar tratándose como la representación del texto, no como consenso histórico demostrado.
3. **Capítulo 66:** el suplemento editorial entre corchetes en Charles y la interpretación de la voz de 66:3 se mantienen como cuestiones documentadas, no como lecturas manuscritas resueltas.
4. **Capítulo 108:** debe permanecer identificado como admonición escatológica separada; no se debe presentar su transmisión textual como equivalente a la de los capítulos con fragmentos arameos o griegos conocidos.
5. **Ilustraciones:** los SVG son activos específicos por capítulo y permiten continuidad visual de pergamino/grabado. Aún falta verificar masters de alta resolución, procedencia de cada generación y revisión de detalle/legibilidad en impresión.

## Siguiente trabajo

La cobertura de nombres y láminas principales para 66–108 está completa en la rama, por lo que el próximo tramo de producción pasa a:
- auditar el contenido de cada capítulo frente a ediciones legalmente utilizables y estudios académicos accesibles;
- resolver discrepancias con notas explícitas, sin reconstrucciones especulativas;
- completar masters y control visual de las 43 láminas;
- avanzar con las ilustraciones faltantes de 1–65.

**Alcance de esta auditoría:** inventario de rutas en GitHub. No es una validación textual, filológica, iconográfica ni una certificación de calidad de imprenta.
