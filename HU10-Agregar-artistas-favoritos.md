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

## Diseño asociado

Mockups en Figma (flujo **HU10 · Agregar artistas favoritos** del [prototipo navegable](https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-321&starting-point-node-id=101%3A321&show-proto-sidebar=1)):

| Pantalla | Qué muestra |
|---|---|
| [Seleccionar coleccionista](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-2) | Compartida con HU09: el coleccionista elige su perfil antes de agregar favoritos (#80). |
| [Detalle de artista - Favoritos](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-321) | Botón **+ Agregar a favoritos** en el detalle del músico o banda. |
| [Detalle de artista - Favorito agregado](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-401) | Estado "En tus favoritos" con confirmación y enlace a los favoritos. |
| [Detalle de coleccionista - Artistas favoritos](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-477) | Sección **Artistas favoritos** en el detalle del coleccionista (HU06). |

Las pantallas reutilizan los componentes del diseño existente (barra superior, tarjetas, filas y botones).

Consulta el [diseño UX/UI](Diseño-UX-UI) para el prototipo navegable y el flujo completo.
