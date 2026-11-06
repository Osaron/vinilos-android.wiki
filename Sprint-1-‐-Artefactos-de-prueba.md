# Sprint 1 – Artefactos de prueba

Inventario de pruebas del Sprint 1 (HU01 y HU02), según la [Sprint 1 ‐ Estrategia de pruebas](Sprint-1-%E2%80%90-Estrategia-de-pruebas). Se actualiza durante el sprint. Los resultados de ejecución se registran al cierre (1 de noviembre de 2026).

**Estados:** *Implementado* = el código de la prueba está en develop · *Pendiente* = diseñado, falta implementarlo o ejecutarlo · *Ejecutado* = corrido y con resultado registrado.

**Tipos de prueba E2E (agregado el 28 oct 2026):**
- **Repositorio controlado:** la app usa un repositorio de prueba que fija los datos y los tiempos de respuesta de cada escenario. Se ejecutan en la integración continua en API 21, 29 y 34.
- **Backend real:** la app usa su repositorio real contra BackVynils, y el resultado esperado se obtiene consultando directamente la API REST. Se ejecutan en local con el backend encendido; en la integración continua quedan omitidas (no hay backend).

## 1. Inventario de escenarios E2E

### HU01 · Consultar catálogo de álbumes

| ID | Tipo | Given (dado) | When (cuando) | Then (entonces) | Herramienta / prueba | Estado |
|---|---|---|---|---|---|---|
| ESC-01 | E2E automatizada | El backend devuelve álbumes | El visitante abre la app | Ve el catálogo con nombre y artista de cada álbum | Espresso · AlbumCatalogTest.muestraBuscaYEntregaElIdSeleccionado | Ejecutado ✅ API 21, 29 y 34 |
| ESC-02 | E2E automatizada (negativa) | El catálogo tiene álbumes | Busca un texto que no coincide | Ve el mensaje de "sin resultados" | Espresso · AlbumCatalogTest.muestraBuscaYEntregaElIdSeleccionado | Ejecutado ✅ API 21, 29 y 34 |
| ESC-03 | E2E automatizada | El catálogo tiene álbumes | Toca un álbum | La app entrega el id del álbum seleccionado para abrir su detalle | Espresso · AlbumCatalogTest.muestraBuscaYEntregaElIdSeleccionado | Ejecutado ✅ API 21, 29 y 34 |
| ESC-04 | E2E automatizada | El catálogo se está mostrando | Se recrea la actividad (p. ej., al rotar) | El catálogo se sigue mostrando | Espresso · AlbumCatalogTest.muestraBuscaYEntregaElIdSeleccionado | Ejecutado ✅ API 21, 29 y 34 |
| ESC-05 | E2E automatizada (negativa) | El backend no tiene álbumes | El visitante abre la app | Ve el mensaje de catálogo vacío | Espresso · AlbumCatalogTest.muestraCatalogoVacio | Ejecutado ✅ API 21, 29 y 34 |
| ESC-06 | E2E automatizada (negativa) | La primera consulta falla por red | Toca "Reintentar" | El catálogo carga correctamente | Espresso · AlbumCatalogTest.permiteReintentarDespuesDeError | Ejecutado ✅ API 21, 29 y 34 |
| ESC-07 | E2E manual | BackVynils corre localmente con datos | Se abre el APK en el emulador | Los álbumes coinciden con la respuesta de GET /albums y las carátulas cargan | Sesión manual · automatizada el 28 oct con Espresso · BackVynilsRealE2ETest.esc07_elCatalogoCoincideConElBackend (contador y álbumes contra GET /albums) | Ejecutado ✅ API 34 local contra BackVynils (4 álbumes); carátulas verificadas en la app |
| ESC-14 | E2E automatizada | El catálogo todavía no ha respondido | El visitante abre la app | Solo se ve el indicador de carga; al llegar la respuesta aparecen los álbumes | Espresso · AlbumEstadosYNavegacionTest.esc14_muestraCargandoMientrasLlegaElCatalogo | Ejecutado ✅ API 21, 29 y 34 ([PR #47](https://github.com/Osaron/vinilos-android/pull/47)) |
| ESC-15 | E2E automatizada | El catálogo tiene varios álbumes | Busca por artista sin tildes ni mayúsculas ("ruben", "CAFE") | Solo se ven los álbumes de ese artista y el contador lo refleja | Espresso · AlbumEstadosYNavegacionTest.esc15_buscaPorArtistaSinTildesNiMayusculas | Ejecutado ✅ API 21, 29 y 34 ([PR #47](https://github.com/Osaron/vinilos-android/pull/47)) |
| ESC-17 | E2E automatizada | Hay una búsqueda activa | Abre un álbum y vuelve con Atrás | El catálogo conserva el texto de búsqueda y el filtro | Espresso · AlbumEstadosYNavegacionTest.esc17_alVolverDelDetalleSeConservaLaBusqueda | Ejecutado ✅ API 21, 29 y 34 ([PR #47](https://github.com/Osaron/vinilos-android/pull/47)) |
| ESC-21 | E2E automatizada (regresión de BUG-01) | Un álbum no tiene intérpretes | Se muestra en el catálogo y se abre su detalle | La tarjeta y el detalle muestran "Artista no disponible" | Espresso · AlbumEstadosYNavegacionTest.esc21_albumSinInterpretesMuestraArtistaNoDisponible | Ejecutado ✅ API 21, 29 y 34 ([PR #47](https://github.com/Osaron/vinilos-android/pull/47)) |

### HU02 · Consultar detalle de un álbum

| ID | Tipo | Given (dado) | When (cuando) | Then (entonces) | Herramienta / prueba | Estado |
|---|---|---|---|---|---|---|
| ESC-08 | E2E automatizada | El catálogo muestra álbumes | Toca un álbum | Se abre el detalle con nombre, carátula, artistas, género, fecha de lanzamiento, sello y descripción | Espresso · AlbumDetailTest.muestraTodaLaInformacionDelAlbum | Ejecutado ✅ API 21, 29 y 34 (PR #41) |
| ESC-09 | E2E automatizada | Se abre el detalle de un álbum con tracks | Se carga la vista | Se listan los tracks con nombre y duración | Espresso · AlbumDetailTest.navegaAlDetalleCorrectoYRegresaAlCatalogo | Ejecutado ✅ API 21, 29 y 34 |
| ESC-10 | E2E automatizada (negativa) | Se abre el detalle de un álbum sin tracks | Se carga la vista | Se informa que el álbum no tiene tracks, sin errores | Espresso · AlbumDetailTest.informaCuandoElAlbumNoTieneTracks | Ejecutado ✅ API 21, 29 y 34 (PR #41) |
| ESC-11 | E2E automatizada | El visitante está en el detalle | Navega hacia atrás | Vuelve al catálogo | Espresso · AlbumDetailTest.navegaAlDetalleCorrectoYRegresaAlCatalogo | Ejecutado ✅ API 21, 29 y 34 |
| ESC-12 | E2E automatizada (negativa) | Falla la consulta del detalle | Abre el detalle | Ve un mensaje de error con opción de reintentar | Espresso · AlbumDetailTest.muestraErrorYPermiteReintentar | Ejecutado ✅ API 21, 29 y 34 (PR #41) |
| ESC-13 | E2E manual | BackVynils corre localmente con datos | Abre el detalle de varios álbumes | La información coincide con GET /albums/{id} | Sesión manual · automatizada el 28 oct con Espresso · BackVynilsRealE2ETest.esc13_elDetalleDeCadaAlbumCoincideConElBackend (nombre, artistas, fecha, género, sello, descripción y canciones de cada álbum contra GET /albums/{id}, y Atrás al catálogo) | Ejecutado ✅ API 34 local contra BackVynils (4 álbumes) |
| ESC-16 | E2E automatizada | El catálogo tiene varios álbumes | Toca el tercer álbum | Se abre el detalle de ese álbum y se consulta su id | Espresso · AlbumEstadosYNavegacionTest.esc16_abreElDetalleDelAlbumCorrectoEntreVarios | Ejecutado ✅ API 21, 29 y 34 ([PR #47](https://github.com/Osaron/vinilos-android/pull/47)) |
| ESC-18 | E2E automatizada | El visitante está en el detalle | Rota el dispositivo | El detalle se conserva sin volver a consultar el backend | Espresso · AlbumEstadosYNavegacionTest.esc18_elDetalleSeConservaAlRotar | Ejecutado ✅ API 21, 29 y 34 ([PR #47](https://github.com/Osaron/vinilos-android/pull/47)) |
| ESC-19 | E2E automatizada | El detalle todavía no ha respondido | Abre un álbum | Solo se ve el indicador de carga; al llegar la respuesta aparece la información | Espresso · AlbumEstadosYNavegacionTest.esc19_muestraCargandoMientrasLlegaElDetalle | Ejecutado ✅ API 21, 29 y 34 ([PR #47](https://github.com/Osaron/vinilos-android/pull/47)) |
| ESC-20 | E2E automatizada (negativa) | Falló la consulta del detalle | Navega hacia atrás desde el error | Vuelve al catálogo | Espresso · AlbumEstadosYNavegacionTest.esc20_desdeElErrorDelDetalleAtrasRegresaAlCatalogo | Ejecutado ✅ API 21, 29 y 34 ([PR #47](https://github.com/Osaron/vinilos-android/pull/47)) |

> Las pruebas Espresso usan un repositorio controlado para fijar los datos de cada escenario. Las validaciones contra el backend real se cubren con las sesiones manuales (ESC-07 y ESC-13).

> **Actualización 28 oct 2026:** ESC-07 y ESC-13 quedaron automatizados contra BackVynils real en la clase BackVynilsRealE2ETest. ESC-14 a ESC-21 y esa suite se integran con el [PR #47](https://github.com/Osaron/vinilos-android/pull/47).

## 2. Pruebas unitarias y de integración

| HU | Nivel | Prueba | Qué valida | Estado |
|---|---|---|---|---|
| HU01 | Unidad | [AlbumCatalogViewModelTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/test/java/co/edu/uniandes/vinilos/AlbumCatalogViewModelTest.kt) | Carga del catálogo y búsqueda por artista sin distinguir acentos; reintento sin duplicar solicitudes; catálogo vacío sin convertirse en error | Implementado |
| HU01 | Integración (API) | [AlbumServiceAdapterTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/test/java/co/edu/uniandes/vinilos/AlbumServiceAdapterTest.kt) | Transformación de la respuesta de GET /albums; descarte de registros sin id; propagación de errores HTTP | Implementado |
| HU02 | Unidad | [AlbumDetailViewModelTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/test/java/co/edu/uniandes/vinilos/AlbumDetailViewModelTest.kt) | Carga del detalle del álbum seleccionado; error y reintento | Ejecutado ✅ |
| HU02 | Integración (API) | [AlbumServiceAdapterTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/test/java/co/edu/uniandes/vinilos/AlbumServiceAdapterTest.kt) | Consulta GET /albums/{id} y transformación de tracks; rechazo de un detalle cuyo id no corresponde al solicitado | Ejecutado ✅ |

Pruebas Espresso: [AlbumCatalogTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/androidTest/java/co/edu/uniandes/vinilos/AlbumCatalogTest.kt) (3) y [AlbumDetailTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/androidTest/java/co/edu/uniandes/vinilos/AlbumDetailTest.kt) (4).

Pruebas Espresso agregadas en el [PR #47](https://github.com/Osaron/vinilos-android/pull/47): AlbumEstadosYNavegacionTest (8, repositorio controlado) y BackVynilsRealE2ETest (2, backend real).

Resultado de las pruebas unitarias y de integración en local (28 oct 2026, emulador Pixel 6 API 34): 10 de 10 en verde.

Resultado de las pruebas unitarias y de integración en CI: 10 de 10 en verde.

## 3. Ejecución

### Validación de la release W4

La ejecución [41266010789](https://github.com/Osaron/vinilos-android/actions/runs/41266010789) corresponde al PR #48, rama release/0.1.0-sprint1, head 4e1d578. Iniciada el 31 de octubre (Colombia). Compilación, unitarias, lint, APK y suites en API 29 y API 34 aprobados. API 21 continúa en ejecución; última salida revisada: 11 de 17 casos completados, sin fallos reportados hasta ese punto. No se declara aprobada la matriz completa. El artefacto vinilos-debug fue generado por el job build para head 4e1d578; no es todavía una release final sobre main. El código de app y pruebas coincide exactamente con develop 700475e; las diferencias adicionales son documentales. Los resultados históricos siguientes conservan su fecha y versión.


| Versión de Android | Emulador | Fecha | Resultado | Evidencia |
|---|---|---|---|---|
| API 21 (5.0 Lollipop) | Emulador x86_64 en GitHub Actions (Android 5.0.2) | 25 oct 2026 | ✅ 7/7 Espresso (100 %) | [run 40244620879](https://github.com/Osaron/vinilos-android/actions/runs/40244620879) · artefacto android-test-reports-api-21 |
| API 29 (10) | Emulador x86_64 en GitHub Actions | 25 oct 2026 | ✅ 7/7 Espresso (100 %) | [run 40244620879](https://github.com/Osaron/vinilos-android/actions/runs/40244620879) · artefacto android-test-reports-api-29 |
| API 34 (14) | Emulador x86_64 Google APIs en GitHub Actions | 25 oct 2026 | ✅ 7/7 Espresso (100 %) | [run 40244620879](https://github.com/Osaron/vinilos-android/actions/runs/40244620879) · artefacto android-test-reports-api-34 |
| API 21 (5.0 Lollipop) | Emulador x86_64 en GitHub Actions (Android 5.0.2) | 28 oct 2026 | ✅ 15/15 Espresso (100 %) · 2 omitidas (backend real) | [run 40771012330](https://github.com/Osaron/vinilos-android/actions/runs/40771012330) · artefacto android-test-reports-api-21 |
| API 29 (10) | Emulador x86_64 en GitHub Actions | 28 oct 2026 | ✅ 15/15 Espresso (100 %) · 2 omitidas | [run 40771012330](https://github.com/Osaron/vinilos-android/actions/runs/40771012330) · artefacto android-test-reports-api-29 |
| API 34 (14) | Emulador x86_64 Google APIs en GitHub Actions | 28 oct 2026 | ✅ 15/15 Espresso (100 %) · 2 omitidas | [run 40771012330](https://github.com/Osaron/vinilos-android/actions/runs/40771012330) · artefacto android-test-reports-api-34 |
| API 34 (14) | Emulador Pixel 6 local | 28 oct 2026 | ✅ 15/15 Espresso · 2 omitidas · 10/10 unitarias | Ejecución local |

**Backend real (BackVynils):**

| Versión de Android | Dispositivo | Backend | Fecha | Resultado |
|---|---|---|---|---|
| API 34 (14) | Emulador Pixel 6 local | BackVynils local en Docker, datos de sql/data.sql (4 álbumes) | 28 oct 2026 | ✅ 2/2 (ESC-07 y ESC-13) |

**Incidencias de ejecución:**
- **Bloqueo de ESC-19 en API 21** ([run 40765983025](https://github.com/Osaron/vinilos-android/actions/runs/40765983025)): Espresso esperaba indefinidamente después de abrir el detalle, porque el indicador de carga seguía animado en Android 5. Era un problema de la prueba, no de la app: el escenario ahora abre el álbum sin esa espera y pasa en las tres versiones.
- **Fallo del emulador API 34 en GitHub Actions** ([run 40759199543](https://github.com/Osaron/vinilos-android/actions/runs/40759199543)): todas las pruebas fallaron porque la ventana del emulador no tenía foco (RootViewWithoutFocusException). Las mismas pruebas pasaron en API 21 y 29 en ese run, en API 34 en los runs siguientes y en el emulador local.

**Cómo ejecutar:**
- Unitarias e integración: ./gradlew testDebugUnitTest
- Espresso (con un emulador abierto): ./gradlew connectedDebugAndroidTest
- En CI, el job connectedAndroidTest ejecuta la suite en emuladores API 21, 29 y 34 en cada PR.
- Reportes: app/build/reports/
- Antes de Espresso, desactivar las animaciones del emulador: adb shell settings put global window_animation_scale 0.0, transition_animation_scale 0.0 y animator_duration_scale 0.0.
- Espresso contra BackVynils real (con el backend encendido y con datos): ./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.backendReal=true -Pandroid.testInstrumentationRunnerArguments.class=co.edu.uniandes.vinilos.BackVynilsRealE2ETest
- La integración continua también se ejecuta en cada push a ramas feature/.

## 4. Reportes de defectos
Los defectos se registran como **issues con la etiqueta bug**, indicando HU, escenario (ESC-xx), pasos para reproducirlo, resultado esperado y obtenido, versión de Android y evidencia.

| Issue | Escenario | Descripción | Estado |
|---|---|---|---|
| [PR #40](https://github.com/Osaron/vinilos-android/pull/40) | ESC-11 | En Android 5 (API 21), Atrás no regresaba del detalle al catálogo: el buscador tomaba el foco al iniciar y el teclado abierto consumía la primera pulsación. Detectado por la ejecución en emulador API 21 ([run 40238884480](https://github.com/Osaron/vinilos-android/actions/runs/40238884480)). | Corregido ✅ (stateHidden y cierre del teclado al abrir el detalle) |
| [#46 · BUG-01](https://github.com/Osaron/vinilos-android/issues/46) | ESC-01 · ESC-21 | Cuando un álbum no tiene intérpretes, la tarjeta del catálogo muestra el género en lugar del artista, mientras el detalle muestra "Artista no disponible". Detectado en la revisión del código y confirmado contra BackVynils local con un álbum creado sin intérpretes. | Corregido ✅ con el [PR #47](https://github.com/Osaron/vinilos-android/pull/47), fusionado en develop el 28 oct 2026; issue cerrado. ESC-21 queda como prueba de regresión. |

[[← Volver a Sprint 1|Sprint 1]]
