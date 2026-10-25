# Sprint 1 – Artefactos de prueba

Inventario de pruebas del Sprint 1 (HU01 y HU02), según la [Sprint 1 ‐ Estrategia de pruebas](Sprint-1-%E2%80%90-Estrategia-de-pruebas). Se actualiza durante el sprint. Los resultados de ejecución se registran al cierre (1 de noviembre de 2026).

**Estados:** *Implementado* = el código de la prueba está en develop · *Pendiente* = diseñado, falta implementarlo o ejecutarlo · *Ejecutado* = corrido y con resultado registrado.

## 1. Inventario de escenarios E2E

### HU01 · Consultar catálogo de álbumes

| ID | Tipo | Given (dado) | When (cuando) | Then (entonces) | Herramienta / prueba | Estado |
|---|---|---|---|---|---|---|
| ESC-01 | E2E automatizada | El backend devuelve álbumes | El visitante abre la app | Ve el catálogo con nombre y artista de cada álbum | Espresso · AlbumCatalogTest.muestraBuscaYEntregaElIdSeleccionado | Implementado |
| ESC-02 | E2E automatizada (negativa) | El catálogo tiene álbumes | Busca un texto que no coincide | Ve el mensaje de "sin resultados" | Espresso · AlbumCatalogTest.muestraBuscaYEntregaElIdSeleccionado | Implementado |
| ESC-03 | E2E automatizada | El catálogo tiene álbumes | Toca un álbum | La app entrega el id del álbum seleccionado para abrir su detalle | Espresso · AlbumCatalogTest.muestraBuscaYEntregaElIdSeleccionado | Implementado |
| ESC-04 | E2E automatizada | El catálogo se está mostrando | Se recrea la actividad (p. ej., al rotar) | El catálogo se sigue mostrando | Espresso · AlbumCatalogTest.muestraBuscaYEntregaElIdSeleccionado | Implementado |
| ESC-05 | E2E automatizada (negativa) | El backend no tiene álbumes | El visitante abre la app | Ve el mensaje de catálogo vacío | Espresso · AlbumCatalogTest.muestraCatalogoVacio | Implementado |
| ESC-06 | E2E automatizada (negativa) | La primera consulta falla por red | Toca "Reintentar" | El catálogo carga correctamente | Espresso · AlbumCatalogTest.permiteReintentarDespuesDeError | Implementado |
| ESC-07 | E2E manual | BackVynils corre localmente con datos | Se abre el APK en el emulador | Los álbumes coinciden con la respuesta de GET /albums y las carátulas cargan | Sesión manual | Pendiente |

### HU02 · Consultar detalle de un álbum

| ID | Tipo | Given (dado) | When (cuando) | Then (entonces) | Herramienta / prueba | Estado |
|---|---|---|---|---|---|---|
| ESC-08 | E2E automatizada | El catálogo muestra álbumes | Toca un álbum | Se abre el detalle con nombre, carátula, artistas, género, fecha de lanzamiento, sello y descripción | Espresso | Pendiente |
| ESC-09 | E2E automatizada | Se abre el detalle de un álbum con tracks | Se carga la vista | Se listan los tracks con nombre y duración | Espresso | Pendiente |
| ESC-10 | E2E automatizada (negativa) | Se abre el detalle de un álbum sin tracks | Se carga la vista | Se informa que el álbum no tiene tracks, sin errores | Espresso | Pendiente |
| ESC-11 | E2E automatizada | El visitante está en el detalle | Navega hacia atrás | Vuelve al catálogo | Espresso | Pendiente |
| ESC-12 | E2E automatizada (negativa) | Falla la consulta del detalle | Abre el detalle | Ve un mensaje de error con opción de reintentar | Espresso | Pendiente |
| ESC-13 | E2E manual | BackVynils corre localmente con datos | Abre el detalle de varios álbumes | La información coincide con GET /albums/{id} | Sesión manual | Pendiente |

> Las pruebas Espresso usan un repositorio controlado para fijar los datos de cada escenario. Las validaciones contra el backend real se cubren con las sesiones manuales (ESC-07 y ESC-13).

## 2. Pruebas unitarias y de integración

| HU | Nivel | Prueba | Qué valida | Estado |
|---|---|---|---|---|
| HU01 | Unidad | [AlbumCatalogViewModelTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/test/java/co/edu/uniandes/vinilos/AlbumCatalogViewModelTest.kt) | Carga del catálogo y búsqueda por artista sin distinguir acentos; reintento sin duplicar solicitudes; catálogo vacío sin convertirse en error | Implementado |
| HU01 | Integración (API) | [AlbumServiceAdapterTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/test/java/co/edu/uniandes/vinilos/AlbumServiceAdapterTest.kt) | Transformación de la respuesta de GET /albums; descarte de registros sin id; propagación de errores HTTP | Implementado |
| HU02 | Unidad e integración (API) | Pendiente de crear | Estados del detalle y respuesta de GET /albums/{id} | Pendiente |

Pruebas Espresso: [AlbumCatalogTest](https://github.com/Osaron/vinilos-android/blob/develop/app/src/androidTest/java/co/edu/uniandes/vinilos/AlbumCatalogTest.kt).

## 3. Ejecución

| Versión de Android | Emulador | Fecha | Resultado | Evidencia |
|---|---|---|---|---|
| API 21 (5.0 Lollipop) | Por definir | — | Pendiente | — |
| API 29 (10) | Por definir | — | Pendiente | — |
| API 34 (14) | Por definir | — | Pendiente | — |

**Cómo ejecutar:**
- Unitarias e integración: ./gradlew testDebugUnitTest
- Espresso (con un emulador abierto): ./gradlew connectedDebugAndroidTest
- Reportes: app/build/reports/

## 4. Reportes de defectos
Los defectos se registran como **issues con la etiqueta bug**, indicando HU, escenario (ESC-xx), pasos para reproducirlo, resultado esperado y obtenido, versión de Android y evidencia.

| Issue | Escenario | Descripción | Estado |
|---|---|---|---|
| — | — | Aún no hay defectos reportados | — |

[[← Volver a Sprint 1|Sprint 1]]
