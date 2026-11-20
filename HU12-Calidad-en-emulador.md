# HU12 — Accesibilidad, exploración y desempeño en emulador

**Fecha:** 19 de noviembre de 2026 (Colombia). **Responsable:** @Tibisaytarazona.

**Código probado:** `fef25adcb5759bfa1d9d13851a3742928b3d93fb`, [PR #117](https://github.com/Osaron/vinilos-android/pull/117), sobre la integración de HU12 en develop `f7b7843`.

[Ejecución de calidad](https://github.com/Osaron/vinilos-android/actions/runs/44653638660). Emuladores Android API 21 y 34, repositorios de prueba controlados y fuente al 100 % y 130 %. Cada combinación ejecutó ocho casos de HU12: 32 ejecuciones en total. La prueba verifica la escala efectiva en la Activity.

## Accesibilidad comprobada

- La opción de músico tiene una etiqueta que identifica al músico y expone el estado seleccionado.
- Los botones tienen texto y los objetivos táctiles comprobados miden al menos 48 dp de alto.
- El mensaje de estado declara una región de accesibilidad `polite`.
- Se aplicaron escalas de fuente 1.0 y 1.3 y se conservan capturas. El caso de nombre largo comprueba que no hay elipsis; la inspección visual comprueba los ejemplos capturados.

Estas comprobaciones son automáticas y visuales sobre los datos indicados. No acreditan anuncios escuchados, orden de foco ni activación de controles con TalkBack. El [recorrido posterior con TalkBack](HU12-TalkBack-en-emulador) sí registra foco, gestos y textos enviados al sintetizador en API 29; la escucha humana de audio no se realizó.

## Exploración sistemática mediante casos automatizados

| Caso | Resultado observado |
|---|---|
| Visitante | Acción de agregar músico oculta; sin envío. |
| Selección, recreación y guardado | Conserva selección, guarda una vez, refresca integrantes y excluye al músico ya agregado. |
| Regresar desde selector | No envía la asociación. |
| Error recuperable y reintento | Informa el error, conserva selección y guarda al reintentar. |
| Cancelar diálogo | Conserva selección sin enviar. |
| Etiquetas, tamaño táctil y fuente | Aserciones de accesibilidad aprobadas con escala efectiva verificada. |
| Nombre largo y ausencia de selección | Confirmar deshabilitado inicialmente; nombre sin elipsis; regreso sin envío. |
| Diez ciclos de apertura y regreso | Diez recorridos completados y cero asociaciones enviadas. |

La ejecución cubre estos casos definidos. No representa una sesión manual ni una prueba aleatoria de toda la aplicación.

## Mediciones de desempeño

Se mide desde el inicio de la acción de abrir hasta la comprobación del músico visible con Espresso. El tiempo incluye interacción y sincronización del instrumento. Se registra PSS del proceso antes y después de diez ciclos sin forzar recolección de basura. Los repositorios son controlados y no realizan peticiones de asociación durante la medición.

| API | Escala | Casos | Mediana apertura (ms) | Máximo (ms) | PSS inicial (MiB) | PSS final (MiB) |
|---|---|---|---|---|---|---|
| 21 | 1.0 | 8/8 | 300 | 318 | 41.6 | 42.9 |
| 21 | 1.3 | 8/8 | 299 | 334 | 42.2 | 43.5 |
| 34 | 1.0 | 8/8 | 349 | 364 | 81.3 | 83.3 |
| 34 | 1.3 | 8/8 | 347 | 354 | 81.4 | 83.3 |

![Diez ciclos de apertura del selector](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/tiempos-selector.png)

Es un diagnóstico de una corrida por combinación. Las diferencias de PSS no demuestran por sí solas una fuga ni su ausencia. Los resultados dependen del emulador y del runner y no establecen un umbral de aceptación de producción. Se midieron tiempo y PSS; no se presenta un perfil de CPU ni una captura de Android Studio Profiler.

## Capturas y reportes

### API 21 · fuente 1.0

![HU12 API 21, fuente 1.0](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-21/font-1.0/hu12-selector-accesibilidad-api-21-font-1_0.png)

[Resultado de los ocho casos](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-21/font-1.0/instrumentation.txt) · [Mediciones](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-21/font-1.0/mediciones.log) · [Diez tiempos y PSS](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-21/font-1.0/performance.txt)

### API 21 · fuente 1.3

![HU12 API 21, fuente 1.3](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-21/font-1.3/hu12-nombre-largo-api-21-font-1_3.png)

[Resultado de los ocho casos](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-21/font-1.3/instrumentation.txt) · [Mediciones](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-21/font-1.3/mediciones.log) · [Diez tiempos y PSS](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-21/font-1.3/performance.txt)

### API 34 · fuente 1.0

![HU12 API 34, fuente 1.0](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-34/font-1.0/hu12-selector-accesibilidad-api-34-font-1_0.png)

[Resultado de los ocho casos](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-34/font-1.0/instrumentation.txt) · [Mediciones](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-34/font-1.0/mediciones.log) · [Diez tiempos y PSS](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-34/font-1.0/performance.txt)

### API 34 · fuente 1.3

![HU12 API 34, fuente 1.3](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-34/font-1.3/hu12-nombre-largo-api-34-font-1_3.png)

[Resultado de los ocho casos](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-34/font-1.3/instrumentation.txt) · [Mediciones](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-34/font-1.3/mediciones.log) · [Diez tiempos y PSS](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-calidad/api-34/font-1.3/performance.txt)

## Incidencias del procedimiento y corrección

La primera ejecución falló al escribir capturas en un directorio externo no disponible en API 21. Se cambió al almacenamiento interno de la app y se exportó la evidencia con `run-as`. Después se detectó que API 21 conservaba escala 1.0 pese a solicitar 1.3; el procedimiento ahora reinicia ese emulador y exige que la Activity confirme la escala solicitada. La corrida final usa esas correcciones.

[Artefactos del Sprint 3](Sprint-3-‐-Artefactos-de-prueba) · [Historia HU12](HU12-Agregar-músicos-a-una-banda)
