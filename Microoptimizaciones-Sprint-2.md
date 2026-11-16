# Microoptimizaciones y desempeño · Sprint 2

> **Release oficial actual:** [v0.3.1-w6-dispatchers](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6-dispatchers) · [descargar APK](https://github.com/Osaron/vinilos-android/releases/download/v0.3.1-w6-dispatchers/vinilos-v0.3.1-w6-dispatchers-debug.apk). Código `main` `8d9294d`: HU08 y PR #107. SHA-256 `437386f1851691ee8a6cfc41957dde0254b745a5a1b74ed4f93fc53bf7f46755`. La versión interna continúa en 0.3.1 (4).

> **Actualización de release:** [v0.3.1-w6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6) fue la release anterior en `main` `984b3fd` e incluye el envío de HU08 mediante [PR #105](https://github.com/Osaron/vinilos-android/pull/105). [Descargar APK](https://github.com/Osaron/vinilos-android/releases/download/v0.3.1-w6/vinilos-v0.3.1-w6-debug.apk) · [CI aprobada API 21/29/34](https://github.com/Osaron/vinilos-android/actions/runs/43782097855). Las referencias a v0.3.0-w6 abajo describen el corte anterior.

El comentario de W5 pidió distinguir cambios de código, consumo de memoria y mediciones. Este registro indica qué se cambió y qué se pudo medir; no atribuye una mejora global sin una comparación equivalente.

| Cambio | Código y motivo | Evidencia | Límite |
|---|---|---|---|
| Mapeo de detalles fuera del hilo principal | [PR #104](https://github.com/Osaron/vinilos-android/pull/104) usa `Dispatchers.Default` para transformar respuestas de artista y coleccionista. | En AVD API 35, una carga sintética de 30 respuestas de 5000 álbumes ocupó 27 ms acumulados en el hilo principal al inyectar Main y 0 ms de esos bloques al usar Default. [[Informe y método|Perfilamiento HU04 y HU06 issue 52]]. | Prueba sintética solo del mapeo de artista; no mide mejora visible ni previene por sí sola todos los ANR. PR posterior a la release oficial `v0.3.0-w6`. |
| Conservación de recursos y ciclo de vida | `viewModelScope`, `repeatOnLifecycle`, cancelación al salir del detalle e imágenes asíncronas; revisión en [#52](https://github.com/Osaron/vinilos-android/issues/52). | Pruebas JVM y de navegación; diagnóstico de 100 recorridos con muestra de memoria diferida en AVD API 35. | No se identificó fuga de producción ni se obtuvo una reducción atribuible a un cambio puntual. |
| Ajustes de Lint | [Informe Lint](https://github.com/Osaron/vinilos-android/blob/develop/docs/lint-sprint2.md): `LabelFor` y reglas de copia de datos. | Correcciones de accesibilidad y configuración documentadas. | No se presentan como mejoras de CPU o memoria medidas. Las advertencias `Overdraw` se conservan por compatibilidad API 21. |

**Versión anterior:** [v0.3.0-w6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.0-w6) sobre `main` `0c5952a`. Las mediciones de #52 y el cambio #104 corresponden a `develop` posterior.

[[← Volver a Sprint 2|Sprint 2]]
