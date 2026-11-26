# HU14 · Revisión cruzada de Hernán · R03

26 de noviembre de 2026, Colombia. Modelo recomendado: Sol. Revisión del corte integrado `develop` `6f52aa4ab81aced67296e0735ff985335a9e1794`, con una corrección posterior aislada en `943dd297a01ae79981f4e70ea232e49cb1587069`.

**Resultado:** revisión R03 ejecutada; se encontró una validación incompleta de la confirmación de fecha. Se reprodujo con respuesta HTTP simulada y se corrigió en [PR #146 hacia develop](https://github.com/Osaron/vinilos-android/pull/146). CI aprobada enAPI21/29/34 ybackend real. PR146 fusionado el26nov en developcc75082; corrección integrada yvalidación postmerge aprobada. El APKoficial sigue por confirmar.

## Validación después del merge · 26nov2026

PR146 **MERGED** en developcc75082. Se ejecutaron **29/29 JVM y8/8 pruebas API35**,0 fallos/omisiones:7 recorridosHU14 con dobles y1HTTP real. PremioID18 creado una vez y asignado a músico100/banda101 confecha2020-05-01, verificando que el otro artista no cambiara. R06 cerrado. El código de app coincide con943dd29; el árbol completo suma documentación/concurrency dePR147, sin nueva matrizCI delmerge. APKlocal3001/debug, nooficial.

[Informe postmerge](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-postmerge-cc75082/RESULTADO.md) · [Corte yhashes](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-postmerge-cc75082/CORTE.json) · [Log Android](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-postmerge-cc75082/ANDROID.log) · [HTTP real](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-postmerge-cc75082/REAL_HTTP.json) · [Creación](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-postmerge-cc75082/real-03-creado.png) · [Premio seleccionado para banda](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-postmerge-cc75082/real-05-BAND-premio-seleccionado.png).

## Hallazgo reproducido y corrección

En el corte base, `ArtistPrizeServiceAdapter.assignPrize` comprobaba `prize.id` y `performer.id`, pero ignoraba `premiationDate` de la respuesta. Enviar `2020-05-01` y recibir200 con los mismos IDs y fecha `2020-01-05T00:00:00.000Z` se aceptaba como éxito. El ViewModel podía mostrar guardado aunque la confirmación indicara otra fecha. Es un escenario de respuesta inconsistente provocado con MockWebServer: **no se observó al backend real guardar una fecha errónea con este envío ISO**.

Sonda `Hu14ReviewProbeTest`: 1 prueba ejecutada, 1 fallo antes de la corrección. Se conservan fuente, XML y log. La corrección compara `PrizeDate.fromBackend(response.premiationDate)` con la fecha solicitada. Rechaza fecha distinta, inválida o nula; admite tanto fecha corta como timestamp ISO del backend con el mismo día. No modifica rutas, selector, versión, fecha enviada ni lógica de reintento.

Se mantiene el tratamiento existente del ViewModel: la confirmación inconsistente lanza una excepción, conserva la selección y fecha y muestra fallo de guardado; no ejecuta un POST automático adicional. Todo reintento explícito sigue pasando por la lectura previa de asignaciones. No se agregó idempotencia en servidor.

[Adaptador corregido](https://github.com/Osaron/vinilos-android/blob/943dd297a01ae79981f4e70ea232e49cb1587069/app/src/main/java/co/edu/uniandes/vinilos/data/ArtistPrizeService.kt#L107) · [Pruebas de confirmación](https://github.com/Osaron/vinilos-android/blob/943dd297a01ae79981f4e70ea232e49cb1587069/app/src/test/java/co/edu/uniandes/vinilos/ArtistPrizeServiceAdapterTest.kt).

## Matriz de la revisión

| Criterio R03 | Revisión de código | Evidencia y alcance |
|---|---|---|
| Tipo e ID de músico/banda | Argumentos separados, lectura por ruta del tipo, comprobación del ID recibido; POST por musicians/bands | Adaptador, ViewModel y escenarios músico/banda. La integración real previa comparó ambos artistas |
| Premio seleccionado | Solo selecciona IDs del catálogo; ID positivo y confirmación del mismo premio | Unitarias de selección y contrato; premio HU13 ID7 reutilizado por HU14 en evidencia postmerge anterior |
| Fecha elegida/persistida | Fecha ISO estricta al enviar, formato local al mostrar, calendario sin futuro | Unitarias existentes y flujo de emulador; el control de fecha confirmada faltante se cubre ahora en PR146 |
| Recarga y persistencia | Resultado al detalle del mismo ID; recarga de ArtistPrizesViewModel; cruce de asignaciones con catálogo | UI con doble en esta revisión y HTTP real previo del mismo corte base, sin repetir escrituras reales |
| Rotación/borrador | Selección y fecha en SavedStateHandle; tipo/ID en argumentos | ESC54 usa ActivityScenario.recreate. No se acredita muerte real de proceso ni giro físico durante envío de HU14 |
| Error/reintento | Errores de carga y guardado conservan datos; IOException consulta antes de ofrecer reintento | Unitarias de respuesta perdida y lectura fallida; ESC56/58 usan doble controlado |
| Duplicados | Estado bloquea mismo premio/fecha; marca submitting antes de lanzar; lee antes de POST | Doble toque y reintento comprobados. La lectura+POST no es transacción/idempotencia frente a dos clientes concurrentes |
| Rol | Acción visible con coleccionista activo y comprobación al confirmar | ESC53 prueba consulta sin acción. Es control local de UI, no autenticación de backend |
| Accesibilidad | Opciones conservan vistas/foco;48dp, descripciones, regiones polite y cierre de calendario | ESC59 pasa ATF/asserts con el doble. No acredita escucha humana, texto150% ni recorrido hablado HU14 |

Archivos revisados: `ArtistPrizeService.kt`, `AssignPrizeViewModel.kt`, `AssignPrizeFragment.kt`, `ArtistDetailFragment.kt`, `Prize.kt`, `VinilosApplication.kt`, `fragment_assign_prize.xml`, `docs/HU14-asignar-premio.md`, pruebas de adaptador/ViewModel/UI/backend real y navegación relacionada.

## Cierre de CI · 26nov2026

PR146, SHA943dd29: [Android45869895654](https://github.com/Osaron/vinilos-android/actions/runs/45869895654) aprobado, al igual que [HU14 backend real45869895690](https://github.com/Osaron/vinilos-android/actions/runs/45869895690) y [HU03 backend real45869895688](https://github.com/Osaron/vinilos-android/actions/runs/45869895688).

| Entorno del nuevo corte | Aprobadas | Omitidas | Fallos |
|---|---:|---:|---:|
| JVM | 240 | 15 | 0 |
| API21 | 109 | 8 | 0 |
| API29 | 109 | 10 | 0 |
| API34 | 109 | 10 | 0 |
| HU14 backend real | 5 | 0 | 0 |

Los7 casos HU14 pasan sin omisiones en cada API. La suite JVM incluye29 casos HU14 (15 ViewModel+14 adaptador). El primer intento API21 falló antes de tests por HTTP429; se reintentó solo el job fallido y se conservó la evidencia inicial. No hubo cambio de código para resolver ese incidente. **Actualización: PR146 ya está fusionado en developcc75082; ver validación postmerge.**

## Ejecuciones separadas

| Corte y tipo | Resultado | Fuente |
|---|---|---|
| Base6f52aa4, JVM HU14 existentes | 27/27,0 fallos/omisiones:15 ViewModel y12 adaptador | BASELINE_BUILD.log, BASELINE_JVM.json y XML originales |
| Base6f52aa4, UI API35 | 7/7,0 fallos,17.26s | ANDROID_HU14.log |
| Base6f52aa4, sonda de regresión | 1/1 falla como se esperaba al aceptar la fecha incorrecta | PROBE_FECHA.log, PROBE_FECHA_FALLO.xml, Hu14ReviewProbeTest.kt |
| Fix943dd29, JVM HU14 | 29/29,0 fallos/omisiones:15 ViewModel y14 adaptador | FIX_BUILD_TEST.log y XML FIX_* |
| Fix943dd29, build/Lint | App ytestAPK compilan;0 errores,25 advertencias | FIX_BUILD_TEST.log, VALIDACION_CORRECCION.json |
| Fix943dd29, CI JVM/build | 240 aprobadas,15 omitidas,0 fallos; HU14:29/29 | CI_CONTEOS_VERIFICADOS.json |
| Fix943dd29, CI API29/34 | 109 aprobadas y10 omitidas por API,0 fallos; HU14:7/7 en cada API | CI_CONTEOS_VERIFICADOS.json |
| Fix943dd29, CI backend real HU14 | 5/5 aprobadas,0 omisiones/fallos | CI_HU14_BACKEND_REAL.xml |
| Fix943dd29, CI API21 | Primer intento detenido antes de pruebas por HTTP429 al descargar dependencias; reintentado solo el job fallido y aprobado con109 casos/8 omisiones | CI_API21_INTENTO1.log, CI_REINTENTO.json yCI_CIERRE.json |

Los7 recorridos se ejecutaron sobre el APK base e2f8031b99211ae5cd45821c77b70c0d5093591835b534e679cf0acfb8aa7243, AVD Vinilos_API_35, Android15/API35,1080×2400,densidad420, fuente100% vertical. Usan repositorios en memoria, no HTTP real ni Scanner nativo. La recreación de Activity del caso54 no es prueba de cambio real de orientación. El APK local corregido tiene SHA256 c334f5ff339d6c020dce5ec212c65291fac03d1d1a4355872064b4770b6e0350, configuración3001/debug, versión heredada0.4.0/code5: no es una release oficial. No se atribuyen los7 recorridos base al nuevo SHA.

La integración HTTP HU13–HU14 previa aprobó en6f52aa4: premioID7 creado una vez y asignado al músico100/banda101, verificando que el otro artista no cambiara. Fuente: informe postmerge HU13. No se repitieron escrituras en el backend para esta revisión.

## Incidente de infraestructura de CI

El primer job API21 no llegó a ejecutar pruebas: Maven Central y el repositorio de plugins respondieron HTTP429 al resolver dependencias de Gradle. No hay casos instrumentados fallidos en ese intento ni artefacto de testsAPI21; se preservó el log y se solicitó reejecutar únicamente los jobs fallidos del mismo SHA. API29/34 ybuild estaban aprobados, al igual que HU03/HU14 backend real. El segundo intento API21 terminó aprobado; sus117 casos registrados corresponden a109 aprobados y8 omitidos.

## Reproducción local

JDK17 y Android SDK instalados. Para JVM: `./gradlew :app:testDebugUnitTest --tests '*AssignPrizeViewModelTest' --tests '*ArtistPrizeServiceAdapterTest' -PVINILOS_API_BASE_URL=http://10.0.2.2:3001/`.

En el APK base, instalar app/testAPK y ejecutar `adb shell am instrument -w -e class co.edu.uniandes.vinilos.ArtistPrizeFlowTest co.edu.uniandes.vinilos.test/androidx.test.runner.AndroidJUnitRunner`. La sonda temporal se preserva como evidencia fuera de la fuente compilable habitual; no se publicó un test fallido en la rama.

## Checklist

- [x] Revisar tipo,ID,premio,fecha,recarga,borrador,error yduplicados.
- [x] Ejecutar27 pruebas existentes y7 recorridos de UI.
- [x] Reproducir el hallazgo antes del cambio; conservar resultado fallido.
- [x] Preparar ypublicar corrección mínima y2 pruebas nuevas en PR146.
- [x] Verificar conclusión yartefactos de CI del nuevo SHA.
- [x] PR146 fusionado yvalidación afectada delcorte integrado aprobada.
- [ ] Vincular el APK oficial al corte que incluya las correcciones aceptadas.

R03 y R06 están cerrados: revisión, corrección y validación posterior al merge. Sigue pendiente el candidato oficial. Mantener las limitaciones de TalkBack, Q01/Q02/Q07/Q08 yfase6 del plan. En esta validación no se cerró #139 ni se publicó una release; el merge de146 quedó confirmado.

## Archivos de soporte

[Unitarias base](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-revision-6f52aa4/BASELINE_JVM.json) · [UI base](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-revision-6f52aa4/ANDROID_HU14.log) · [Sonda fallida](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-revision-6f52aa4/PROBE_FECHA_FALLO.xml) · [Pruebas de corrección](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-revision-6f52aa4/VALIDACION_CORRECCION.json) · [CI comprobada](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-revision-6f52aa4/CI_CONTEOS_VERIFICADOS.json) · [Cierre CI](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-revision-6f52aa4/CI_CIERRE.json) · [Backend real](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-revision-6f52aa4/CI_HU14_BACKEND_REAL.xml) · [Incidente API21](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu14-revision-6f52aa4/CI_API21_INTENTO1.log).
