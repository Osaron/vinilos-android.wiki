
# Inception (Sprint 0) – Semanas 1 y 2

**Objetivos:** (i) planear los sprints de desarrollo y (ii) tener una versión inicial del diseño UX/UI de la app.

## 1. Equipo y trabajo en equipo

- Franja de reunión obligatoria de los lunes y reglas de trabajo: ver [[Reglas de trabajo y contrato|Reglas de trabajo y contrato]].
- Evidencia de las reuniones: ver [[Actas de reunión|Actas de reunión]].

## 2. Backlog de producto

Para el MVP se seleccionaron 8 historias de usuario del listado proporcionado para Vinilos. La estimación se realiza utilizando Story Points (SP) y será validada por el equipo mediante Planning Poker.

| Id | Historia de usuario | Rol | Puntos | Sprint |
|---|---|---|---:|---|
| HU01 | Consultar catálogo de álbumes | Visitante | 3 | Sprint 1 |
| HU02 | Consultar la información detallada de un álbum | Visitante | 3 | Sprint 1 |
| HU03 | Consultar el listado de artistas | Visitante | 3 | Sprint 2 |
| HU04 | Consultar la información detallada de un artista | Visitante | 3 | Sprint 2 |
| HU05 | Consultar listado de coleccionistas | Visitante | 3 | Sprint 3 |
| HU06 | Consultar la información detallada de un coleccionista | Visitante | 3 | Sprint 3 |
| HU07 | Crear un álbum | Coleccionista | 5 | Sprint 2 |
| HU08 | Asociar tracks con un álbum | Coleccionista | 5 | Sprint 3 |

> **Nota de estimación:** los Story Points corresponden a una estimación inicial del equipo y serán validados mediante Planning Poker. La distribución propuesta permite completar 5 HU acumuladas al finalizar el Sprint 2 y las 8 HU del MVP al finalizar el Sprint 3.

### Detalle de cada historia de usuario

#### HU01 – Consultar catálogo de álbumes

**Historia de usuario:** Como usuario visitante quiero navegar el catálogo de los álbumes para escoger los que más me interesan.

**Criterios de aceptación definidos por el equipo:**
- La aplicación debe consultar el catálogo de álbumes disponible en el backend.
- El usuario debe poder visualizar el listado de álbumes.
- Cada elemento debe presentar información suficiente para identificar el álbum.
- El usuario debe poder seleccionar un álbum para acceder a su detalle.

**Estimación inicial:** 3 SP  
**Sprint:** Sprint 1

#### HU02 – Consultar la información detallada de un álbum

**Historia de usuario:** Como usuario visitante quiero ver el detalle de un álbum para ampliar la información sobre él.

**Criterios de aceptación definidos por el equipo:**
- El usuario debe poder seleccionar un álbum desde el catálogo.
- La aplicación debe consultar la información correspondiente al álbum seleccionado.
- La información obtenida debe presentarse en una vista de detalle.
- Debe existir navegación entre el catálogo y el detalle del álbum.

**Estimación inicial:** 3 SP  
**Sprint:** Sprint 1

#### HU03 – Consultar el listado de artistas

**Historia de usuario:** Como usuario visitante quiero ver el listado de artistas para escoger lo que más me interesan.

**Criterios de aceptación definidos por el equipo:**
- La aplicación debe consultar el listado de artistas disponible en el backend.
- El usuario debe poder visualizar los artistas disponibles.
- Cada elemento debe permitir identificar al artista.
- El usuario debe poder seleccionar un artista para consultar su detalle.

**Estimación inicial:** 3 SP  
**Sprint:** Sprint 2

#### HU04 – Consultar la información detallada de un artista

**Historia de usuario:** Como usuario visitante quiero ver el detalle de un artista para ampliar la información sobre él.

**Criterios de aceptación definidos por el equipo:**
- El usuario debe poder seleccionar un artista desde el listado.
- La aplicación debe consultar la información del artista seleccionado.
- La información obtenida debe presentarse en una vista de detalle.
- Debe existir navegación entre el listado de artistas y su detalle.

**Estimación inicial:** 3 SP  
**Sprint:** Sprint 2

