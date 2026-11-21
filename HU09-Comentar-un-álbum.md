[← Backlog de producto](Backlog-de-producto) · [Inception](Inception) · [Sprint 3](Sprint-3)

**Rol:** Coleccionista

**Historia de usuario:** Como coleccionista quiero comentar un álbum para dar a conocer mi opinión.

**Tipo:** historia adicional (ampliación del MVP), acordada por el equipo el 14 de noviembre de 2026.

**Criterios de aceptación definidos por el equipo:**
- Desde el detalle de un álbum (HU02), el coleccionista puede escribir un comentario y darle una calificación.
- El comentario queda asociado al coleccionista que usa la app; nunca a un coleccionista fijo en el código.
- La aplicación valida el texto y la calificación antes de enviar, y muestra mensajes claros por campo.
- La aplicación envía el comentario al backend una sola vez, aunque se pulse varias veces Enviar.
- Al guardar, el usuario recibe confirmación y el comentario aparece en el detalle del álbum correcto.
- Ante un error se informa al usuario, se conserva lo escrito y se puede reintentar; cancelar no envía nada.
- El Visitante no ve la acción de comentar.

**Estimación inicial:** 3 SP  
**Sprint:** Sprint 3  
**Responsable:** @Osaron

## Contrato con el backend

`POST /albums/{albumId}/comments` con `{"description": "...", "rating": 5, "collector": {"id": ID}}`. BackVynils exige `description` y un `rating` numérico entre 0 y 5, y responde 200 con el comentario guardado. `GET /albums/{albumId}/comments` permite verificar lo guardado. Propuesta inicial del equipo en el issue [#37](https://github.com/Osaron/vinilos-android/issues/37).

## Tareas

Historia en el issue [#37](https://github.com/Osaron/vinilos-android/issues/37).

| Tarea | HU | Sprint | Responsable | Issue |
|---|---|---|---|---|
| Diseñar interfaz para comentar un álbum | HU09 | Sprint 3 | @Osaron | [#79](https://github.com/Osaron/vinilos-android/issues/79) |
| Implementar selección del coleccionista activo (compartida con HU10) | HU09 | Sprint 3 | @Osaron | [#80](https://github.com/Osaron/vinilos-android/issues/80) |
| Implementar consumo del servicio para comentar un álbum | HU09 | Sprint 3 | @Osaron | [#81](https://github.com/Osaron/vinilos-android/issues/81) |
| Implementar formulario y validaciones del comentario | HU09 | Sprint 3 | @Osaron | [#82](https://github.com/Osaron/vinilos-android/issues/82) |
| Implementar manejo de éxito y error | HU09 | Sprint 3 | @Osaron | [#83](https://github.com/Osaron/vinilos-android/issues/83) |
| Implementar pruebas de HU09 | HU09 | Sprint 3 | @Osaron | [#84](https://github.com/Osaron/vinilos-android/issues/84) |

## Estado de implementación

**Implementada e integrada.** Código en `develop` mediante el [PR #119](https://github.com/Osaron/vinilos-android/pull/119) (commit `4575bd2`) y publicado en la [release v0.4.0-w8](https://github.com/Osaron/vinilos-android/releases/tag/v0.4.0-w8). Issues #37, #79, #80 y #82–#84 cerrados.

| Parte | PR | Qué quedó |
|---|---|---|
| Selección del coleccionista activo (#80) | [#111](https://github.com/Osaron/vinilos-android/pull/111), ajuste de Hernán en [#118](https://github.com/Osaron/vinilos-android/pull/118) | Pantalla "Selecciona tu coleccionista". La elección persiste; si el coleccionista guardado ya no existe, se olvida y se pide otro. |
| Servicio de comentarios (#81) | [#96](https://github.com/Osaron/vinilos-android/pull/96) | `CommentRepository` y Service Adapter con pruebas MockWebServer. |
| Comentarios en el detalle y formulario (#82, #83) | [#112](https://github.com/Osaron/vinilos-android/pull/112), ajuste de accesibilidad de Hernán en [#125](https://github.com/Osaron/vinilos-android/pull/125) | Sección **Comentarios** en el detalle del álbum y **+ Comentar**. Comentario obligatorio y calificación de 1 a 5, con error por campo. Borrador conservado al rotar. Un solo envío a nombre del coleccionista activo. Errores 400, 404 y 5xx con reintento; sin red, se consultan los comentarios antes de permitir reenviar. |
| Pruebas (#84) | [#111](https://github.com/Osaron/vinilos-android/pull/111), [#112](https://github.com/Osaron/vinilos-android/pull/112) | 16 pruebas unitarias de ViewModel y los escenarios Espresso de abajo. |

### Escenarios E2E

| Escenario | Qué comprueba |
|---|---|
| ESC-32 | Sin coleccionista elegido, elegir uno lo guarda y vuelve a la pantalla que lo pidió. |
| ESC-33 | Muestra el coleccionista actual, conserva la búsqueda al rotar y permite cambiarlo. |
| ESC-34 | Si el listado de coleccionistas falla se informa y se puede reintentar; Atrás no cambia nada. |
| ESC-35 | Un coleccionista guardado que ya no existe en el backend se olvida. |
| ESC-36 | El detalle del álbum muestra sus comentarios o avisa que no tiene. |
| ESC-37 | Sin coleccionista, **+ Comentar** lo pide, abre el formulario y publica a su nombre en el álbum correcto. |
| ESC-38 | Sin texto ni calificación no se envía y se explica cada campo. |
| ESC-39 | Un error del servidor conserva lo escrito y permite reintentar. |
| ESC-40 | El borrador sobrevive a la rotación y **Cancelar** vuelve sin publicar. |

**Resultados.** En la [CI de la integración del PR #119](https://github.com/Osaron/vinilos-android/actions/runs/44660121745), `CommentAlbumTest` pasó 5/5 y `ActiveCollectorSelectionTest` 6/6 en API 21, 29 y 34, sin fallos ni omisiones ([reportes por API](Integración-Sprint-3-HU09-HU10-HU12)). La [CI de la release v0.4.0-w8 (PR #127)](https://github.com/Osaron/vinilos-android/actions/runs/44919003898) volvió a correr la suite instrumentada completa sin fallos (86 pruebas en API 21 y 88 en API 29 y 34). Las pruebas usan dobles en memoria.

**Validación de Hernán.** [Validación independiente](HU09-Validación-de-Hernán), [accesibilidad](HU09-Accesibilidad-Hernán), [TalkBack](HU09-TalkBack-Hernán) y [Accessibility Scanner](HU09-Accessibility-Scanner-Hernán).

**Criterios abiertos.** La app no tiene selector de rol, así que no distingue al Visitante: la acción **+ Comentar** está disponible para cualquier usuario, que debe elegir coleccionista antes de publicar. Queda pendiente registrar el recorrido con BackVynils sobre el APK de la release v0.4.0-w8.

## Diseño asociado

Mockups en Figma (**Flow 7** del [prototipo navegable](https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-2&starting-point-node-id=101%3A2&show-proto-sidebar=1), que empieza en *Seleccionar coleccionista*):

| Pantalla | Qué muestra |
|---|---|
| [Seleccionar coleccionista](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-2) | Compartida con HU10: el coleccionista elige su perfil y sus comentarios quedan a su nombre (#80). |
| [Detalle de álbum - Comentarios](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-93) | Sección **Comentarios** del detalle con la acción **+ Comentar** y los comentarios con su calificación. |
| [Comentar álbum](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-188) | Formulario con el álbum como contexto, comentario, calificación de 1 a 5 y autor. |
| [Comentar álbum - Error](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-256) | Error al publicar: se conservan los datos y se ofrece **Reintentar**. |

Las pantallas reutilizan los componentes del diseño existente (barra superior, tarjetas, campos y botones).

Consulta el [diseño UX/UI](Diseño-UX-UI) para el prototipo navegable y el flujo completo.
