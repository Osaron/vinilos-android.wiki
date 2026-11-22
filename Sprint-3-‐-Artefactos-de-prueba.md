# Sprint 3 – Artefactos de prueba

[Corte 0.4.0 W8, APK y matriz de CI](Corte-de-Vinilos-0.4.0-W8).

| Artefacto | Estado |
|---|---|
| Inventario de pruebas | Matriz del candidato en API 21, 29 y 34. La [matriz de evidencias del MVP](Matriz-de-evidencias-del-MVP-W8) detalla suites, casos y pendientes por tipo de prueba. |
| Scripts / casos de prueba en Espresso | HU12 con cinco escenarios aprobados en API 21, 29 y 34. |
| Pruebas de reconocimiento aleatorias y de exploración sistemática | Hay exploración documentada para HU12. Queda por localizar el reporte de reconocimiento aleatorio y confirmar el alcance global. |
| Revisión de accesibilidad | HU09 con Accessibility Scanner y TalkBack. HU12 con recorrido TalkBack y comprobaciones automáticas. Queda por confirmar la cobertura de los demás flujos. **Actualización 21 nov:** el [análisis de accesibilidad](Sprint-3-‐-Análisis-de-accesibilidad) cubre todas las historias con Accessibility Scanner (16 pantallas y estados, capturas en el repositorio) y una prueba automática en la CI; hallazgos en los issues #131–#136, corregidos en el [PR #129](https://github.com/Osaron/vinilos-android/pull/129). |
| Reportes de defectos | HU12 registra corrección de cierre al confirmar en API 21. |
| Análisis de desempeño | Hay mediciones de [HU04 y HU06](Perfilamiento-HU04-y-HU06-issue-52) y [HU12](HU12-Calidad-en-emulador). Falta consolidar el plan y los resultados por historia. |


## HU12 — validación del 19 de noviembre de 2026

Responsable: @Tibisaytarazona. Commit `eedeb1db14b011ee649b2e708ab31f4f6b504cd8`, [PR #116](https://github.com/Osaron/vinilos-android/pull/116), integrado en develop con commit `f7b78437d69b516d929ed335864fa6637374461c`. Se compararon los árboles de archivos de ese commit y `eedeb1d`: son idénticos. Los reportes enlazados corresponden a la ejecución de `eedeb1d`.

[CI Android aprobado](https://github.com/Osaron/vinilos-android/actions/runs/44647690409). Los reportes descargados confirman cinco escenarios ejecutados por emulador, sin fallos ni omisiones.

| API | Pruebas | Fallos | Omitidas | Duración HU12 | Evidencia |
|---|---|---|---|---|---|
| 21 | 5 | 0 | 0 | 8.028s | [Reporte HTML](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-eedeb1d-api-21.html) |
| 29 | 5 | 0 | 0 | 8.142s | [Reporte HTML](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-eedeb1d-api-29.html) |
| 34 | 5 | 0 | 0 | 8.045s | [Reporte HTML](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-eedeb1d-api-34.html) |

### Casos ejecutados con Espresso

| Caso | Resultado esperado y observado |
|---|---|
| Visitante | La acción de agregar músico permanece oculta. |
| Selección, recreación y guardado | Conserva la selección tras recrear la pantalla, guarda y refresca los integrantes. El músico agregado deja de ofrecerse en el selector. |
| Cancelar el selector | Regresa sin enviar la asociación. |
| Error y reintento | Conserva la selección después del error y permite guardar al reintentar. |
| Cancelar la confirmación | Conserva la selección sin enviar la asociación. |

Los recorridos instrumentados usan repositorios controlados. La prueba contra BackVynils real valida la capa de servicio y tiene [reporte independiente de cuatro casos aprobados](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-backend-real.xml). Incluye asociación con la banda correcta, reasignación desde la banda anterior y respuestas 404 para IDs inexistentes.

### Defecto corregido

En API 21 se observó un cierre al mostrar el Toast de éxito después de guardar. Se sustituyó por una confirmación dentro del detalle de la banda. La corrección pasó la matriz API 21, 29 y 34 en el [corte b573a94](https://github.com/Osaron/vinilos-android/actions/runs/44532503578) y la regresión del commit actual también pasó.

El diseño y la trazabilidad de tareas están en [HU12](HU12-Agregar-músicos-a-una-banda). Estas pruebas no sustituyen la revisión de accesibilidad, exploración y análisis de desempeño del Sprint 3.

[[← Volver a Sprint 3|Sprint 3]]

## Evidencia adicional de calidad HU12

[Accesibilidad, exploración y mediciones en emulador](HU12-Calidad-en-emulador): ocho casos en API 21 y 34, con fuente al 100 % y 130 %, capturas y diez ciclos medidos por combinación. La página delimita la validación automática y el [recorrido posterior con TalkBack](HU12-TalkBack-en-emulador).

## Regresión integrada de las adicionales

[HU09, HU10, HU12 y selector de coleccionista](Integración-Sprint-3-HU09-HU10-HU12): reportes por suite y API del corte 0d2043d y enlaces a validaciones reales con sus versiones.

## HU12 con lector de pantalla activo

[TalkBack API 29, fuente 100 %/130 %](HU12-TalkBack-en-emulador): dos recorridos aprobados, con capturas, foco y textos del sintetizador. Incluye observación de conservación del foco después de seleccionar.

## Validación de Hernán ·20nov

- [Corte integrado4575bd2:22+2 pruebas aprobadas](Corte-integrado-Hernán-20nov).
- [TalkBackHU09: salida real y límites pendientes](HU09-TalkBack-Hernán).
- [Consigna/rúbricaW7-W8 y bloqueo de fechas](Requisitos-Coursera-Sprint-3-verificados).

## Corrección de foco HU12

[Antes/después y evidencia](HU12-Conservar-foco-TalkBack), PR #122, con TalkBack en API 29 y ambas escalas de fuente.

- [ScannerHU09 · Hernán ·21nov](HU09-Accessibility-Scanner-Hernán): descripción duplicada corregida enPR#125; cinco escaneos posteriores sin sugerencias,5/5 regresiónHU09 aprobadas. Integrado en develop mediante PR #125. Los resultados de Scanner corresponden al flujo HU09.
