[← Backlog de producto](Backlog-de-producto) · [Inception](Inception) · [Sprint 3](Sprint-3)

**Rol:** Coleccionista

**Historia de usuario:** Como coleccionista quiero agregar músicos a una banda para actualizar su información.

**Tipo:** historia adicional (ampliación del MVP), acordada por el equipo el 14 de noviembre de 2026.

**Criterios de aceptación definidos por el equipo:**
- Desde el detalle de una banda (HU04), el coleccionista puede agregar un músico existente.
- La aplicación permite elegir el músico de la lista de músicos y no ofrece los que ya pertenecen a la banda.
- La aplicación envía la asociación al backend una sola vez, aunque se pulse varias veces.
- Al guardar, el usuario recibe confirmación y el músico aparece en el detalle de la banda.
- Ante un error se informa al usuario y se puede reintentar; cancelar no envía nada.
- El Visitante no ve la acción de agregar músicos.

**Estimación inicial:** 3 SP  
**Sprint:** Sprint 3  
**Responsable:** @Tibisaytarazona

## Contrato con el backend

`POST /bands/{bandId}/musicians/{musicianId}` asocia un músico existente a una banda. El detalle de la banda (`GET /bands/{bandId}`) refleja sus músicos.

## Tareas

| Tarea | HU | Sprint | Responsable | Issue |
|---|---|---|---|---|
| Diseñar interfaz para agregar músicos a una banda | HU12 | Sprint 3 | @Tibisaytarazona | [#91](https://github.com/Osaron/vinilos-android/issues/91) |
| Implementar consumo del servicio para agregar un músico a una banda | HU12 | Sprint 3 | @Tibisaytarazona | [#92](https://github.com/Osaron/vinilos-android/issues/92) |
| Implementar selección del músico | HU12 | Sprint 3 | @Tibisaytarazona | [#93](https://github.com/Osaron/vinilos-android/issues/93) |
| Implementar manejo de éxito y error | HU12 | Sprint 3 | @Tibisaytarazona | [#94](https://github.com/Osaron/vinilos-android/issues/94) |
| Implementar pruebas de HU12 | HU12 | Sprint 3 | @Tibisaytarazona | [#95](https://github.com/Osaron/vinilos-android/issues/95) |

## Diseño asociado

Mockup pendiente: se agrega al [archivo de Figma](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI) y al prototipo navegable.

Consulta el [diseño UX/UI](Diseño-UX-UI) para el prototipo navegable y el flujo completo.
