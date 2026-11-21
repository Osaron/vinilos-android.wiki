# HU09 · Accessibility Scanner · Hernán

**Fecha:**21 de noviembre de2026, Colombia. **Hallazgo:** [issue #124](https://github.com/Osaron/vinilos-android/issues/124). **Corrección:** [PR #125](https://github.com/Osaron/vinilos-android/pull/125), abierto hacia develop; no se ha fusionado.

## Entorno y cortes

- Antes:`4575bd29e791f1feb86f640eb78115d7b16f302c`.
- Después:`d70a75df91068ee5d9ae08eebde98ac564960112`, rama`fix/hu09-scanner-descripcion-calificacion`.
- Scanner oficial2.5.1.896851528, versionCode 331, instalado desde Google Play en un AVD y trasladado sin modificaciones mediante sus APK/splits al AVD alternativo.
- AVD de resultados:Vinilos_API_35, Android 15/API 35, Google APIs/arm64, serialemulator-5554;1080×2400 y420dpi. Fuente 1.0/1.5, vertical y horizontal.
- Umbrales observados sin modificar: contraste de texto4.50, imágenes3.00, objetivo táctil48dp (`18-configuracion-scanner.png`).
- Vinilos debug corregido SHA256:`6e1456d6f0ce1e50a7ffef4394f8c0ea2d72aa771d4ef4bc94e421f46b2b538f`. No es APK de release final.
- Backend local3000, álbum101«Poeta del pueblo», coleccionista100«Manolo Bellon». Solo lectura y validación vacía; no se enviaron comentarios válidos. Borrador de prueba`Borrador_Scanner_HU09`, calificación 4.

## Recorrido observado y resultados

| Paso | Pantalla y corte | Resultado | Evidencia |
|---|---|---|---|
|1|Formulario inicial,100%, antes|1sugerencia informativa de descripción duplicada|02-resultado-inicial-api35-googleapis.png;03-lista-inicial.png;04-detalle-duplicacion.png|
|2|Errores de comentario/calificación,100%, antes|La misma sugerencia; errores visibles|05-errores-formulario.png;06-resultado-errores.png|
|3|Inicial,100%, después|Scanner: «No suggestions»|08-formulario-corregido.png;09-resultado-corregido-100.png|
|4|Errores,100%, después|Scanner: «No suggestions»|10-errores-corregido.png;11-resultado-errores-corregido.png|
|5|Borrador ycalificación 4,150%, después|Texto/selección conservados; Scanner: «No suggestions»|12-borrador-150-corregido.png;13-resultado-150-corregido.png|
|6|Horizontal150%, zona superior, después|Borrador visible; Scanner: «No suggestions»|14-horizontal-superior.png;15-resultado-horizontal-superior.png|
|7|Horizontal150%, desplazado aacciones, después|Calificación4/Publicar/Cancelar accesibles por desplazamiento; Scanner: «No suggestions»|16-horizontal-acciones.png;17-resultado-horizontal-acciones.png|

Se inspeccionaron las capturas del recorrido y los resultados guardados. En la muestra no se observó superposición de contenido propia deVinilos. El botón/menú flotante deScanner aparece en algunas imágenes; es superposición de la herramienta. En horizontal se inspeccionaron ambas zonas y se conserva evidencia de sus límites visibles; no se afirma visibilidad simultánea de todo el formulario.

## Hallazgo y corrección

Scanner identifica`comment_rating_label`: su texto hablado«Calificación» coincide con otro elemento. ElRadioGroup repetía el mismo`contentDescription`. Se retiró únicamente esa descripción del contenedor; permanecen etiqueta visible, cinco opciones y descripciones individuales«CalificaciónN de5». No cambian escala1–5, validación, envío ni borrador.

Tras el cambio, los cinco escaneos completados mostraron cero sugerencias. Además, unitarias/Lint/construcción aprobadas y **5/5 pruebas existentes de CommentAlbumTest** aprobadas, cero fallos/errores/omitidas; véanse`verificacion-correccion.log`,`regresion-hu09.log`yXML. No se escribió una prueba que repitiera la configuración del layout; se verificó mediante la herramienta que detectó el problema y la regresión funcional existente.

## Exportación original y trazabilidad

`exportacion-original/` conserva siete capturas originales deScanner, su base de resultados y unJSON resumido. Solo se exportó información deescaneos, no preferencias/cuentas/perfiles. Las ejecuciones1y2 corresponden al corteanterior;3–7 alcorregido. La base conserva resultados`INFO`/`NOT_RUN`; la sugerencia original es`INFO`. Losnumerosos registros`NOT_RUN`porcomprobación/elemento **no son sugerencias ni pruebas aprobadas**. Elresultado comunicado es elque muestra laUI deScanner; no se afirma que toda comprobación sea aplicable a cada nodo.

Las capturas`intento-googleplay-sin-informe.png`e`intento-navegacion-150-descartado.png`no se usaron como aprobación: la primera no tiene informe y la segunda muestra una pantalla distinta del formulario. Se preservan como intentos descartados.

## Incidencia del entorno y límites

El AVD separadoVinilos_Scanner_API_35/Google Play/API 35 cerróScanner al procesar conSIGILL enTFLite/MLKitOCR. El proceso afectado fue`com.google.android.apps.accessibility.auditor`, noVinilos; ver`scanner-crash-api35.log`. Se conservan versionesGMS deambosentornos. El mismoScanner funcionó en el AVDGoogle APIs; no se atribuye una causa exacta alprocesador sin más análisis. No hubo que usar teléfonos físicos.

Este informe **solo cubre HU09 en estos estados y API 35**. No certifica accesibilidad total, todosloscontrastes delMVP ni ausencia dedefectos. Siguen aparte anuncios automáticos/gestosTalkBack, sesiones reales deusabilidad y Scanner para otraspantallas. La[guía oficial](https://support.google.com/accessibility/android/answer/6376570)presentaScanner como complemento dela revisiónmanual.

Se restauró fuente 1.0, user_rotation0, accelerometer_rotation1 y servicios deaccesibilidaddesactivados. ADBroot se usó en el AVDGoogle APIs solo para exportar los resultados deScanner y se devolvió a modo normal. No se modificó producción/backend para simular un resultado.

## Checklist de esta revisión

- [x] Instalar/configurar Scanner y registrar entorno.
- [x] Capturar hallazgo anterior y reproducir en validación vacía.
- [x] Corregir descripción duplicada y repetir cinco escaneos.
- [x] Guardar capturas/resultados originales y verificar regresión5/5.
- [x] Crear issue #124 y PR #125 revisable.
- [x] Restaurar ajustes del emulador.
- [ ] IntegrarPR #125 después de revisión/CI y repetir humo si cambiaelcorte.
- [ ] Completar accesibilidad del resto delMVP y pruebasmanuales pendientes.

## Evidencias visibles

![Sugerencia anterior](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/scanner-hu09/04-detalle-duplicacion.png)

![Formulario corregido con fuente150%](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/scanner-hu09/12-borrador-150-corregido.png)

![Scanner después de corregir](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/scanner-hu09/13-resultado-150-corregido.png)

[Resultados estructurados](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/scanner-hu09/resultados-estructurados.json) · [RegresiónHU09 XML](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/scanner-hu09/regresion-hu09.xml)
