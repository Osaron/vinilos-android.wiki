# HU14 · Validación posterior al merge del PR146

26 de noviembre de 2026, Colombia. PR146 confirmado como MERGED hacia develop a las14:49:48, commit `cc75082c0f2e55bd63b2e0f48f887d6a4d6f499e`. R06 cerrado en el alcance de integración y regresión afectada. No se creó otro PR, merge ni release en este cierre.

## Corte comprobado

Copia local actualizada por fast-forward a develop, sin cambios pendientes. El subárbol app es idéntico al head943dd29 que pasó CI, hash `73f87e149c595140958fded89386d58968985ef0`. El árbol completo difiere: también entraron por PR147 el borrador de cierre `docs/W8-cierre-borrador.md` y la configuración concurrency del workflow Android. Esos cambios se conservaron. No afirmar que todo el árbol del merge coincida con el del PR146 ni que se ejecutó una nueva matriz de CI sobre cc75082.

## Pruebas ejecutadas en cc75082

| Alcance | Aprobadas | Fallos/omisiones |
|---|---:|---:|
| AssignPrizeViewModelTest, JVM | 15 | 0 |
| ArtistPrizeServiceAdapterTest, JVM | 14 | 0 |
| ArtistPrizeFlowTest, emulador API35 con repositorios en memoria | 7 | 0 |
| PrizeBackendIntegrationTest, API35 con HTTP real local | 1 | 0 |

**29/29 JVM reejecutadas y8/8 instrumentadas,0 fallos/omisiones.** Las8 instrumentadas duraron29.916s. La primera invocación de build/JVM reutilizó tareas actualizadas; se ejecutó después explícitamente testDebugUnitTest con --rerun. JVM_REEJECUCION.log yXML acreditan la ejecución nueva. ANDROID.log acredita los8 casos. No se repitieron Scanner, TalkBack, perfilamiento ni toda la CI por una edición documental.

La matriz CI previa corresponde a943dd29, mismo código de app:240 JVM aprobadas+15 omitidas;109 instrumentadas porAPI21/29/34 con8/10/10 omitidas;7 casosHU14 sin omisiones en cada API;5/5 HU14 backend real. El fallo inicialAPI21 de descargasHTTP429 y su reintento aprobado se mantienen en el informe de revisión.

## HTTP real e integración HU13–HU14

PremioID18, nombre `HU13-real-1795722813490`, creado desdeHU13 con1POST. Ese mismo ID se seleccionó y asignó desdeHU14 al músico100 ybanda101, con fecha enviada2020-05-01 y mostrada01/05/2020. AmbosPOST respondieron200; las lecturas posteriores comprobaron premio/fecha yque el otro artista no cambiara en cada etapa. La validación de fecha confirmada del adaptador integrado no rechazó las respuestas correctas.

El selectorHU14 se abrió programáticamente con tipo/ID reales. No se presenta como recorrido humano completo desdeArtistDetail. Los7 casos de UI separados sí recorren el detalle con dobles. No se provocó una respuesta de fecha incorrecta en el backend real: esa regresión está cubierta por MockWebServer/JVM.

Capturas extraídas e inspeccionadas: real-03-creado.png muestra el aviso con el nombre nuevo; el catálogo es desplazable yel premio no aparece necesariamente en el primer viewport. real-05-BAND-premio-seleccionado.png muestra seleccionado ese nombre yfecha01/05/2020 en el formulario desplazado hacia la fecha; no muestra toda la cabecera. Se conservan sin presentarlas como análisis nuevo de accesibilidad.

## Entorno y artefactos

AVD Vinilos_API_35, Android15/API35, emulator-5554,1080×2400,densidad420,fuente100% vertical. Backend aislado3001, URLemulador10.0.2.2:3001; backend3000 sin modificar. Mismas imágenes/base de prueba del trabajoHU13.

APKdebug local, versión0.4.0/code5, SHA256 `c334f5ff339d6c020dce5ec212c65291fac03d1d1a4355872064b4770b6e0350`; testAPK `65d71350933276f41236d6fc3473bb89eb0fdfdf76b9088169c41b847a066830`. Configuración3001 ybuild enCORTE.json. **No es el APK oficial de entrega**, ni se cambió main, tag o release.

Reproducir conJDK17/SDKlocal y -PVINILOS_API_BASE_URL=http://10.0.2.2:3001/. JVM: :app:testDebugUnitTest --rerun --tests '*AssignPrizeViewModelTest' --tests '*ArtistPrizeServiceAdapterTest'. Emulador: instalarapp/testAPK yejecutar AndroidJUnitRunner con clases ArtistPrizeFlowTest,PrizeBackendIntegrationTest yargumento HU13_REAL_URL=http://10.0.2.2:3001/. El caso real crea datos nuevos: usar solo backend aislado yno repetir escrituras por una edición documental.

## Pendientes posteriores

R03 revisión yR06 corrección/integración terminados. Siguen Q01/Q02 (candidato oficial yrepresentatividad del inventario), Q07 (alcance hablado detallado), Q08 (exploración/Monkey deÓscar) yfase6 (APK/main/release/wiki/acta yactividades personales según responsables). La confirmación general deTalkBack ya recibida no vuelve a ser un bloqueo; sus límites específicos se conservan. El GETauxiliar fallido del perfilamientoHU13 es otro experimento yno se sobrescribe con estos8 casos aprobados.
