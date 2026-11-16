# Seguimiento de memoria y navegación · issue #52

Fecha: 15 de noviembre de 2026. Código `develop` `297bcd3`, AVD Vinilos_API_35 (Android 15). `ArtistDetailPerformanceTest`: 1/1 prueba aprobada, 20 ciclos de catálogo a detalle y regreso, repositorio en memoria, sin red ni carga de imágenes. El test incluye interacción y espera de Espresso; no mide únicamente renderizado.

| Muestra | PSS | Heap Java |
|---|---:|---:|
| Inicio | 90 861 KB | 4 360 KB |
| Ciclo 10 | 90 468 KB | 5 300 KB |
| Ciclo 20 | 100 287 KB | 6 186 KB |

Medianas de interacción: 31 ms en ciclos 1–10 y 36 ms en ciclos 11–20. El PSS creció 9 426 KB y el heap Java 1 826 KB entre las muestras inicial y final. Son muestras de una sola ejecución; por sí solas no identifican una fuga ni su causa. [Log](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-hernan/issue-52-297bcd3/logcat-hu04.txt) y [resultado de prueba](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-hernan/issue-52-297bcd3/resultado.xml).

La medición anterior del 14 de noviembre en el mismo AVD, commit `c325766`, registró PSS 83 619→99 496 KB, heap 4 472→6 114 KB y medianas 37/31 ms. Las ejecuciones no controlan todas las condiciones del proceso. Además, usan repositorio simulado y no ejecutan el mapeo de respuesta trasladado a `Dispatchers.Default` en PR #104. Por ello, **no permiten atribuir una mejora o regresión al PR #104**, ni afirmar que el problema de memoria esté solucionado.

El PR #104 ya está integrado y su prueba unitaria comprueba el uso del dispatcher inyectado para mapeo de detalle de artista y coleccionista. El diagnóstico de heap previo halló una referencia desde el hilo de instrumentación, no una fuga demostrada de producción. En el momento de esta primera medición quedaba pendiente ampliar el diagnóstico de memoria y medir el mapeo real; los resultados posteriores se incluyen más abajo. Según la aclaración de Hernán, el profesor indicó realizar las pruebas en emulador; no se exige teléfono físico.

## Tres repeticiones adicionales en el mismo AVD

El 15 de noviembre se repitió la misma prueba en tres procesos separados, con el mismo commit y 20 ciclos cada una (3/3 aprobadas). Se solicitó GC y se esperaron 300 ms en cada muestra; esto no garantiza recolección completa.

| Ejecución | PSS inicio → ciclo 10 → ciclo 20 (KB) | Heap Java inicio → ciclo 10 → ciclo 20 (KB) | Mediana ciclos 1–10 / 11–20 (ms) |
|---|---|---|---|
| 1 | 84 114 → 89 997 → 99 513 | 4 464 → 5 236 → 6 170 | 28 / 31 |
| 2 | 83 966 → 89 890 → 99 542 | 4 508 → 5 236 → 6 182 | 33 / 37 |
| 3 | 84 083 → 90 058 → 99 538 | 4 368 → 5 236 → 6 158 | 39 / 33 |

Los aumentos observados se repiten en estas condiciones, pero la medición no identifica objetos retenidos ni demuestra una fuga. En el análisis previo con referencias débiles, tras espera y GC quedaron 0 vistas y 1 fragmento accesible; su ruta observada salía de una variable local del hilo de instrumentación. No descarta fugas en otros recorridos o condiciones. Los logs, XML y comandos se guardan en `repeticiones/`.

## Corrutinas, navegación y cancelación

En el mismo commit se ejecutaron siete pruebas JVM (dispatcher y ViewModels de artista/coleccionista), 7/7 aprobadas. La prueba de dispatcher usa MockWebServer y comprueba que los dos adaptadores despachan su mapeo; no mide su duración. Nueve pruebas de navegación en API 35 pasaron, entre ellas salir del detalle de artista durante carga, que comprueba la cancelación y que una respuesta posterior no reemplaza el catálogo. Los tests de navegación usan repositorios simulados. El log y XML se guardan en esta carpeta.

## Relación con la evidencia del equipo

La wiki del equipo atribuye a Firebase Test Lab una corrida sobre `a15f832`, anterior al PR #104: 52 pruebas aprobadas, 5 omitidas y 0 fallidas por dispositivo. La prueba HU04 mostró un aumento de PSS de 4,0 a 8,2 MB y reducción de heap Java después de 20 ciclos en esos equipos. El tipo de entorno de esas ejecuciones está por conciliar con la aclaración de Hernán de que no hay mediciones físicas. Una corrida por configuración; no cubre el cambio #104 y las cinco omitidas requieren backend real. Ver [artefactos del sprint](https://github.com/Osaron/vinilos-android/wiki/Sprint-2-%E2%80%90-Artefactos-de-prueba) y [matriz de Firebase](https://console.firebase.google.com/project/vinilos-android/testlab/histories/bh.6ed53db4f10b9b3a/matrices/6289147636283192484) (requiere acceso al proyecto).

