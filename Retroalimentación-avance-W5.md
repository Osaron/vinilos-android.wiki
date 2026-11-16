# Seguimiento a la retroalimentación del avance W5

> **Release oficial actual:** [v0.3.1-w6-dispatchers](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6-dispatchers) · [descargar APK](https://github.com/Osaron/vinilos-android/releases/download/v0.3.1-w6-dispatchers/vinilos-v0.3.1-w6-dispatchers-debug.apk). Código `main` `8d9294d`: HU08 y PR #107. SHA-256 `437386f1851691ee8a6cfc41957dde0254b745a5a1b74ed4f93fc53bf7f46755`. La versión interna continúa en 0.3.1 (4).

> **Actualización de release:** [v0.3.1-w6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6) fue la release anterior en `main` `984b3fd` e incluye el envío de HU08 mediante [PR #105](https://github.com/Osaron/vinilos-android/pull/105). [Descargar APK](https://github.com/Osaron/vinilos-android/releases/download/v0.3.1-w6/vinilos-v0.3.1-w6-debug.apk) · [CI aprobada API 21/29/34](https://github.com/Osaron/vinilos-android/actions/runs/43782097855). Las referencias a v0.3.0-w6 abajo describen el corte anterior.

> **Aclaración posterior:** según Hernán, el profesor indicó usar emuladores y no hay mediciones físicas. Las referencias anteriores al entorno físico de Firebase están pendientes de conciliación con el equipo.

La evaluación del avance de la iteración 2 calificó 47/100. Esta página relaciona observaciones con evidencia disponible y pendientes al 15 de noviembre; contar con un enlace no garantiza una calificación futura.

| Observación W5 | Evidencia y estado | Acción pendiente |
|---|---|---|
| Reuniones: se reconoció una de dos. | [[Actas de reunión]] contiene actas y actualizaciones de evidencia. | Comprobar que las dos reuniones exigidas tengan fecha, participantes y evidencia accesible para el evaluador. |
| Estimación y velocidad: faltaron reflexión y gráfica. | [[Estimación y velocidad de la Iteración 1]] documenta los puntos planificados y entregados, gráfica y reflexión. | Verificar enlace y coherencia con el tablero antes de entregar. |
| Diagramas y coherencia con el código: faltó evidencia para cinco HU y el diagrama de componentes parecía de clases. | [[Diseño arquitectónico|Sprint 2 ‐ Diseño arquitectónico]] contiene diagramas diferenciados y acumulativos y una tabla de relaciones con el código. | Revisar que el corte final y las historias representadas coincidan con lo entregado. |
| Microoptimizaciones: no se evidenciaron ni detallaron. | [Revisión Lint](https://github.com/Osaron/vinilos-android/blob/develop/docs/lint-sprint2.md). Los cambios documentados allí incluyen accesibilidad y configuración; no demuestran por sí solos una mejora de rendimiento. | [[Ver detalle de cambios y mediciones|Microoptimizaciones Sprint 2]]. No atribuir ganancias que no se hayan medido. |
| Memoria y ANR: se pidió evidencia de buenas prácticas y se observó ausencia de dispatchers. | [Issue #52](https://github.com/Osaron/vinilos-android/issues/52) reúne la investigación; [PR #104](https://github.com/Osaron/vinilos-android/pull/104) integró mover el mapeo de las respuestas de detalle de artista y coleccionista a `Dispatchers.Default`. Tiene pruebas locales y CI aprobada; el diagnóstico de mapeo está en la página de perfilamiento. | Revisar el alcance medido del PR. El cambio solo cubre esos dos flujos; no acredita una mejora cuantificada ni descarta problemas en toda la aplicación. |
| Perfilamiento y resultados: faltaron informe y análisis. | [[Artefactos de prueba|Sprint 2 ‐ Artefactos de prueba]] registra línea base y medición final del equipo en Firebase Test Lab; [[Actas de reunión]] enlaza adicionalmente las mediciones de Hernán en emulador. | Revisar interpretación y vincular cada resultado con su versión, condiciones y limitaciones. La ejecución final reporta 52 aprobadas y 5 omitidas por dispositivo; las omitidas no son aprobadas. |
| Espresso: el evaluador reportó que la aplicación no compilaba. | [CI del PR #103](https://github.com/Osaron/vinilos-android/actions/runs/43726805076) pasó compilación y pruebas en API 21, 29 y 34. La validación de HU08 integrada y sus capturas están en [[Actas de reunión]]. | Comprobar que la versión y el APK que se entreguen contienen realmente el código validado; descargar, instalar y ejecutar el artefacto final y verificar instrucciones de compilación. |
| Estrategia de pruebas: se sugirió un cronograma. | [[Estrategia de pruebas|Sprint 2 ‐ Estrategia de pruebas]] incluye Gantt y enlaces a resultados. | Confirmar que los enlaces funcionen para quien evalúa. |

## Lista de cierre

- [x] PR #104 aprobado, CI aprobada e integrado en `develop`.
- [x] Corte oficial verificado: [v0.3.0-w6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.0-w6) apunta a `0c5952a`; HU08 completa fue integrada después en `develop`.
- [ ] Descargar e instalar el APK definitivo y ejecutar el flujo integrado, con capturas y versión verificable.
- [ ] Completar la evidencia de optimizaciones y las aclaraciones de memoria/ANR que sigan pendientes.
- [ ] Verificar actas, enlaces, acceso de evaluación y concordancia de código, diagramas y resultados.
- [ ] Confirmar con el equipo las instrucciones y el estado de entrega en Coursera. La última comprobación mostró la entrega W6 sin enviar; no se ha presentado desde esta sesión.
