# Sprint 2 – Artefactos de prueba

> **Release oficial actual:** [v0.3.1-w6-dispatchers](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6-dispatchers) · [descargar APK](https://github.com/Osaron/vinilos-android/releases/download/v0.3.1-w6-dispatchers/vinilos-v0.3.1-w6-dispatchers-debug.apk). Código `main` `8d9294d`: HU08 y PR #107. SHA-256 `437386f1851691ee8a6cfc41957dde0254b745a5a1b74ed4f93fc53bf7f46755`. La versión interna continúa en 0.3.1 (4).

> **Actualización de release:** [v0.3.1-w6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6) fue la release anterior en `main` `984b3fd` e incluye el envío de HU08 mediante [PR #105](https://github.com/Osaron/vinilos-android/pull/105). [Descargar APK](https://github.com/Osaron/vinilos-android/releases/download/v0.3.1-w6/vinilos-v0.3.1-w6-debug.apk) · [CI aprobada API 21/29/34](https://github.com/Osaron/vinilos-android/actions/runs/43782097855). Las referencias a v0.3.0-w6 abajo describen el corte anterior.

## Evidencia de compilación e instalación de v0.3.1-w6

**Compilación del APK de entrega.** El [job build de GitHub Actions](https://github.com/Osaron/vinilos-android/actions/runs/43782097855/job/133021379912) completó `testDebugUnitTest`, `lintDebug`, `assembleDebug` y `assembleDebugAndroidTest`. El log registra `> Task :app:assembleDebug` y `BUILD SUCCESSFUL in 3m 8s`. El APK se guardó como el [artefacto vinilos-debug](https://github.com/Osaron/vinilos-android/actions/runs/43782097855/artifacts/14189135054). La misma ejecución aprobó las pruebas instrumentadas en API 21, 29 y 34.

**Trazabilidad.** El APK de la [release v0.3.1-w6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6) coincide byte por byte con el artefacto de CI. El árbol Git del commit probado `112d7a3` coincide con el de `main` en `984b3fd`. SHA-256 del APK publicado: `a564dd3fb14ff76d869ff992dafc0913d20d93e3bac5bd20df9c962ab51b5414`.

**Instalación y arranque.** Se descargó el APK de la release y se instaló en un Nexus 5 emulado con Android 5 y API 21. Android reportó `versionName=0.3.1` y `versionCode=4`. El arranque de `MainActivity` devolvió `Status: ok` y la pantalla cargó el catálogo de cinco álbumes con BackVynils local.

![Catálogo de Vinilos abierto con el APK v0.3.1-w6 en el Nexus 5 emulado con API 21](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/images/vinilos-v0.3.1-w6-api21.png)

**Perfilamiento de detalles y corrutinas:** [[Informe de Hernán: HU04 y HU06, issue 52|Perfilamiento HU04 y HU06 issue 52]], con resultados en emulador, metodología y límites.

> **Entorno de ejecución:** las pruebas en dispositivos de esta página se ejecutaron **solo en Firebase Test Lab**; el equipo no usó teléfonos propios. Se usaron tres dispositivos del catálogo de Firebase: **Samsung Galaxy A10 (Android 10, API 29)**, **Motorola moto g54 5G (Android 14, API 34)** y **Google Pixel 8 Pro (Android 15, API 35)**. La línea base (8 nov) y la medición final (15 nov) se hicieron con esos mismos tres.

**Versión publicada:** [release oficial v0.3.0-w6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.0-w6) · [APK](https://github.com/Osaron/vinilos-android/releases/download/v0.3.0-w6/vinilos-v0.3.0-w6-debug.apk). Los resultados de HU08 integrada sobre `develop` `a15f832` y los diagnósticos de #52 sobre `297bcd3` son posteriores a ese APK.

| Artefacto | Estado |
|---|---|
| Inventario de pruebas | Publicado para HU01–HU04, HU07 y adelantos HU05, HU06, HU08 (ver matriz de cierre) |
| Scripts / casos de prueba en Espresso | En curso: regresión de Sprint 1 vigente; HU07 con 7 escenarios E2E ([PR #61](https://github.com/Osaron/vinilos-android/pull/61) y [PR #68](https://github.com/Osaron/vinilos-android/pull/68)); HU08 con 5 escenarios E2E, ESC-27 a ESC-31 ([PR #103](https://github.com/Osaron/vinilos-android/pull/103)) |
| Reportes de defectos | Seguimiento en [issues del repositorio](https://github.com/Osaron/vinilos-android/issues) y PR vinculados |
| Análisis de desempeño | Línea base registrada el 8 nov y medición final el 15 nov (ver abajo) |

## Inventario de pruebas

### HU07 – Pruebas unitarias (JVM)

Agregadas en el [PR #57](https://github.com/Osaron/vinilos-android/pull/57) para las validaciones del formulario ([#18](https://github.com/Osaron/vinilos-android/issues/18)) y los estados de envío ([#20](https://github.com/Osaron/vinilos-android/issues/20)). No necesitan emulador ni backend. Se ejecutan con `./gradlew testDebugUnitTest`.

| ID | Clase · prueba | Qué verifica | Estado |
|---|---|---|---|
| UT-HU07-01 | AlbumFormValidatorTest · formulario válido produce el álbum con fecha ISO y textos sin espacios | Un formulario correcto se convierte en la solicitud de POST /albums (fecha yyyy-MM-dd, textos recortados) | Ejecutado ✅ |
| UT-HU07-02 | AlbumFormValidatorTest · todos los campos son obligatorios | Cada campo vacío se marca como obligatorio | Ejecutado ✅ |
| UT-HU07-03 | AlbumFormValidatorTest · la portada debe ser una URL http o https | Rechaza portadas sin esquema http(s) o sin host | Ejecutado ✅ |
| UT-HU07-04 | AlbumFormValidatorTest · la fecha debe tener formato dd-mm-aaaa y existir | Rechaza formatos distintos y fechas inexistentes (31/02) | Ejecutado ✅ |
| UT-HU07-05 | AlbumFormValidatorTest · la fecha no puede ser posterior a hoy pero hoy es válido | Rechaza fechas futuras y acepta la de hoy | Ejecutado ✅ |
| UT-HU07-06 | AlbumFormValidatorTest · género y sello solo aceptan los valores del backend | Solo acepta los géneros y sellos que admite BackVynils | Ejecutado ✅ |
| UT-HU07-07 | CreateAlbumViewModelTest · con errores no envía la solicitud y muestra los errores | Un formulario inválido no llega al repositorio | Ejecutado ✅ |
| UT-HU07-08 | CreateAlbumViewModelTest · después del primer intento los errores se actualizan al corregir | Los mensajes desaparecen al corregir el campo | Ejecutado ✅ |
| UT-HU07-09 | CreateAlbumViewModelTest · envía el álbum válido y entrega el álbum creado | Estado de envío y álbum creado al responder el backend | Ejecutado ✅ |
| UT-HU07-10 | CreateAlbumViewModelTest · pulsaciones repetidas durante el envío crean un solo álbum | Sin álbumes duplicados por varios toques | Ejecutado ✅ |
| UT-HU07-11 | CreateAlbumViewModelTest · si falla conserva los datos y permite reintentar | Ante un error se conservan los datos y se puede reintentar | Ejecutado ✅ |
| UT-HU07-12 | CreateAlbumViewModelTest · mientras envía no se puede editar el formulario | El formulario queda bloqueado durante el envío | Ejecutado ✅ |

Resultado local: 22/22 pruebas unitarias del proyecto (12 de HU07 y 10 existentes).

### HU07 – E2E con Espresso

El formulario y el consumo de POST /albums ([#17](https://github.com/Osaron/vinilos-android/issues/17), [#19](https://github.com/Osaron/vinilos-android/issues/19)) se integraron en develop con el [PR #61](https://github.com/Osaron/vinilos-android/pull/61). Los escenarios usan dobles del repositorio (`DobleCreacionAlbum`), sin backend. Seguimiento en [#21](https://github.com/Osaron/vinilos-android/issues/21).

| ID | Given | When | Then | Prueba | Estado |
|---|---|---|---|---|---|
| – | El catálogo tiene álbumes | El coleccionista llena el formulario y guarda | Vuelve al catálogo y aparece el álbum nuevo | CreateAlbumNavigationTest.creaUnAlbumDesdeElCatalogoYVuelveConLaListaActualizada | Ejecutado ✅ API 21, 29 y 34 ([PR #61](https://github.com/Osaron/vinilos-android/pull/61)) |
| – | El formulario tiene datos | Pulsa Cancelar | Vuelve al catálogo sin enviar nada | CreateAlbumNavigationTest.cancelarVuelveAlCatalogoSinEnviar | Ejecutado ✅ API 21, 29 y 34 ([PR #61](https://github.com/Osaron/vinilos-android/pull/61)) |
| ESC-22 | El formulario está vacío | Pulsa Guardar | Los 6 campos muestran "Este campo es obligatorio." y no se envía nada | CreateAlbumValidacionesYErroresTest.esc22_formularioVacioMuestraCamposObligatoriosYNoEnvia | Ejecutado ✅ local API 34 · CI en [PR #68](https://github.com/Osaron/vinilos-android/pull/68) |
| ESC-23 | Portada sin http(s) y fecha inexistente o futura | Pulsa Guardar | Se muestra el mensaje de cada campo y no se envía nada | CreateAlbumValidacionesYErroresTest.esc23_datosConFormatoInvalidoMuestranSuMensajeYNoSeEnvian | Ejecutado ✅ local API 34 · CI en [PR #68](https://github.com/Osaron/vinilos-android/pull/68) |
| ESC-24 | El formulario muestra errores | Corrige los campos y guarda | Los mensajes desaparecen y se crea el álbum con los datos corregidos | CreateAlbumValidacionesYErroresTest.esc24_alCorregirLosErroresSeCreaElAlbum | Ejecutado ✅ local API 34 · CI en [PR #68](https://github.com/Osaron/vinilos-android/pull/68) |
| ESC-25 | El servicio falla (sin red o 400) | Pulsa Guardar y luego reintenta | Se informa el error, se conservan los datos y el reintento crea el álbum | CreateAlbumValidacionesYErroresTest.esc25_siElServicioFallaSeConservanLosDatosYSePuedeReintentar | Ejecutado ✅ local API 34 · CI en [PR #68](https://github.com/Osaron/vinilos-android/pull/68) |
| ESC-26 | La solicitud está en curso | Pulsa Guardar varias veces | El formulario queda bloqueado y se envía una sola solicitud | CreateAlbumValidacionesYErroresTest.esc26_variasPulsacionesMientrasGuardaCreanUnSoloAlbum | Ejecutado ✅ local API 34 · CI en [PR #68](https://github.com/Osaron/vinilos-android/pull/68) |

### Regresión de Sprint 1 (HU01 y HU02)

Las pruebas instrumentadas de Sprint 1 ([[Sprint 1 ‐ Artefactos de prueba]]) siguen corriendo en cada PR, en emuladores con API 21, 29 y 34.

| Clase | Escenarios | Pruebas | Datos |
|---|---|---|---|
| AlbumCatalogTest | HU01 | 3 | Repositorio de prueba |
| AlbumDetailTest | HU02 | 4 | Repositorio de prueba |
| AlbumEstadosYNavegacionTest | ESC-14 a ESC-21 | 8 | Repositorio controlado |
| BackVynilsRealE2ETest | ESC-07, ESC-13 | 2 | BackVynils real (solo con `backendReal=true`) |

**Incidencia de CI (API 21):** desde el 1 nov, la ejecución en API 21 se queda detenida de forma intermitente en ESC-19 (11/17) hasta agotar el tiempo del job. Pasó en 3 de los 5 últimos runs, incluidos PRs que solo cambiaban documentación. Causa probable: en Android 5, con las animaciones desactivadas, el indicador de carga indeterminado mantiene ocupado el hilo principal, y la espera de inactividad de `onActivity`/Espresso no termina. Corrección en curso en la rama `fix/ESC-19-api21`.

**Actualización 8 nov 2026:** incidencia corregida con el [PR #58](https://github.com/Osaron/vinilos-android/pull/58), fusionado en develop el 6 nov. Las consultas de la pantalla mientras gira un indicador de carga se hacen con `runOnMainSync`, sin esperar a que la app quede inactiva. Desde entonces el job de API 21 no se ha vuelto a detener.

## Análisis de desempeño – línea base (8 nov 2026)

Corrida **"Línea base Sprint 2 – develop 3a53e61"** en Firebase Test Lab ([matriz](https://console.firebase.google.com/project/vinilos-android/testlab/histories/bh.6ed53db4f10b9b3a/matrices/5570460871665067220), visible para los miembros del proyecto de Firebase). Se ejecutó la suite instrumentada completa sobre `develop` en `3a53e61` (versión 0.2.0: HU01 a HU05 y HU07) en los tres dispositivos de Firebase Test Lab registrados en la [[estrategia|Sprint 2 ‐ Estrategia de pruebas]]. Responsable: Óscar.

### Resultado funcional

| Dispositivo | Android (API) | Pruebas | Duración de la suite |
|---|---|---|---|
| Samsung Galaxy A10 (SM-A105FN) | 10 (API 29) | 41 ✅ · 5 omitidas · 0 fallidas | 1 min 22 s |
| Motorola moto g54 5G | 14 (API 34) | 41 ✅ · 5 omitidas · 0 fallidas | 1 min 12 s |
| Google Pixel 8 Pro | 15 (API 35) | 41 ✅ · 5 omitidas · 0 fallidas | 55 s |

Las 5 omitidas son las suites contra BackVynils real (ESC-07, ESC-13, artistas, coleccionistas y portadas reales), que solo corren cuando hay backend disponible. Test Lab no reportó cierres inesperados (crash) ni ANR.

### Métricas por dispositivo

| Métrica | Galaxy A10 | moto g54 5G | Pixel 8 Pro |
|---|---|---|---|
| Arranque, tiempo hasta la primera pantalla (PERF-01) | 1 s 316 ms | No reportado por Test Lab | No reportado por Test Lab |
| CPU de la app durante la suite | 5–15 %, pico ≈ 22 % | 3–13 %, pico ≈ 20 % | 2–8 %, pico ≈ 18 % |
| Memoria total de la app durante la suite | ≈ 50 → 100 MB, pico ≈ 105 MB | ≈ 150 → 270 MB | ≈ 180 → 320 MB |
| Red | 0 (las pruebas usan dobles del repositorio) | 0 | 0 |
| Detalle de artista visible, mediana ciclos 1–10 / 11–20 (PERF-05) | 66 / 64 ms | 83 / 82 ms | 16 / 15 ms |
| PSS antes → después de 20 ciclos (PERF-05) | 76,4 → 81,5 MB (+5,0 MB) | 192,2 → 196,8 MB (+4,7 MB) | 232,8 → 239,7 MB (+6,9 MB) |
| Heap Java antes → después de 20 ciclos (PERF-05) | 5,8 → 5,7 MB (−0,1 MB) | 8,7 → 6,9 MB (−1,8 MB) | 10,0 → 8,3 MB (−1,7 MB) |

CPU y memoria total se leyeron de las gráficas de la pestaña *Performance* de Test Lab, por eso son aproximadas. Los valores de PERF-05 salen del registro `HU04_PERFORMANCE` de `ArtistDetailPerformanceTest` (PR #74), con 20 ciclos catálogo de artistas → detalle → regreso.

### Observaciones

- **Sin degradación en navegación repetida:** la mediana de los ciclos 11–20 es igual o menor que la de los ciclos 1–10 en los tres dispositivos.
- **Sin señales de fuga en el heap Java:** después de 20 ciclos el heap queda igual o por debajo del inicio. El PSS sube entre 4,7 y 6,9 MB; estas mediciones no identifican la causa del aumento. Se compara con la medición final.
- **CPU baja:** la app no supera el 22 % ni en el dispositivo de gama baja.
- **La memoria no se compara entre dispositivos:** Android asigna más memoria a los procesos en equipos con más RAM y mayor resolución. La comparación válida es el mismo dispositivo antes y después.
- **El moto g54 abre el detalle más lento que el A10** (83 vs. 66 ms). Con una sola corrida no se puede atribuir la diferencia; se revisará en la medición final.

### Limitaciones y siguientes pasos

- Una sola corrida por dispositivo (cuota gratuita de Firebase Test Lab: 5 ejecuciones por día), en lugar de 3 repeticiones; PERF-05 sí usa mediana de 10 ciclos.
- No hay tiempos de red contra BackVynils; se miden aparte en el emulador.
- Test Lab solo reportó tiempo de arranque en el Galaxy A10.
- PERF-02, PERF-03, PERF-04 y PERF-06 quedan cubiertos solo de forma agregada (CPU y memoria de la suite); sus mediciones individuales van en la medición final.
- **Medición final:** al cierre del Sprint 2, con el APK definitivo, en los mismos tres dispositivos, para comparar contra esta línea base.

## Análisis de desempeño – medición final (15 nov 2026)

Corrida **"Medición final Sprint 2 – develop a15f832"** en Firebase Test Lab ([matriz](https://console.firebase.google.com/project/vinilos-android/testlab/histories/bh.6ed53db4f10b9b3a/matrices/6289147636283192484), visible para los miembros del proyecto de Firebase). Misma configuración que la línea base: suite instrumentada completa, mismos tres dispositivos de Firebase Test Lab, tiempo máximo de 30 min, 1 shard y sin Orchestrator. Se usó `develop` en `a15f832`, que ya incluye HU04, HU05, HU06 (adelanto) y HU08 completa ([PR #103](https://github.com/Osaron/vinilos-android/pull/103)). Responsable: Óscar ([#54](https://github.com/Osaron/vinilos-android/issues/54)).

### Resultado funcional

| Dispositivo | Android (API) | Pruebas | Duración de la ejecución | Línea base (8 nov) |
|---|---|---|---|---|
| Samsung Galaxy A10 (SM-A105FN) | 10 (API 29) | 52 ✅ · 5 omitidas · 0 fallidas | 1 min 44 s | 41 ✅ · 1 min 22 s |
| Motorola moto g54 5G | 14 (API 34) | 52 ✅ · 5 omitidas · 0 fallidas | 1 min 36 s | 41 ✅ · 1 min 12 s |
| Google Pixel 8 Pro | 15 (API 35) | 52 ✅ · 5 omitidas · 0 fallidas | 1 min 16 s | 41 ✅ · 55 s |

La suite pasó de 46 a 57 casos; los 11 nuevos incluyen los de HU08 (selección del álbum, formulario y ESC-27 a ESC-31). Las 5 omitidas siguen siendo las suites contra BackVynils real. Test Lab no reportó cierres inesperados (crash) ni ANR. La duración sube porque hay más pruebas, no porque cada una sea más lenta.

### Comparación de métricas por dispositivo

| Métrica | Galaxy A10 (base → final) | moto g54 5G (base → final) | Pixel 8 Pro (base → final) |
|---|---|---|---|
| Arranque, tiempo hasta la primera pantalla (PERF-01) | 1 s 316 ms → 1 s 307 ms | No reportado por Test Lab | No reportado por Test Lab |
| CPU de la app durante la suite | 5–15 %, pico ≈ 22 % → 5–15 %, pico ≈ 25 % | 3–13 %, pico ≈ 20 % → 3–12 %, pico ≈ 18 % | 2–8 %, pico ≈ 18 % → 2–8 %, pico ≈ 20 % |
| Memoria total de la app durante la suite | ≈ 50 → 100 MB, pico ≈ 105 MB → ≈ 50 → 100 MB, pico ≈ 110 MB | ≈ 150 → 270 MB → ≈ 170 → 280 MB, pico ≈ 310 MB | ≈ 180 → 320 MB → ≈ 200 → 270 MB, pico ≈ 330 MB |
| Red | 0 → 0 | 0 → 0 | 0 → 0 |
| Detalle de artista visible, mediana ciclos 1–10 / 11–20 (PERF-05) | 66 / 64 ms → **56 / 54 ms** | 83 / 82 ms → **81 / 80 ms** | 16 / 15 ms → **18 / 17 ms** |
| PSS antes → después de 20 ciclos (PERF-05) | +5,0 MB → **77,8 → 81,8 MB (+4,0 MB)** | +4,7 MB → **179,3 → 185,5 MB (+6,3 MB)** | +6,9 MB → **199,2 → 207,3 MB (+8,2 MB)** |
| Heap Java antes → después de 20 ciclos (PERF-05) | −0,1 MB → **6,2 → 5,9 MB (−0,4 MB)** | −1,8 MB → **8,9 → 7,4 MB (−1,6 MB)** | −1,7 MB → **9,8 → 8,6 MB (−1,2 MB)** |

Igual que en la línea base, CPU y memoria total se leyeron de las gráficas de la pestaña *Performance* de Test Lab y son aproximadas. Los valores de PERF-05 salen del registro `HU04_PERFORMANCE` de `ArtistDetailPerformanceTest` en el logcat de cada dispositivo (KB del registro divididos entre 1024).

### Conclusiones

- **Sin regresiones funcionales:** las 52 pruebas que corren sin backend pasan en los tres dispositivos, incluidas las nuevas de HU08.
- **Navegación al detalle estable o mejor:** en el Galaxy A10 la mediana bajó de 66 a 56 ms; en el moto g54 se mantiene (83 → 81 ms) y en el Pixel 8 Pro la diferencia es de 2 ms, dentro de la variación entre corridas. En los tres, los ciclos 11–20 siguen igual o más rápidos que los ciclos 1–10, así que la navegación repetida no se degrada.
- **Sin señales de fuga en el heap Java:** después de 20 ciclos el heap vuelve a quedar por debajo del inicio en los tres dispositivos.
- **PSS:** sube entre 4,0 y 8,2 MB tras 20 ciclos (línea base: 4,7 a 6,9 MB). El heap Java baja, pero esta observación no identifica la causa del aumento del PSS. Dos muestras no permiten concluir si existe crecimiento sostenido; se seguirá investigando en el Sprint 3.
- **Arranque y CPU sin cambios relevantes:** el arranque del A10 se mantiene en ≈ 1,3 s y la app no supera el 25 % de CPU ni en el equipo de gama baja.
- **El moto g54 sigue abriendo el detalle más lento que el A10** (81 vs. 56 ms). El patrón se repite en las dos corridas, pero no se investigó la causa de la diferencia; el Pixel 8 Pro lo abre en 18 ms.

### Limitaciones

- Una corrida por dispositivo en cada medición (cuota gratuita de Firebase Test Lab: 5 ejecuciones por día).
- La suite final tiene 11 casos más que la línea base, así que la duración total y las gráficas de CPU y memoria no son comparables uno a uno; la comparación directa es la de PERF-05, que ejecuta exactamente la misma prueba.
- Test Lab sigue reportando el tiempo de arranque solo en el Galaxy A10.

[[← Volver a Sprint 2|Sprint 2]]


## Matriz de cierre de pruebas por historia

| Historia | Prueba y evidencia | Versión o alcance |
|---|---|---|
| HU01 y HU02 | [Regresión de Sprint 1](https://github.com/Osaron/vinilos-android/wiki/Sprint-1-%E2%80%90-Artefactos-de-prueba) y [CI de la release oficial](https://github.com/Osaron/vinilos-android/actions/runs/43723011354) | APK oficial `0c5952a`, API 21/29/34 en CI |
| HU03 | [PR #60](https://github.com/Osaron/vinilos-android/pull/60), [validación con backend #62](https://github.com/Osaron/vinilos-android/pull/62) | Integrada antes del corte oficial |
| HU04 | [PR #73](https://github.com/Osaron/vinilos-android/pull/73), [navegación y desempeño #74](https://github.com/Osaron/vinilos-android/pull/74), [[perfilamiento ampliado|Perfilamiento HU04 y HU06 issue 52]] | Función en release oficial; perfilamiento ampliado sobre `develop` posterior |
| HU07 | Casos unitarios y Espresso detallados arriba; [PR #68](https://github.com/Osaron/vinilos-android/pull/68) | Integrada antes del corte oficial |
| HU05 y HU06, adelantos | [PR #67](https://github.com/Osaron/vinilos-android/pull/67), [PR #75](https://github.com/Osaron/vinilos-android/pull/75); HU05 mantiene [#55](https://github.com/Osaron/vinilos-android/issues/55) abierta | Validación adicional de HU05 pendiente |
| HU08, adelanto | [PR #103 y CI](https://github.com/Osaron/vinilos-android/pull/103), [recorrido integrado en emulador](https://github.com/Osaron/vinilos-android/wiki/Actas-de-reuni%C3%B3n#validaci%C3%B3n-integrada-de-hern%C3%A1n--15-de-noviembre) | `develop` posterior al APK oficial |

Las cinco pruebas omitidas por no disponer de BackVynils en Firebase Test Lab se registran como omitidas; los recorridos con backend local se documentan aparte.
