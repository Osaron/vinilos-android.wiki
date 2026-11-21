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

Mockups en Figma (**Flow 9** del [prototipo navegable](https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-582&starting-point-node-id=101%3A582&show-proto-sidebar=1)):

| Pantalla | Qué muestra |
|---|---|
| [Detalle de banda - Integrantes](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-582) | Sección **Integrantes** del detalle de la banda con la acción **+ Agregar músico**. |
| [Agregar músico a banda](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=101-682) | Banda como contexto, selección del músico (solo los que aún no pertenecen a la banda) y botón **Agregar músico**. |

Las pantallas reutilizan los componentes del diseño existente (barra superior, tarjetas, campos y botones).

Consulta el [diseño UX/UI](Diseño-UX-UI) para el prototipo navegable y el flujo completo.

## Avance y validación del 19 de noviembre de 2026

- [Servicio y contrato, PR #114](https://github.com/Osaron/vinilos-android/pull/114). El adaptador confirma el ID de banda y músico y permite consultar los integrantes.
- [Recorrido integrado, PR #115](https://github.com/Osaron/vinilos-android/pull/115). Incluye la dependencia de selección de Coleccionista del PR #111. Permite elegir un músico disponible, conservar la selección al recrear, confirmar el guardado y actualizar los integrantes. El diálogo informa el cambio de asociación si el músico pertenece a otra banda.
- [CI del corte b573a94](https://github.com/Osaron/vinilos-android/actions/runs/44532503578) aprobado. Build y emuladores API 21, 29 y 34 pasaron. BandMusicianFlowTest comprueba acción oculta al Visitante, rotación con guardado y refresco, exclusión posterior del integrante y cancelación sin envío.
- [Prueba contra BackVynils real](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-backend-real.xml), 19 de noviembre a las 18:57 (Colombia): 4/4 aprobadas. Se crearon datos nuevos HU12 en el backend local. Se verificaron asociación y consulta HTTP 200, cambio de la banda anterior y HTTP 404 por banda o músico inexistente. Las corridas dc714913 y 00863b94 están registradas en el XML.
- Los PR #114 y #115 fueron integrados en sus ramas de destino. El [PR #116](https://github.com/Osaron/vinilos-android/pull/116) quedó integrado en develop el 19 de noviembre de 2026 a las 20:01 (Colombia), commit `f7b78437d69b516d929ed335864fa6637374461c`. La prueba real verifica el contrato desde la capa de servicio. Los recorridos instrumentados usan repositorios controlados.

## Regresión del último cambio

El commit `eedeb1d` pasó build y cinco escenarios Espresso en cada emulador API 21, 29 y 34, sin fallos ni omisiones. Incluye identificación de la banda, reintento tras error y cancelación de la confirmación. Los reportes y el defecto corregido están en [Artefactos de prueba del Sprint 3](Sprint-3-‐-Artefactos-de-prueba).

## Calidad en emulador

[Reporte de accesibilidad, exploración y desempeño](HU12-Calidad-en-emulador), con evidencia del PR #117, API 21/34 y fuente 100 %/130 %. Incluye comprobaciones automáticas, capturas y mediciones; el [recorrido posterior con TalkBack](HU12-TalkBack-en-emulador) pasó con fuente 100 %/130 %, con observación de recuperación de foco documentada.

## Integración conjunta

El [PR #119](https://github.com/Osaron/vinilos-android/pull/119) quedó integrado en develop `4575bd2`, con comentarios y favoritos. Sus archivos son idénticos al corte probado `0d2043d`. La [regresión conjunta](Integración-Sprint-3-HU09-HU10-HU12) conserva los reportes por suite y API.

## TalkBack

[Recorrido en API 29](HU12-TalkBack-en-emulador) aprobado con fuente 100 % y 130 %, con capturas y registros. Se documenta la mejora de conservar el foco tras seleccionar.

## Conservación del foco

[Corrección y regresión de TalkBack](HU12-Conservar-foco-TalkBack), PR #122: foco retenido al seleccionar y acceso a confirmar con un deslizamiento, validados con fuente 100 % y 130 %. Integrado en develop `5550e8b` mediante PR #122.
