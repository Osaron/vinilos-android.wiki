# HU13 · Validación después del merge · 26nov2026

## Integración comprobada

PR144 fusionado hacia develop el26nov a las09:44:10 Colombia (14:44:10UTC). Commit integrado6f52aa4ab81aced67296e0735ff985335a9e1794. Revisión en GitHub: APPROVED por la cuenta Osaron. No se atribuye una identidad personal distinta de ese login.

La copia local se actualizó por fast-forward y quedó en develop. El árbol e715014356e94c5a02d58650c370170210653aa1 coincide exactamente con el head f9783a6 validado por CI antes del merge. Esa CI sigue siendo antecedente del mismo contenido; no se afirma que se haya ejecutado una nueva CI sobre6f52aa4.

## Pruebas ejecutadas en el corte integrado

API35, AVD Vinilos_API_35, emulator-5554. Construcción del APK y testAPK correcta, backend aislado3001 disponible. Se instalaron ambos y se ejecutaron:

- PrizeCreationFlowTest:4/4 aprobadas.
- PrizeQualityFlowTest:7/7 aprobadas, incluidos150%/horizontal y giro durante guardado.
- PrizeBackendIntegrationTest:1/1 aprobada con HTTP real.

**Total12/12,0 fallos,35.349s.** Log ANDROID.log. Los primeros11 casos usan dobles; el último usa la API/base aisladas. No se ejecutaron de nuevo las253 JVM, Scanner, el proxy de errores ni toda la matrizAPI21/29/34; sus resultados previos se conservan en su propio corte.

HTTP real: premioID7, nombre HU13-real-1795704786359, creado una sola vez. Se reabrió el catálogo y se seleccionó ese mismo ID desde HU14 para músico100 y banda101; se verificó que el otro artista no cambiara en cada etapa. REAL_HTTP.json registra1 POST de creación y2 destinos comprobados. El selector HU14 se abre programáticamente con tipo/ID real: no se presenta como recorrido manual completo desde ArtistDetail.

Dos capturas extraídas e inspeccionadas: real-03-creado.png yreal-05-BAND-premio-seleccionado.png. La primera muestra la confirmación del nombre creado; el catálogo es desplazable y no todos los registros aparecen simultáneamente. La segunda muestra el premio nuevo seleccionado para banda101 y fecha01/05/2020.

## APK y entorno

APKlocal app-develop-6f52aa4-local3001-debug.apk, SHA256 e2f8031b99211ae5cd45821c77b70c0d5093591835b534e679cf0acfb8aa7243. Versión0.4.0/versionCode5 heredados; URL10.0.2.2:3001. No se considera candidato oficial ni release nueva.

Después de actualizar develop aparecieron29 archivos locales no versionados con sufijo « 2». Se comprobó que cada uno era idéntico byte a byte a su original versionado. Se preservaron fuera del proyecto compilable, bajo duplicados-locales-preservados/, con inventario y SHA256 en DUPLICADOS_PRESERVADOS.json; no se descartó contenido diferente.

Se recompiló después de apartar esas copias. APK y testAPK son exactamente los mismos, por hash, que los que ejecutaron las12 pruebas; por eso no se repitió la escritura real una segunda vez. RECOMPILACION_LIMPIA.json acredita ambos hashes idénticos y árbol local limpio. No se atribuye una causa externa a la aparición de copias sin comprobarla.

## Cierre y pendientes

R05 cerrado con esta ejecución posterior al merge. PR144 está MERGED; no hay que abrir otro ni pasarlo de borrador a listo. El aporte de código HU13 está integrado en develop.

Siguen pendientes la publicación navegable de evidencia Android y la consolidación de perfilamiento/accesibilidad del candidato de entrega. La confirmación general de TalkBack de Hernán permanece registrada; no hay desglose específico de voz150%/horizontal ni capturas finales. Falta revisión detallada HU14/R03 según el plan, sin atribuirla al mero éxito de integración.

No se cerró manualmente #138 ni se publicaron mensajes, wiki, merge adicional o release. main observado1be386e95e2deafb769c9a9bfa5de61a630674fe; se debe coordinar el corte oficial antes de su release.
