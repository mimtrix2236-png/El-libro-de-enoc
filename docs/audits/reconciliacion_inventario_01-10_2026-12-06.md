# Reconciliación de inventario editorial 1–10

**Fecha:** 6 de diciembre de 2026  
**Responsable editorial:** Mauro Iván Maidana  
**Rama examinada:** `feature/immersive-book-reader`

## Resultado de esta comprobación

Intenté recuperar individualmente los archivos canónicos esperados:

- `docs/chapters/01_capitulo_01_parafrasis.md`
- `docs/chapters/02_capitulo_02_parafrasis.md`
- `docs/chapters/03_capitulo_03_parafrasis.md`
- `docs/chapters/04_capitulo_04_parafrasis.md`
- `docs/chapters/05_capitulo_05_parafrasis.md`

GitHub devolvió HTTP 404 para los cinco paths en la referencia consultada. Por lo tanto, **en esta ejecución no pude confirmar ni leer esos archivos**. Esto entra en conflicto con la auditoría estructural del 5 de diciembre, que afirmó que los 65 archivos canónicos existían tras consultar un listado de directorio.

No voy a repetir esa afirmación como hecho confirmado hasta resolver la discrepancia con un inventario verificable del árbol de la rama. El 404 puede significar que los archivos usan otra ruta/nomenclatura o que la auditoría anterior consultó una referencia distinta; no demuestra por sí solo que los borradores no existan.

## Decisión editorial

- No crear paráfrasis sustitutivas a ciegas: primero hay que recuperar los textos reales y preservar el trabajo existente.
- No marcar capítulos 1–10 como revisados.
- No generar ilustraciones desconectadas del contenido real de cada capítulo.
- Mantener el diseño aprobado: cuero marrón rústico, pergamino semi envejecido y grabado sepia/tinta cálida.

## Próximo paso bloqueante

Resolver la ubicación real de los borradores 1–65 mediante un inventario del árbol Git de la rama; luego revisar secuencialmente 1–10, registrar fuente/variantes/incertidumbres y diseñar una lámina distinta por capítulo. Esta nota es una reconciliación de acceso y trazabilidad, no una auditoría textual ni una validación académica.
