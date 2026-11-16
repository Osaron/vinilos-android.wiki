[← Backlog de producto](Backlog-de-producto) · [Inception](Inception)

> **Release oficial actual:** [v0.3.1-w6-dispatchers](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6-dispatchers) · [descargar APK](https://github.com/Osaron/vinilos-android/releases/download/v0.3.1-w6-dispatchers/vinilos-v0.3.1-w6-dispatchers-debug.apk). Código `main` `8d9294d`: HU08 y PR #107. SHA-256 `437386f1851691ee8a6cfc41957dde0254b745a5a1b74ed4f93fc53bf7f46755`. La versión interna continúa en 0.3.1 (4).

> **Actualización de release:** [v0.3.1-w6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6) fue la release anterior en `main` `984b3fd` e incluye el envío de HU08 mediante [PR #105](https://github.com/Osaron/vinilos-android/pull/105). [Descargar APK](https://github.com/Osaron/vinilos-android/releases/download/v0.3.1-w6/vinilos-v0.3.1-w6-debug.apk) · [CI aprobada API 21/29/34](https://github.com/Osaron/vinilos-android/actions/runs/43782097855). Las referencias a v0.3.0-w6 abajo describen el corte anterior.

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
| Implementar selección del álbum | HU08 | Sprint 3 | @gandaraco | [#31](https://github.com/Osaron/vinilos-android/issues/31) |
| Implementar formulario y validaciones del track | HU08 | Sprint 3 | @h-gordillog | [#32](https://github.com/Osaron/vinilos-android/issues/32) |
| Implementar consumo del servicio para asociar track | HU08 | Sprint 3 | @gandaraco | [#33](https://github.com/Osaron/vinilos-android/issues/33) |
| Implementar manejo de éxito y error | HU08 | Sprint 3 | @h-gordillog | [#34](https://github.com/Osaron/vinilos-android/issues/34) |
| Implementar pruebas de HU08 | HU08 | Sprint 3 | @h-gordillog | [#35](https://github.com/Osaron/vinilos-android/issues/35) |

## Diseño asociado

![Agregar canción](images/08-agregar-cancion.jpg)

Consulta el [diseño UX/UI](Diseño-UX-UI) para el prototipo navegable y el flujo completo.


## Evidencia del formulario · 14 de noviembre

Hernán implementó el componente de formulario en el [PR #97](https://github.com/Osaron/vinilos-android/pull/97), aprobado por Óscar y fusionado a `develop` (`ee5c545`). La [ejecución de CI 43648100307](https://github.com/Osaron/vinilos-android/actions/runs/43648100307) aprobó build, unitarias, Lint y pruebas instrumentadas en API 21, 29 y 34. El issue [#32](https://github.com/Osaron/vinilos-android/issues/32) continúa abierto hasta comprobar el formulario integrado.

En emulador API 35 se abrió el fragmento directamente durante una prueba Espresso: se verificaron campos obligatorios, duración inválida, conservación del borrador al recrear la actividad y entrega de datos válidos. Las capturas muestran [los errores](images/hu08-formulario-errores-api35.png) y [el borrador tras recreación](images/hu08-formulario-borrador-api35.png). Son evidencia del componente aislado; no acreditan navegación completa, rotación de orientación ni guardado en backend.

Queda integrar la selección e ID de álbum (#31), el servicio (#33) y el envío (#34), acordar el formato de duración y ejecutar pruebas completas de HU08 (#35).

## Evidencia de selección de álbum y servicio · 15 de noviembre

Donaldo implementó la selección del álbum ([#31](https://github.com/Osaron/vinilos-android/issues/31)) en el [PR #101](https://github.com/Osaron/vinilos-android/pull/101), integrado a `develop` en `a3c5252`. También implementó el contrato, los DTO, el Service Adapter y el Repository ([#33](https://github.com/Osaron/vinilos-android/issues/33)) en el [PR #100](https://github.com/Osaron/vinilos-android/pull/100), integrado en `8d3b9ee`. Los dos issues están cerrados.

- **Selección (#31):** **Agregar canción** en el detalle del álbum abre la pantalla con ese álbum seleccionado. **Cambiar álbum** muestra *título · artista*, y cancelar conserva la selección anterior. El ID vive en `SavedStateHandle`, así que sobrevive a la rotación y a la muerte del proceso, y los títulos repetidos se distinguen por ID. La pantalla muestra estados de carga, error con reintento, catálogo vacío y álbum inexistente. Con el formulario válido publica `TRACK_READY` con `albumId`, nombre y duración para #34.
- **Servicio (#33):** `POST /albums/{albumId}/tracks` envía una sola solicitud, sin reintentos de OkHttp. Los errores se traducen a `ALBUM_NOT_FOUND` (404), `REJECTED` (400), `SERVER` (5xx), `NETWORK` (resultado incierto: consultar `GET /albums/{id}/tracks` antes de reenviar) e `INVALID_RESPONSE`. El contrato y el doble de prueba para #32, #34 y #35 están en [docs/HU08-servicio.md](https://github.com/Osaron/vinilos-android/blob/develop/docs/HU08-servicio.md).
- **Verificación contra el backend:** solicitudes reales y pruebas en [evidencia/w6-donaldo/hu08-contrato-backend.md](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-donaldo/hu08-contrato-backend.md). El job `tracks-real` del CI repite la prueba contra BackVynils en cada PR que toca el servicio.
- **Release:** incluido en [v0.3.0-w6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.0-w6).

Pendiente: el envío desde la pantalla, sus estados y el refresco del álbum (#34), y las pruebas del recorrido completo con rotación física, cancelación y fallo de red (#35, #54). En v0.3.0-w6, **Guardar canción** valida y deja listo el álbum elegido, pero todavía no envía.


## Validación integrada del formulario · 15 de noviembre

Hernán ejecutó la app `develop` `a15f832` en emulador API 35. Las nueve pruebas de selección, formulario y envío pasaron con dobles; cubren error, reintento, doble pulsación y respuesta perdida. Con BackVynils real y base temporal aislada, un giro real conservó el álbum seleccionado y el borrador; las canciones se guardaron en el álbum 101 y no en el 100. [Informe y condiciones](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-hernan/hu08-integrada/VALIDACION_INTEGRADA.md) · [Rotación](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/images/hu08-integrada-rotacion-api35.png) · [Error simulado](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/images/hu08-integrada-error-simulado-api35.png) · [Guardado real](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/images/hu08-integrada-guardado-backend-api35.png).

El APK probado es un build local; el tag `v0.3.0-w6` publicado antes de #103 no contiene ese envío. Los errores de red se validaron con dobles.
