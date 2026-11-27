# Sprint 3

**Historias de usuario del sprint:** HU05, HU06, HU08 · **HU acumuladas al cierre:** 8

**Historias adicionales (ampliación del MVP):** HU09 y HU10 (Óscar), HU12 (Tibisay) · **HU acumuladas con las adicionales:** 11

El [corte 0.4.0 W8](Corte-de-Vinilos-0.4.0-W8) reúne el resultado de la CI, la release publicada, la descarga del APK y la comprobación pendiente de instalación.

## Subsecciones

- [Plan de cierre y reparto de W8](Plan-de-cierre-W8)

- [Acta de planeación de la semana 7](Actas-de-reunión#acta-07--planeación-del-sprint-3-semana-7)

- [[Historias de usuario|Sprint 3 ‐ Historias de usuario]]
- [[Diseño arquitectónico|Sprint 3 ‐ Diseño arquitectónico]]
- [[Estrategia de pruebas|Sprint 3 ‐ Estrategia de pruebas]]
- [[Artefactos de prueba|Sprint 3 ‐ Artefactos de prueba]]
- [[Análisis de accesibilidad|Sprint 3 ‐ Análisis de accesibilidad]]: revisión de todas las historias con Accessibility Scanner y prueba automática en la CI (PR #129, issues #131–#136)
- [[Retrospectiva|Sprint 3 ‐ Retrospectiva]]
- [Gráfica de velocidad y estimación](Estimación-y-velocidad-de-la-Iteración-3)
- [[Reporte de perfilamiento|Sprint 3 ‐ Reporte de perfilamiento]]: arranque, tiempos por historia, memoria, fluidez y Monkey, con gráficas y datos
- [[Microoptimizaciones y buenas prácticas|Sprint 3 ‐ Microoptimizaciones y buenas prácticas]]: memoria, ANR y accesibilidad
- [Resultados de pruebas en el repositorio](https://github.com/Osaron/vinilos-android/blob/develop/docs/resultados-pruebas-w8.md): E2E, reconocimiento y perfilamiento

- [Validación independiente de Hernán: HU09 y regresión HU06/HU08](https://github.com/Osaron/vinilos-android/wiki/HU09-Validaci%C3%B3n-de-Hern%C3%A1n): corrección de selector PR #118, recorrido HU09 con backend aislado y 11 pruebas de regresión con dobles.
- [HU08 real y regresión conjunta de Hernán](https://github.com/Osaron/vinilos-android/wiki/HU08-Regresi%C3%B3n-Sprint-3-Hern%C3%A1n): guardado real en develop y 22 pruebas con dobles del PR #119, con versiones diferenciadas.

[Integración y regresión HU09/HU10/HU12](Integración-Sprint-3-HU09-HU10-HU12) · [Calidad HU12 en emulador](HU12-Calidad-en-emulador)

- [Revisión de accesibilidad HU09 · Hernán](https://github.com/Osaron/vinilos-android/wiki/HU09-Accesibilidad-Hern%C3%A1n): fuente normal/ampliada, errores, horizontal y foco; diagnóstico posterior de TalkBack enlazado al final.

[HU12 · Recorrido con TalkBack en emulador](HU12-TalkBack-en-emulador)

## Validación de Hernán ·20nov

- [Corte integrado4575bd2:22+2 pruebas aprobadas](Corte-integrado-Hernán-20nov).
- [TalkBackHU09: salida real y límites pendientes](HU09-TalkBack-Hernán).
- [Consigna/rúbricaW7-W8 y bloqueo de fechas](Requisitos-Coursera-Sprint-3-verificados).

[HU12 · Corrección de conservación del foco con TalkBack](HU12-Conservar-foco-TalkBack)

- [ScannerHU09 · Hernán ·21nov](HU09-Accessibility-Scanner-Hernán): descripción duplicada corregida enPR#125; cinco escaneos posteriores sin sugerencias,5/5 regresiónHU09 aprobadas. Integrado en develop mediante PR #125. Los escaneos corresponden a HU09.

- [Regresión integrada deHernán ·22nov](Regresión-Hernán-develop-22nov): developf915d34,168JVM ejecutadas sinfallos(7opt-inomitidas),22/22condobles y3/3HTTP realesHU06/HU08/HU09,con7capturas ySQL. No correspondealAPKpublicadov0.4.0-w8.


## Aporte HU13 · 26 de noviembre

HU13 integrada en develop6f52aa4 mediante PR144. [Validación postmerge y perfilamiento medido](HU13-Validacion-y-perfilamiento-Hernan) · [Matriz de accesibilidad, evidencias y límites](Matriz-de-accesibilidad-W8-Hernan). El APK oficial y la regresión del candidato final siguen por confirmar; los cortes anteriores se conservan como antecedentes.


[Revisión HU14 por Hernán y corrección de confirmación de fecha, PR146](HU14-Revision-Hernan-W8). Corte base6f52aa4 yfix943dd29 separados; CI aprobada enAPI21/29/34 ybackend real; PR146 fusionado en developcc75082;29JVM y8API35 postmerge aprobadas.


[HU13: prototipo integrado desde selección de rol, con capturas y recorridos comprobados](HU13-Prototipo-integrado-W8). Actualización de Figma 26 nov; no modifica el APK.