#### HU05 – Consultar listado de coleccionistas

**Historia de usuario:** Como usuario visitante quiero consultar el listado de coleccionistas para seleccionar el que más me interese.

**Criterios de aceptación definidos por el equipo:**
- La aplicación debe consultar el listado de coleccionistas disponible en el backend.
- El usuario debe poder visualizar los coleccionistas disponibles.
- Cada elemento debe permitir identificar al coleccionista.
- El usuario debe poder seleccionar un coleccionista para consultar su detalle.

**Estimación inicial:** 3 SP  
**Sprint:** Sprint 3

#### HU06 – Consultar la información detallada de coleccionista

**Historia de usuario:** Como usuario visitante quiero ver el detalle de un coleccionista para conocer sus gustos musicales.

**Criterios de aceptación definidos por el equipo:**
- El usuario debe poder seleccionar un coleccionista desde el listado.
- La aplicación debe consultar la información correspondiente al coleccionista seleccionado.
- La información obtenida debe presentarse en una vista de detalle.
- Debe existir navegación entre el listado de coleccionistas y su detalle.

**Estimación inicial:** 3 SP  
**Sprint:** Sprint 3

#### HU07 – Crear un álbum

**Historia de usuario:** Como coleccionista quiero agregar un álbum al listado.

**Criterios de aceptación definidos por el equipo:**
- El coleccionista debe disponer de una interfaz para ingresar la información requerida para crear un álbum.
- La aplicación debe validar los datos requeridos antes de realizar el registro.
- La aplicación debe enviar la información al backend.
- El usuario debe recibir confirmación cuando el álbum sea creado exitosamente.
- Ante un error, la aplicación debe informar al usuario.

**Estimación inicial:** 5 SP  
**Sprint:** Sprint 2

#### HU08 – Asociar tracks con un álbum

**Historia de usuario:** Como coleccionista quiero agregar tracks a un álbum para actualizar el catálogo.

**Criterios de aceptación definidos por el equipo:**
- El coleccionista debe poder seleccionar el álbum al cual desea asociar un track.
- La aplicación debe permitir ingresar la información necesaria del track.
- Los datos requeridos deben validarse antes de realizar la asociación.
- La aplicación debe enviar la información al backend.
- El usuario debe recibir confirmación cuando el track sea asociado correctamente al álbum.

**Estimación inicial:** 5 SP  
**Sprint:** Sprint 3

## 3. Listado de tareas

Las historias de usuario fueron descompuestas en tareas que cubren diseño, implementación, integración y pruebas. Los 35 Issues fueron creados en GitHub y asignados a los integrantes del equipo.

