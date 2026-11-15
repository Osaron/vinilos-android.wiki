# Seguimiento de memoria y navegación · issue #52

Fecha: 15 de noviembre de 2026. Código `develop` `297bcd3`, AVD Vinilos_API_35 (Android 15). `ArtistDetailPerformanceTest`: 1/1 prueba aprobada, 20 ciclos de catálogo a detalle y regreso, repositorio en memoria, sin red ni carga de imágenes. El test incluye interacción y espera de Espresso; no mide únicamente renderizado.

| Muestra | PSS | Heap Java |
|---|---:|---:|
| Inicio | 90 861 KB | 4 360 KB |
| Ciclo 10 | 90 468 KB | 5 300 KB |
| Ciclo 20 | 100 287 KB | 6 186 KB |

Medianas de interacción: 31 ms en ciclos 1–10 y 36 ms en ciclos 11–20. El PSS creció 9 426 KB y el heap Java 1 826 KB entre las muestras inicial y final. Son muestras de una sola ejecución; por sí solas no identifican una fuga ni su causa. [Log](logcat-hu04.txt) y [resultado de prueba](resultado.xml).

La medición anterior del 14 de noviembre en el mismo AVD, commit `c325766`, registró PSS 83 619→99 496 KB, heap 4 472→6 114 KB y medianas 37/31 ms. Las ejecuciones no controlan todas las condiciones del proceso. Además, usan repositorio simulado y no ejecutan el mapeo de respuesta trasladado a `Dispatchers.Default` en PR #104. Por ello, **no permiten atribuir una mejora o regresión al PR #104**, ni afirmar que el problema de memoria esté solucionado.

El PR #104 ya está integrado y su prueba unitaria comprueba el uso del dispatcher inyectado para mapeo de detalle de artista y coleccionista. El diagnóstico de heap previo halló una referencia desde el hilo de instrumentación, no una fuga demostrada de producción. El issue #52 debe permanecer abierto: falta evidencia atribuible antes/después para optimizaciones o retenciones y completar cualquier evidencia atribuible antes/después que el equipo considere necesaria. Según la aclaración de Hernán, el profesor indicó realizar las pruebas en emulador; no se exige teléfono físico.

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

## Pendiente para cierre completo de #52

- Investigar con profiler o muestras de heap adicionales la causa del incremento repetido; no se identificó un defecto de producción concreto para corregir.
- Si se afirma mejora de rendimiento de #104, diseñar una medición comparable que ejecute el mapeo real antes/después; la prueba actual lo sustituye por un repositorio simulado.
- Conciliar con el equipo las referencias antiguas a teléfonos físicos. Hernán informó que el profesor indicó usar emuladores; las mediciones de esta tarea se realizan en emulador.

## Muestra adicional después de esperar

En una ejecución diagnóstica adicional (1/1 aprobada) se agregó una espera de 5 segundos después de la medición del ciclo 20, seguida de otra solicitud de GC y espera de 300 ms. PSS: 80 235 KB al inicio, 99 680 KB inmediatamente después de los ciclos y 82 320 KB tras esperar; heap Java: 4 480 → 6 170 → 4 286 KB. La reducción en esta ejecución es compatible con liberación diferida; no prueba la ausencia de fugas en general ni identifica todos los objetos liberados. El orden de las líneas en el log refleja que la medición demorada se imprimió antes de imprimir el resumen de 20 ciclos. Se guardan código temporal, XML y registros `diagnostico-espera.*` y `logcat-espera.txt`.
