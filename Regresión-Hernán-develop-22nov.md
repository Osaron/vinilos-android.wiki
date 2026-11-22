# Validación integrada HU06/HU08/HU09 · Hernán ·22 nov 2026

**Resultado:** sin fallos en los casos ejecutados sobre `f915d34dac51568040675451d891361c5f03df4e`, develop consultado el22 nov 2026. Se probó el APK construido desde ese código, **no el APK publicado de la release v0.4.0-w8**.

## Entorno y trazabilidad

AVD `Vinilos_API_35`, Android 15/API 35, serialemulator-5554, Java 17. Rama local `review/sprint3-integrado-hernan`, actualizada por fast-forward al corte indicado. BackendBackVynils local aislado en127.0.0.1:3001, visto como10.0.2.2:3001 desde el emulador, conPostgreSQL 13 y datos demo. No se alteró elbackend existente delpuerto 3000.

APK debug con URL devalidación3001. SHA256: `71f66340b30d542f2370fb62e87e68530e02706b42ccf579f3331cb47a5108c7`. Imagen backend `vinilos-hu08-validation:local`; ID yreferencia de fuentes locales enMANIFIESTO.json. La imagen preexistente no tiene trazabilidadGit verificada: no se afirma que corresponda exactamente alSHA delcheckoutbackend.

## Verificaciones

| Conjunto | Resultado | Evidencia |
|---|---|---|
| Unitarias JVM |168 ejecutados sin fallos;7omitidos de175registrados|unitarias-resumen.json yregresion.log|
| Lint ycompilación deAPK/app de pruebas |BUILD SUCCESSFUL|regresion.log|
| Regresión conrepositorios controlados |22/22,cero fallos/errores/omitidas|regresion.xml|
| RecorridosconHTTP/BackVynilsreal aislado |3/3,cero fallos/errores/omitidas|backend-real.xml/log|
| Persistencia real |1comentario y1canción nuevos,destinos correctos|SQL yJSONfinales|

Las22 instrumentadas abarcan selector decoleccionista, comentarios, detalle decoleccionista yselección/envío/formulario decanción. Incluyen validación, cancelación, reintento yestados deerror con dobles. No se presentan esos errores como una caída provocada delbackendreal.

## Recorrido real y capturas inspeccionadas

1. **HU06 · identidad ycontenido — correcto.** Buscar«manolo», seleccionarManoloBellon(ID100), abrir detalle ycomprobar nombre, correo, artista favorito ycomentario de datos demo. La captura deldetalle también muestra elcomentario creado enHU09 porque ese test se ejecutó antes. No se depende deese orden para afirmar el contenido demo. Evidencia: `validacion22-hu06-detalle.png`.
2. **HU06 · regreso — correcto.** Volver alcatálogo conserva búsqueda«manolo» yselección. Evidencia: `validacion22-hu06-busqueda-conservada.png`.
3. **HU08 · selección yborrador — correcto.** Desdeálbum100 abrirAgregar canción ycambiar destino al101«Poeta del pueblo». Introducir«HU08 Hernan integrado 22nov», duración3:45; girar horizontal ycomprobar los tresdatos; volver avertical. Evidencia: `validacion22-hu08-borrador-horizontal.png`.
4. **HU08 · guardado — correcto.** El detalle delálbum101 muestra«HU08 Hernan integrado 22nov» y3:45. SQL confirma un único registro conalbumId101. No se agregó alálbum100. Evidencia: `validacion22-hu08-guardado.png`,persistencia-cancion.txt yconteos-y-destinos.txt.
5. **HU09 · validación — correcto.** Elegirálbum101 ycoleccionista100ManoloBellon; publicar vacío muestra errores de comentario ycalificación. Evidencia: `validacion22-hu09-errores.png`.
6. **HU09 · borrador/identidad — correcto.** Completar«HU09 Hernan integrado 22nov» ycalificación4; recrearActivity ycomprobar texto, opción4 eidentidad deManolo. Evidencia: `validacion22-hu09-borrador.png`.
7. **HU09 · publicación — correcto.** Publicar yver elcomentario4/5 enPoeta delpueblo. SQL confirma un único registro conalbumId101 ycollectorId100. El detalle realHU06 delmismo coleccionista también lo muestra. Evidencia: `validacion22-hu09-publicado.png`,persistencia-comentario.txt yJSONfinales.