## Pendientes identificados antes de las pruebas adicionales

- Investigar con profiler o muestras de heap adicionales la causa del incremento repetido; no se identificó un defecto de producción concreto para corregir.
- Si se afirma mejora de rendimiento de #104, diseñar una medición comparable que ejecute el mapeo real antes/después; la prueba actual lo sustituye por un repositorio simulado.
- Conciliar con el equipo las referencias antiguas a teléfonos físicos. Hernán informó que el profesor indicó usar emuladores; las mediciones de esta tarea se realizan en emulador.

## Muestra adicional después de esperar

En una ejecución diagnóstica adicional (1/1 aprobada) se agregó una espera de 5 segundos después de la medición del ciclo 20, seguida de otra solicitud de GC y espera de 300 ms. PSS: 80 235 KB al inicio, 99 680 KB inmediatamente después de los ciclos y 82 320 KB tras esperar; heap Java: 4 480 → 6 170 → 4 286 KB. La reducción en esta ejecución es compatible con liberación diferida; no prueba la ausencia de fugas en general ni identifica todos los objetos liberados. El orden de las líneas en el log refleja que la medición demorada se imprimió antes de imprimir el resumen de 20 ciclos. Se guardan código temporal, XML y registros `diagnostico-espera.*` y `logcat-espera.txt`.

## Prueba prolongada de memoria: 100 recorridos

En `develop` `297bcd3`, AVD API 35, se amplió temporalmente `ArtistDetailPerformanceTest` a 100 ciclos y se tomó una muestra cada 20, con GC solicitado y 300 ms de espera por muestra. La prueba terminó aprobada (1/1). PSS en KB: inicio 83 857; ciclo 20 99 612; 40 101 628; 60 103 600; 80 104 828; 100 104 611. Heap Java en KB: inicio 4 416; 20 6 214; 40 6 050; 60 6 146; 80 6 134; 100 6 094. Una segunda muestra inmediata después del ciclo 100 fue PSS 104 479 y heap 5 934 KB. Tras esperar 5 segundos y solicitar otra recolección, PSS fue 85 223 y heap 4 294 KB.

En esta ejecución la memoria cayó cerca del inicio después de la espera. Esto es compatible con liberación diferida en el escenario de prueba; no demuestra ausencia de fugas en general ni identifica los objetos liberados. La prueba usa repositorio en memoria, sin red ni imágenes, y no cubre todos los flujos. El código temporal y los registros están en `diagnostico-100-ciclos.kt`, `diagnostico-100-ciclos.log` y `logcat-100-ciclos.txt`.

## Diagnóstico controlado del dispatcher del mapeo HU04

En el mismo AVD se ejecutó el adaptador real `ArtistDetailServiceAdapter` con un servicio simulado que devuelve 5 000 álbumes sintéticos. Se comparó el adaptador actual inyectando un dispatcher en el hilo principal frente a `Dispatchers.Default`; no es una ejecución del código antiguo ni incluye red, Gson o renderizado. Después de 5 calentamientos por caso, se mapearon 30 respuestas por caso y se midió el tiempo dentro de los bloques despachados:

| Contexto inyectado | Tiempo acumulado de bloques | Tiempo de esos bloques en hilo principal | Tiempo total de la prueba |
|---|---:|---:|---:|
| Principal | 27 ms | 27 ms | 32 ms |
| Default | 25 ms | 0 ms | 31 ms |

La prueba pasó (1/1) y confirma que, en este escenario sintético, el trabajo medido del mapeo se ejecuta fuera del hilo principal con Default. La carga de 5 000 álbumes es artificial y no permite afirmar una mejora de latencia perceptible, ausencia de ANR, ni un porcentaje de mejora de la aplicación. El conteo de dispatcher y las pruebas unitarias cubren también el adaptador de coleccionista, pero esta medición sintética de tiempo solo cubre artista. Código, log y XML: `diagnostico-dispatcher.kt`, `diagnostico-dispatcher.log`, `diagnostico-dispatcher.xml` y `logcat-dispatcher.txt`.

**Alcance del cierre:** los recorridos, revisión de cancelación, mediciones en emulador y documentación de los cambios están registrados. No se identificó una fuga de producción concreta que permitiera justificar una corrección; conviene volver a perfilar si aparecen síntomas en otros flujos o con red e imágenes reales. No se atribuye mejora global de rendimiento al PR #104.


Los [archivos de soporte y registros](https://github.com/Osaron/vinilos-android/wiki/Actas-de-reuni%C3%B3n#evidencia-adicional-de-hern%C3%A1n--issue-52) se complementan con los archivos nombrados en el informe.

[[← Volver a Sprint 2|Sprint 2]]
