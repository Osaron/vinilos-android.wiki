[← Backlog de producto](Backlog-de-producto) · [Inception](Inception) · [Sprint 3](Sprint-3)

**Rol:** Coleccionista

**Historia de usuario:** Como coleccionista quiero agregar mis artistas favoritos para que los demás usuarios conozcan mis gustos musicales.

**Tipo:** historia adicional (ampliación del MVP), acordada por el equipo el 14 de noviembre de 2026.

**Criterios de aceptación definidos por el equipo:**
- El coleccionista que usa la app queda identificado antes de agregar favoritos.
- Desde el detalle de un músico o una banda (HU04), el coleccionista puede agregarlo a sus favoritos.
- Si el artista ya es favorito, la pantalla lo indica y no permite agregarlo de nuevo.
- La aplicación envía la asociación al backend una sola vez, aunque se pulse varias veces.
- Al agregarlo, el usuario recibe confirmación y el artista aparece en los favoritos del detalle del coleccionista (HU06).
- Ante un error se informa al usuario y se puede reintentar.
- El Visitante no ve la acción de agregar favoritos.

**Estimación inicial:** 5 SP  
**Sprint:** Sprint 3  
**Responsable:** @Osaron

## Contrato con el backend

`POST /collectors/{collectorId}/musicians/{musicianId}` para un músico y `POST /collectors/{collectorId}/bands/{bandId}` para una banda. `GET /collectors/{collectorId}/performers` lista los favoritos. Si el coleccionista o el artista no existen, BackVynils responde que no los encontró.

## Tareas

Usa el coleccionista activo de [#80](https://github.com/Osaron/vinilos-android/issues/80) (HU09).

| Tarea | HU | Sprint | Responsable | Issue |
|---|---|---|---|---|
| Diseñar interfaz para agregar artistas favoritos | HU10 | Sprint 3 | @Osaron | [#85](https://github.com/Osaron/vinilos-android/issues/85) |
| Implementar consumo del servicio de artistas favoritos | HU10 | Sprint 3 | @Osaron | [#86](https://github.com/Osaron/vinilos-android/issues/86) |
| Implementar acción de agregar favorito en el detalle del artista | HU10 | Sprint 3 | @Osaron | [#87](https://github.com/Osaron/vinilos-android/issues/87) |
| Mostrar favoritos en el detalle del coleccionista | HU10 | Sprint 3 | @Osaron | [#88](https://github.com/Osaron/vinilos-android/issues/88) |
| Implementar manejo de éxito y error | HU10 | Sprint 3 | @Osaron | [#89](https://github.com/Osaron/vinilos-android/issues/89) |
| Implementar pruebas de HU10 | HU10 | Sprint 3 | @Osaron | [#90](https://github.com/Osaron/vinilos-android/issues/90) |

## Estado de implementación

**Implementada e integrada.** Código en `develop` mediante el [PR #119](https://github.com/Osaron/vinilos-android/pull/119) (commit `4575bd2`) y publicado en la [release v0.4.0-w8](https://github.com/Osaron/vinilos-android/releases/tag/v0.4.0-w8). Issues #85–#90 cerrados.

| Parte | PR | Qué quedó |
|---|---|---|
| Servicio de favoritos (#86) | [#98](https://github.com/Osaron/vinilos-android/pull/98), [#99](https://github.com/Osaron/vinilos-android/pull/99) | `FavoriteArtistRepository` y Service Adapter con pruebas MockWebServer; ruta según el tipo de artista. |
| Agregar favorito (#87) | [#113](https://github.com/Osaron/vinilos-android/pull/113) | Botón **+ Agregar a favoritos** en el detalle de músico o banda, a nombre del coleccionista activo de [#80](https://github.com/Osaron/vinilos-android/issues/80). Sin coleccionista abre el selector y agrega al elegirlo. **Cambiar coleccionista** vuelve a consultar sus favoritos. |
| Favoritos en el detalle del coleccionista (#88) | [#113](https://github.com/Osaron/vinilos-android/pull/113) | **Ver mis favoritos** abre el detalle del coleccionista (HU06) con el artista agregado. |
| Éxito y error (#89) | [#113](https://github.com/Osaron/vinilos-android/pull/113) | Si ya es favorito se indica (**✓ En tus favoritos**) y no se ofrece agregarlo: BackVynils no impide duplicados, así que la app consulta antes. Un solo envío a la vez. Errores 404 y 5xx con reintento; sin red consulta los favoritos y, si el artista ya está, lo da por agregado. Estados en texto, sin `Toast` (API 21). |
| Pruebas (#90) | [#113](https://github.com/Osaron/vinilos-android/pull/113) | 14 pruebas unitarias de `FavoriteArtistViewModel` y los escenarios Espresso de abajo. |

### Escenarios E2E

| Escenario | Qué comprueba |
|---|---|
| ESC-32 a ESC-35 | Selección del coleccionista activo, compartida con [HU09](HU09-Comentar-un-álbum#escenarios-e2e). |
| ESC-41 | Agrega la banda a los favoritos del coleccionista activo y no permite duplicarla. |
| ESC-42 | Sin coleccionista, **+ Agregar a favoritos** lo pide y agrega a su nombre. |
| ESC-43 | Si ya es favorito del coleccionista activo, se indica y no se ofrece agregarlo. |
| ESC-44 | Un error del servidor se explica y se puede reintentar. |
| ESC-45 | **Ver mis favoritos** abre el detalle del coleccionista con el artista agregado. |

**Resultados.** En la [CI de la integración del PR #119](https://github.com/Osaron/vinilos-android/actions/runs/44660121745), `FavoriteArtistTest` pasó 5/5 en API 21, 29 y 34, sin fallos ni omisiones ([reportes por API](Integración-Sprint-3-HU09-HU10-HU12)). La [CI de la release v0.4.0-w8 (PR #127)](https://github.com/Osaron/vinilos-android/actions/runs/44919003898) volvió a correr la suite instrumentada completa sin fallos (86 pruebas en API 21 y 88 en API 29 y 34). Las pruebas usan dobles en memoria.

**Criterios abiertos.** La app no tiene selector de rol, así que no distingue al Visitante: la acción está disponible para cualquier usuario, que debe elegir coleccionista antes de agregar. Quedan pendientes el recorrido con BackVynils sobre el APK de la release v0.4.0-w8 y la revisión de accesibilidad (TalkBack y Accessibility Scanner) de HU10.

## Diseño asociado

Mockups en Figma (**Flow 8** del [prototipo navegable](https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-321&starting-point-node-id=101%3A321&show-proto-sidebar=1)):

| Pantalla | Qué muestra |
|---|---|
| [Seleccionar coleccionista](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-2) | Compartida con HU09: el coleccionista elige su perfil antes de agregar favoritos (#80). |
| [Detalle de artista - Favoritos](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-321) | Botón **+ Agregar a favoritos** en el detalle del músico o banda. |
| [Detalle de artista - Favorito agregado](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-401) | Estado "En tus favoritos" con confirmación y enlace a los favoritos. |
| [Detalle de coleccionista - Artistas favoritos](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-477) | Sección **Artistas favoritos** en el detalle del coleccionista (HU06). |

Las pantallas reutilizan los componentes del diseño existente (barra superior, tarjetas, filas y botones).

Consulta el [diseño UX/UI](Diseño-UX-UI) para el prototipo navegable y el flujo completo.