Todas las capturas anteriores fueron abiertas e inspeccionadas. No se observaron pantallas deerror inesperadas ni pérdida deborrador enestos pasos. La captura horizontalHU08 muestra campos ydestino, no todas lasacciones simultáneamente.

## Alcance y límites

- HU09 usa`InMemoryActiveCollectorStore`reiniciado paraobligar a elegiridentidad porUI; loscatálogos, detalles, guardados yHTTP son reales. No es prueba depersistencia delcoleccionista tras muerte deproceso.
- HU08 comprueba rotación real. HU09 comprueba recreación deActivity; no se equipara a matar elproceso.
- Las3 pruebas reales recorren casospositivos yvalidaciónvacíaHU09. Errores deservicio/reintentos se verificaron conlosdobles de laregresión, no mediantecaída deliberada deBackVynils.
- Cobertura localAPI 35, no unaejecuciónnuevaAPI21/29/34. No se midió desempeño ni se repitieronScanner/TalkBack enesta tarea.
- No certifica todaslasHU ni larelease v0.4.0-w8, queesotro corte. ElAPK devalidación necesita puerto 3001 yno está preparadocomoAPK final deentrega.
- El test`ValidacionIntegradaReal22NovTest.kt`se conserva enlaevidencia yse retiró delcheckout. No hubo cambios al código deproducción niPRnuevo.
- LaAPI/base temporales se detuvieron ysu redse eliminó después deguardar losresultados; elbackendprevio permaneceintacto.

## Checklist

- [x] Fijar corteactual yconservar estadoajeno.
- [x] PrepararAPI/baseaisladas ydatos demo.
- [x] Unitarias/Lint/regresión22casos.
- [x] HU06/HU08/HU09real,7capturasinspeccionadas ySQL/JSON.
- [x] Retirar testtemporal ycerrar recursosaislados.
- [x] Publicar informe ysincronizarpaquetedelEscritorio.
- [ ] Siguiente tarea:TalkBackHU09automático/gestos oexploración sistemática/reconocimiento.

## Capturas de referencia

![HU06 detalle](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/corte-integrado-f915d34-22nov/validacion22-hu06-detalle.png)

![HU06 regreso ybúsqueda](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/corte-integrado-f915d34-22nov/validacion22-hu06-busqueda-conservada.png)

![HU08 borradorhorizontal](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/corte-integrado-f915d34-22nov/validacion22-hu08-borrador-horizontal.png)

![HU08 guardado](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/corte-integrado-f915d34-22nov/validacion22-hu08-guardado.png)

![HU09 errores](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/corte-integrado-f915d34-22nov/validacion22-hu09-errores.png)

![HU09 borrador](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/corte-integrado-f915d34-22nov/validacion22-hu09-borrador.png)

![HU09 publicado](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/corte-integrado-f915d34-22nov/validacion22-hu09-publicado.png)

### Conteo JVM y omisiones

Los XML registran175casos: **168ejecutados sinfallos y7omitidos**. Las omisiones son3de`TrackBackendRealTest`(requieren`BACKVYNILS_URL`)y4de`BandMusicianBackendRealTest`(requieren`HU12_REAL_URL`), configurados como opt-in. No se presentan como aprobados. Las3 pruebas instrumentadas reales deeste informe sí se ejecutaron contraBackVynils aislado; no son las7omitidas. Los22 casos instrumentados con dobles no tuvieron omisiones.