| Tarea | HU | Sprint | Responsable | Issue |
|---|---|---|---|---|
| Diseñar interfaz del catálogo de álbumes | HU01 | Sprint 1 | @Tibisaytarazona | [#1](https://github.com/Osaron/vinilos-android/issues/1) |
| Implementar consumo del servicio de álbumes | HU01 | Sprint 1 | @Tibisaytarazona | [#2](https://github.com/Osaron/vinilos-android/issues/2) |
| Implementar visualización del catálogo de álbumes | HU01 | Sprint 1 | @Tibisaytarazona | [#3](https://github.com/Osaron/vinilos-android/issues/3) |
| Implementar pruebas de HU01 | HU01 | Sprint 1 | @Tibisaytarazona | [#4](https://github.com/Osaron/vinilos-android/issues/4) |
| Diseñar interfaz del detalle de álbum | HU02 | Sprint 1 | @h-gordillog | [#5](https://github.com/Osaron/vinilos-android/issues/5) |
| Implementar consulta del detalle de álbum | HU02 | Sprint 1 | @h-gordillog | [#6](https://github.com/Osaron/vinilos-android/issues/6) |
| Implementar navegación catálogo → detalle | HU02 | Sprint 1 | @h-gordillog | [#7](https://github.com/Osaron/vinilos-android/issues/7) |
| Implementar pruebas de HU02 | HU02 | Sprint 1 | @h-gordillog | [#8](https://github.com/Osaron/vinilos-android/issues/8) |
| Diseñar interfaz del listado de artistas | HU03 | Sprint 2 | @Osaron | [#9](https://github.com/Osaron/vinilos-android/issues/9) |
| Implementar consumo del servicio de artistas | HU03 | Sprint 2 | @Osaron | [#10](https://github.com/Osaron/vinilos-android/issues/10) |
| Implementar visualización del listado de artistas | HU03 | Sprint 2 | @Osaron | [#11](https://github.com/Osaron/vinilos-android/issues/11) |
| Implementar pruebas de HU03 | HU03 | Sprint 2 | @Osaron | [#12](https://github.com/Osaron/vinilos-android/issues/12) |
| Diseñar interfaz del detalle de artista | HU04 | Sprint 2 | @gandaraco | [#13](https://github.com/Osaron/vinilos-android/issues/13) |
| Implementar consulta del detalle de artista | HU04 | Sprint 2 | @gandaraco | [#14](https://github.com/Osaron/vinilos-android/issues/14) |
| Implementar navegación listado → detalle de artista | HU04 | Sprint 2 | @gandaraco | [#15](https://github.com/Osaron/vinilos-android/issues/15) |
| Implementar pruebas de HU04 | HU04 | Sprint 2 | @gandaraco | [#16](https://github.com/Osaron/vinilos-android/issues/16) |
| Diseñar formulario de creación de álbum | HU07 | Sprint 2 | @Tibisaytarazona | [#17](https://github.com/Osaron/vinilos-android/issues/17) |
| Implementar validaciones del formulario de álbum | HU07 | Sprint 2 | @Tibisaytarazona | [#18](https://github.com/Osaron/vinilos-android/issues/18) |
| Implementar consumo del servicio para crear álbum | HU07 | Sprint 2 | @Tibisaytarazona | [#19](https://github.com/Osaron/vinilos-android/issues/19) |
| Implementar manejo de éxito y error de creación | HU07 | Sprint 2 | @Tibisaytarazona | [#20](https://github.com/Osaron/vinilos-android/issues/20) |
| Implementar pruebas de HU07 | HU07 | Sprint 2 | @Tibisaytarazona | [#21](https://github.com/Osaron/vinilos-android/issues/21) |
| Diseñar interfaz del listado de coleccionistas | HU05 | Sprint 3 | @Osaron | [#22](https://github.com/Osaron/vinilos-android/issues/22) |
| Implementar consumo del servicio de coleccionistas | HU05 | Sprint 3 | @Osaron | [#23](https://github.com/Osaron/vinilos-android/issues/23) |
| Implementar visualización del listado de coleccionistas | HU05 | Sprint 3 | @Osaron | [#24](https://github.com/Osaron/vinilos-android/issues/24) |
| Implementar pruebas de HU05 | HU05 | Sprint 3 | @Osaron | [#25](https://github.com/Osaron/vinilos-android/issues/25) |
| Diseñar interfaz del detalle de coleccionista | HU06 | Sprint 3 | @gandaraco | [#26](https://github.com/Osaron/vinilos-android/issues/26) |
| Implementar consulta del detalle de coleccionista | HU06 | Sprint 3 | @gandaraco | [#27](https://github.com/Osaron/vinilos-android/issues/27) |
| Implementar navegación listado → detalle de coleccionista | HU06 | Sprint 3 | @gandaraco | [#28](https://github.com/Osaron/vinilos-android/issues/28) |
| Implementar pruebas de HU06 | HU06 | Sprint 3 | @gandaraco | [#29](https://github.com/Osaron/vinilos-android/issues/29) |
| Diseñar interfaz para asociar tracks a un álbum | HU08 | Sprint 3 | @h-gordillog | [#30](https://github.com/Osaron/vinilos-android/issues/30) |
| Implementar selección del álbum | HU08 | Sprint 3 | @h-gordillog | [#31](https://github.com/Osaron/vinilos-android/issues/31) |
| Implementar formulario y validaciones del track | HU08 | Sprint 3 | @h-gordillog | [#32](https://github.com/Osaron/vinilos-android/issues/32) |
| Implementar consumo del servicio para asociar track | HU08 | Sprint 3 | @h-gordillog | [#33](https://github.com/Osaron/vinilos-android/issues/33) |
| Implementar manejo de éxito y error | HU08 | Sprint 3 | @h-gordillog | [#34](https://github.com/Osaron/vinilos-android/issues/34) |
| Implementar pruebas de HU08 | HU08 | Sprint 3 | @h-gordillog | [#35](https://github.com/Osaron/vinilos-android/issues/35) |

> Los 35 Issues están creados en GitHub, asignados a los cuatro integrantes y asociados a sus respectivos sprints.

## 4. Plan por sprint

La distribución busca entregar funcionalidades de forma incremental, cumpliendo la restricción de contar con al menos 5 historias de usuario acumuladas al finalizar el Sprint 2 y las 8 historias del MVP al finalizar el Sprint 3.

| Sprint | Historias de usuario | Cantidad | SP estimados |
|---|---|---:|---:|
| Sprint 1 | HU01 – Consultar catálogo de álbumes; HU02 – Consultar información detallada de un álbum | 2 | 6 |
| Sprint 2 | HU03 – Consultar listado de artistas; HU04 – Consultar información detallada de un artista; HU07 – Crear un álbum | 3 | 11 |
| Sprint 3 | HU05 – Consultar listado de coleccionistas; HU06 – Consultar información detallada de un coleccionista; HU08 – Asociar tracks con un álbum | 3 | 11 |

### Justificación de la distribución

El **Sprint 1** establece el flujo base de consulta catálogo → detalle y permite validar tempranamente la integración de la aplicación Android con el backend.

El **Sprint 2** reutiliza el patrón de consulta listado → detalle para artistas e incorpora la primera funcionalidad de escritura mediante la creación de álbumes. Al finalizar este sprint se tendrán 5 historias de usuario acumuladas.

El **Sprint 3** completa las funcionalidades de consulta de coleccionistas e incorpora la asociación de tracks a álbumes. Al finalizar este sprint se completan las 8 historias de usuario seleccionadas para el MVP.

## 5. Diseño UX/UI

Wireframe de media fidelidad en escala de grises (Material Design 3), con las 8 pantallas del MVP y navegación conectada (bottom navigation con las secciones Álbumes / Artistas / Coleccionistas, y transiciones listado → detalle y formularios).

- **Prototipo navegable (Figma, modo presentación):** https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=2-5381&scaling=min-zoom&content-scaling=fixed&page-id=0%3A1&starting-point-node-id=2%3A5381
- **Archivo de diseño (Figma):** https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI

### Pantallas, componentes gráficos y transiciones que soportan las 8 HU

| HU | Pantalla | Captura |
|---|---|---|
| HU01 | Álbumes (catálogo) | ![Álbumes](images/01-albumes.jpg) |
| HU02 | Detalle de álbum | ![Detalle de álbum](images/02-detalle-album.jpg) |
| HU03 | Artistas (listado) | ![Artistas](images/03-artistas.jpg) |
| HU04 | Detalle de artista | ![Detalle de artista](images/04-detalle-artista.jpg) |
| HU05 | Coleccionistas (listado) | ![Coleccionistas](images/05-coleccionistas.jpg) |
| HU06 | Detalle de coleccionista | ![Detalle de coleccionista](images/06-detalle-coleccionista.jpg) |
| HU07 | Crear álbum (formulario) | ![Crear álbum](images/07-crear-album.jpg) |
| HU08 | Agregar canción (formulario) | ![Agregar canción](images/08-agregar-cancion.jpg) |

### Navegación

- Menú inferior (bottom navigation) con 3 pestañas — Álbumes, Artistas, Coleccionistas — presente en las pantallas de listado, con transiciones conectadas entre sí.
- Cada listado navega a su pantalla de detalle (tarjeta/fila → detalle) y el detalle regresa al listado con el botón "atrás".
- Desde Álbumes, el botón flotante (+) abre el formulario **Crear álbum**; al guardar, regresa al catálogo.
- Desde Detalle de álbum, "+ Agregar canción" abre el formulario **Agregar canción**; al guardar, regresa al detalle del álbum.

## 6. Retrospectiva

Ver [[Retrospectiva del Inception|Inception ‐ Retrospectiva]].
