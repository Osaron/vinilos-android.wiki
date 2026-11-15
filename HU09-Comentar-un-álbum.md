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
