[← Backlog de producto](Backlog-de-producto) · [Inception](Inception)

**Rol:** Coleccionista

**Historia de usuario:** Como coleccionista quiero agregar tracks a un álbum para actualizar el catálogo.

**Criterios de aceptación definidos por el equipo:**
- El coleccionista debe poder seleccionar el álbum al cual desea asociar un track.
- La aplicación debe permitir ingresar la información necesaria del track.
- Los datos requeridos deben validarse antes de realizar la asociación.
- La aplicación debe enviar la información al backend.
- El usuario debe recibir confirmación cuando el track sea asociado correctamente al álbum.

**Estimación inicial:** 5 SP  
**Sprint:** Sprint 3

## Tareas

| Tarea | HU | Sprint | Responsable | Issue |
|---|---|---|---|---|
| Diseñar interfaz para asociar tracks a un álbum | HU08 | Sprint 3 | @h-gordillog | [#30](https://github.com/Osaron/vinilos-android/issues/30) |
| Implementar selección del álbum | HU08 | Sprint 3 | @h-gordillog | [#31](https://github.com/Osaron/vinilos-android/issues/31) |
| Implementar formulario y validaciones del track | HU08 | Sprint 3 | @h-gordillog | [#32](https://github.com/Osaron/vinilos-android/issues/32) |
| Implementar consumo del servicio para asociar track | HU08 | Sprint 3 | @h-gordillog | [#33](https://github.com/Osaron/vinilos-android/issues/33) |
| Implementar manejo de éxito y error | HU08 | Sprint 3 | @h-gordillog | [#34](https://github.com/Osaron/vinilos-android/issues/34) |
| Implementar pruebas de HU08 | HU08 | Sprint 3 | @h-gordillog | [#35](https://github.com/Osaron/vinilos-android/issues/35) |

## Diseño asociado

![Agregar canción](images/08-agregar-cancion.jpg)

Consulta el [diseño UX/UI](Diseño-UX-UI) para el prototipo navegable y el flujo completo.


## Evidencia del formulario · 14 de noviembre

Hernán implementó el componente de formulario en el [PR #97](https://github.com/Osaron/vinilos-android/pull/97), aprobado por Óscar y fusionado a `develop` (`ee5c545`). La [ejecución de CI 43648100307](https://github.com/Osaron/vinilos-android/actions/runs/43648100307) aprobó build, unitarias, Lint y pruebas instrumentadas en API 21, 29 y 34. El issue [#32](https://github.com/Osaron/vinilos-android/issues/32) continúa abierto hasta comprobar el formulario integrado.

En emulador API 35 se abrió el fragmento directamente durante una prueba Espresso: se verificaron campos obligatorios, duración inválida, conservación del borrador al recrear la actividad y entrega de datos válidos. Las capturas muestran [los errores](images/hu08-formulario-errores-api35.png) y [el borrador tras recreación](images/hu08-formulario-borrador-api35.png). Son evidencia del componente aislado; no acreditan navegación completa, rotación de orientación ni guardado en backend.

Queda integrar la selección e ID de álbum (#31), el servicio (#33) y el envío (#34), acordar el formato de duración y ejecutar pruebas completas de HU08 (#35).
