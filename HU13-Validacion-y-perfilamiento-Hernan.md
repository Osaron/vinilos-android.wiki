# HU13 · Validación y perfilamiento de Hernán

Actualizado el **26 de noviembre de 2026**, Colombia. HU13 está integrada mediante [PR #144](https://github.com/Osaron/vinilos-android/pull/144) en `develop`, corte `6f52aa4ab81aced67296e0735ff985335a9e1794`. Este informe acredita un APK debug local; **no identifica todavía el APK oficial de entrega**.

## Resultado funcional y CI

Validación posterior al merge en API35: **12/12 casos aprobados**, 0 fallos, 35.349 s: 4 smoke, 7 calidad con dobles y 1 HTTP real. Se creó el premio ID7 una sola vez y se asignó el mismo ID a músico100 y banda101 desde HU14, comprobando que el otro artista no cambiara. El selector se abrió programáticamente con tipo/ID real; no fue un recorrido manual completo desde el detalle.

[CI del PR](https://github.com/Osaron/vinilos-android/actions/runs/45763410138), head `f9783a6`, con el mismo árbol de archivos que el merge:

| Entorno | Aprobadas | Omitidas | Fallos |
|---|---:|---:|---:|
| API21 | 109 | 8 | 0 |
| API29 | 109 | 10 | 0 |
| API34 | 109 | 10 | 0 |
| JVM | 238 | 15 | 0 |

Las 4 smoke y 7 de calidad HU13 pasan sin omisiones en las 3 APIs, incluidos giro durante guardado y texto150% vertical/horizontal. Lint: 0 errores, 25 advertencias. No se presenta esta CI como una nueva corrida sobre el SHA del merge.

## Perfilamiento medido

AVD `Vinilos_API_35`, Android15/API35, ARM64, 1080×2400, densidad420, fuente100%, vertical. APK SHA256 `e2f8031b99211ae5cd45821c77b70c0d5093591835b534e679cf0acfb8aa7243`, versión0.4.0/code5, URL `http://10.0.2.2:3001/`. BackVynils y PostgreSQL aislados. Premios: HTTP real y adaptador de producción; álbumes: repositorio vacío en memoria para excluir carátulas. Coleccionista100 real, seleccionado mediante almacén de prueba. No es una medición de toda la aplicación ni de servidor remoto.

Primera apertura: **645.25 ms**, después de iniciar la Activity desde instrumentación. No es arranque frío del sistema ni backend frío: hubo consultas previas desde el host. Poll de UI cada10 ms. Los campos se completaron programáticamente; no se incluye tiempo de escritura humana.

| Recorrido | Muestras | Mediana | Máximo |
|---|---:|---:|---:|
| Abrir catálogo con app iniciada | 10 | 80.46 ms | 94.94 ms |
| Guardar → confirmación y catálogo con el ID creado | 10 | 79.41 ms | 112.32 ms |
| Abrir catálogo durante ciclos de memoria | 20 | 78.63 ms | 102.73 ms |

Cada creación produjo 1 POST y un ID distinto (8–17). La base pasó de9 a19 registros; el adaptador muestra8 al principio y18 al final porque descarta un registro previo sin nombre. La comprobación posterior confirmó las10 altas y conservó id/name/description/organization de los9 registros anteriores. Los10 tiempos de creación usan una lista creciente, no exactamente el mismo tamaño. No se calcula p95 ni se impone un SLA nuevo con esta muestra.

Red hasta cabeceras: 51 GET exitosos, mediana7.66 ms/máximo512.12 ms; 10 POST exitosos, mediana6.66 ms/máximo14.10 ms. Estos tiempos excluyen la lectura completa del cuerpo y no equivalen al tiempo de UI. Hay **1 GET auxiliar fallido** después de la espera final, detallado abajo.

| Memoria del proceso instrumentado | PSS KB | Heap Java usado KB |
|---|---:|---:|
| Antes de20 ciclos, GC solicitado y500 ms | 94 814 | 7 415 |
| Después de10, sin solicitar GC | 105 189 | 12 051 |
| Después de20, GC solicitado y500 ms | 93 473 | 6 248 |
| Después de5 s adicionales, GC solicitado y500 ms | 88 173 | 4 464 |

20 referencias débiles de Fragment y20 de View: **0 vivas** después de20 ciclos y después de la espera. No se observó retención de esos objetos al finalizar esta corrida. PSS/heap incluyen instrumentación y GC solicitado no garantiza una recolección completa. No demuestra ausencia global de fugas; tampoco es una traza de Android Studio Profiler ni un benchmark de frames/CPU/energía.

### Incidente y verificación separada

La prueba diagnóstica **terminó con fallo**, después de completar los escenarios y las muestras: su GET final directo recibió `IOException: unexpected end of stream`, tras la espera5 s. Se conserva `completed=false` en el JSON y el log íntegro. No hubo error en las10 creaciones medidas, ni se repitieron escrituras para ocultarlo.

Una lectura posterior desde el host con conexión nueva respondió200 y verificó las10 altas, sus IDs y los datos anteriores. Es una comprobación separada; **no convierte la prueba Android fallida en aprobada**. Una conexión persistente cerrada es una hipótesis, no una causa demostrada. Queda reproducir/diagnosticar si reaparece en el candidato final. El catálogo ya ofrece error/reintentar lectura; no se habilitó reintento automático de POST.

## Corrutinas, salida y recursos

Revisión de `PrizeRepository.kt`, `PrizeViewModels.kt`, `PrizeCatalogFragment.kt` y `CreatePrizeFragment.kt` en este SHA: Retrofit suspende la llamada y el interceptor registró red en hilos OkHttp. El ViewModel entra y vuelve al hilo principal; el filtrado, deduplicado y ordenamiento de la lista ocurren allí. Es aceptable solo como observación de este conjunto pequeño: no se midió escalamiento con miles de premios ni se afirma que todo trabajo esté fuera de Main.

La lectura anterior se cancela al refrescar; `viewModelScope` limita su vida al ViewModel, y `CancellationException` se propaga. La colección de estado usa `viewLifecycleOwner.repeatOnLifecycle`; al destruir vista se retira el adapter del RecyclerView y se cierra el diálogo del formulario. El guardado bloquea salida/envío concurrente y conserva la marca previa a POST ante resultado incierto. La rotación con guardado y el caso de respuesta perdida tienen evidencias funcionales previas; no se ejecutó muerte de proceso ni se atribuye idempotencia al backend.

## Accesibilidad consolidada

[Ver matriz por pantalla y límites](Matriz-de-accesibilidad-W8-Hernan). Scanner nativo:4 estados sin sugerencias en API35. ATF:12 combinaciones sin ERROR reportado, con WARNING y NOT_RUN conservados. TalkBack: confirmación funcional manual de Hernán; sin desglose de anuncios/gestos con150% y horizontal. No se convierte la confirmación general en una prueba detallada de todos los estados.

## Captura de la décima creación

![Confirmación HU13 de la décima creación](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/perfilamiento/intento-1/HU13-perf-1795711626765-creado.png)

La captura muestra la confirmación; el catálogo es desplazable y no expone todos los registros simultáneamente.

## Evidencia y reproducción

[Informe completo y rutas de soporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/perfilamiento/RESULTADO.md). [Validación postmerge](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/postmerge/RESULTADO.md).

La herramienta opt-in no modifica código de producción y se conserva como evidencia fuera de la fuente compilable habitual. Requiere SDK/JDK17, emulador API35 y backend aislado3001. Compilar app/testAPK con `-PVINILOS_API_BASE_URL=http://10.0.2.2:3001/`; para reproducir, añadir temporalmente `PrizeProfilingTest.kt` a androidTest y ejecutar AndroidJUnitRunner con clase `co.edu.uniandes.vinilos.PrizeProfilingTest` y argumentos `HU13_PROFILE_URL=http://10.0.2.2:3001/`, `HU13_PROFILE_ALLOW_WRITES=true`, `HU13_PROFILE_COLLECTOR_ID=100`, `HU13_PROFILE_SHA=<SHA>`. Crea10 registros nuevos: usar solo base de prueba y conservar todos los intentos. La fuente conservada reproduce también el incidente final si la condición reaparece; no se alteró el código después de medir.

## Checklist de alcance

- [x] HU13 integrada y validación postmerge documentada.
- [x] 10 aperturas,10 creaciones,20 ciclos y muestras originales conservados.
- [x] Persistencia de las10 altas comprobada por lectura separada; fallo auxiliar declarado.
- [x] Revisión de corrutinas/recursos y matriz de accesibilidad con límites.
- [ ] Diagnóstico del GET auxiliar si reaparece; no afirmar una corrida diagnóstica completamente aprobada.
- [ ] Confirmar SHA/hash/URL del APK oficial y su representatividad respecto de este corte.
- [ ] Recibir exploración/Monkey de Óscar y cerrar la matriz del candidato con evidencias del resto de historias.
- [x] Revisión cruzada HU14 ejecutada: [resultado y corrección PR146](HU14-Revision-Hernan-W8). La corrección está integrada en develop cc75082 y validada después del merge.
- [ ] Cobertura hablada detallada150%/horizontal y cierre grupal según el plan.

Datos: [JSON original](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/perfilamiento/intento-1/HU13-perf-1795711626765.json) · [resumen](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/perfilamiento/RESUMEN.json) · [entorno](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/perfilamiento/ENTORNO.json) · [log](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/perfilamiento/ANDROID_INTENTO_1.log) · [verificación posterior](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/perfilamiento/VERIFICACION_POSTERIOR.json) · [fuente diagnóstica](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/perfilamiento/PrizeProfilingTest.kt).
