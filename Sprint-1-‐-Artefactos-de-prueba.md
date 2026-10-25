# Sprint 1 – Artefactos de prueba

Inventario de pruebas del Sprint 1 (HU01 y HU02), según la [Sprint 1 ‐ Estrategia de pruebas](Sprint-1-%E2%80%90-Estrategia-de-pruebas). Se actualiza durante el sprint. Los resultados de ejecución se registran al cierre (1 de noviembre de 2026).

**Estados:** *Implementado* = el código de la prueba está en develop · *Pendiente* = diseñado, falta implementarlo o ejecutarlo · *Ejecutado* = corrido y con resultado registrado.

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
| ESC-07 | E2E manual | BackVynils corre localmente con datos | Se abre el APK en el emulador | Los álbumes coinciden con la respuesta de GET /albums y las carátulas cargan | Sesión manual | Pendiente |

### HU02 · Consultar detalle de un álbum

| ID | Tipo | Given (dado) | When (cuando) | Then (entonces) | Herramienta / prueba | Estado |
|---|---|---|---|---|---|---|
| ESC-08 | E2E automatizada | El catálogo muestra álbumes | Toca un álbum | Se abre el detalle con nombre, carátula, artistas, género, fecha de lanzamiento, sello y descripción | Espresso · AlbumDetailTest.muestraTodaLaInformacionDelAlbum | Ejecutado ✅ API 21, 29 y 34 (PR #41) |
| ESC-09 | E2E automatizada | Se abre el detalle de un álbum con tracks | Se carga la vista | Se listan los tracks con nombre y duración | Espresso · AlbumDetailTest.navegaAlDetalleCorrectoYRegresaAlCatalogo | Ejecutado ✅ API 21, 29 y 34 |
| ESC-10 | E2E automatizada (negativa) | Se abre el detalle de un álbum sin tracks | Se carga la vista | Se informa que el álbum no tiene tracks, sin errores | Espresso · AlbumDetailTest.informaCuandoElAlbumNoTieneTracks | Ejecutado ✅ API 21, 29 y 34 (PR #41) |
| ESC-11 | E2E automatizada | El visitante está en el detalle | Navega hacia atrás | Vuelve al catálogo | Espresso · AlbumDetailTest.navegaAlDetalleCorrectoYRegresaAlCatalogo | Ejecutado ✅ API 21, 29 y 34 |
| ESC-12 | E2E automatizada (negativa) | Falla la consulta del detalle | Abre el detalle | Ve un mensaje de error con opción de reintentar | Espresso · AlbumDetailTest.muestraErrorYPermiteReintentar | Ejecutado ✅ API 21, 29 y 34 (PR #41) |
| ESC-13 | E2E manual | BackVynils corre localmente con datos | Abre el detalle de varios álbumes | La información coincide con GET /albums/{id} | Sesión manual | Pendiente |

> Las pruebas Espresso usan un repositorio controlado para fijar los datos de cada escenario. Las validaciones contra el backend real se cubren con las sesiones manuales (ESC-07 y ESC-13).

## 2. Pruebas unitarias y de integración

| HU | Nivel | Prueba | Qué valida | Estado |
|---|---|---|---|---|
| HU01 | Unidad | [AlbumCatalogViewModelTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/test/java/co/edu/uniandes/vinilos/AlbumCatalogViewModelTest.kt) | Carga del catálogo y búsqueda por artista sin distinguir acentos; reintento sin duplicar solicitudes; catálogo vacío sin convertirse en error | Implementado |
| HU01 | Integración (API) | [AlbumServiceAdapterTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/test/java/co/edu/uniandes/vinilos/AlbumServiceAdapterTest.kt) | Transformación de la respuesta de GET /albums; descarte de registros sin id; propagación de errores HTTP | Implementado |
| HU02 | Unidad | [AlbumDetailViewModelTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/test/java/co/edu/uniandes/vinilos/AlbumDetailViewModelTest.kt) | Carga del detalle del álbum seleccionado; error y reintento | Ejecutado ✅ |
| HU02 | Integración (API) | [AlbumServiceAdapterTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/test/java/co/edu/uniandes/vinilos/AlbumServiceAdapterTest.kt) | Consulta GET /albums/{id} y transformación de tracks; rechazo de un detalle cuyo id no corresponde al solicitado | Ejecutado ✅ |

Pruebas Espresso: [AlbumCatalogTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/androidTest/java/co/edu/uniandes/vinilos/AlbumCatalogTest.kt) (3) y [AlbumDetailTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/androidTest/java/co/edu/uniandes/vinilos/AlbumDetailTest.kt) (4).

Resultado de las pruebas unitarias y de integración en CI: 10 de 10 en verde.

## 3. Ejecución

| Versión de Android | Emulador | Fecha | Resultado | Evidencia |
|---|---|---|---|---|
| API 21 (5.0 Lollipop) | Emulador x86_64 en GitHub Actions (Android 5.0.2) | 25 oct 2026 | ✅ 7/7 Espresso (100 %) | [run 40244620879](https://github.com/Osaron/vinilos-android/actions/runs/40244620879) · artefacto android-test-reports-api-21 |
| API 29 (10) | Emulador x86_64 en GitHub Actions | 25 oct 2026 | ✅ 7/7 Espresso (100 %) | [run 40244620879](https://github.com/Osaron/vinilos-android/actions/runs/40244620879) · artefacto android-test-reports-api-29 |
| API 34 (14) | Emulador x86_64 Google APIs en GitHub Actions | 25 oct 2026 | ✅ 7/7 Espresso (100 %) | [run 40244620879](https://github.com/Osaron/vinilos-android/actions/runs/40244620879) · artefacto android-test-reports-api-34 |

**Cómo ejecutar:**
- Unitarias e integración: ./gradlew testDebugUnitTest
- Espresso (con un emulador abierto): ./gradlew connectedDebugAndroidTest
- En CI, el job connectedAndroidTest ejecuta la suite en emuladores API 21, 29 y 34 en cada PR.
- Reportes: app/build/reports/

## 4. Reportes de defectos
Los defectos se registran como **issues con la etiqueta bug**, indicando HU, escenario (ESC-xx), pasos para reproducirlo, resultado esperado y obtenido, versión de Android y evidencia.

| Issue | Escenario | Descripción | Estado |
|---|---|---|---|
| [PR #40](https://github.com/Osaron/vinilos-android/pull/40) | ESC-11 | En Android 5 (API 21), Atrás no regresaba del detalle al catálogo: el buscador tomaba el foco al iniciar y el teclado abierto consumía la primera pulsación. Detectado por la ejecución en emulador API 21 ([run 40238884480](https://github.com/Osaron/vinilos-android/actions/runs/40238884480)). | Corregido ✅ (stateHidden y cierre del teclado al abrir el detalle) |

[[← Volver a Sprint 1|Sprint 1]]
