Reporte del perfilamiento de Vinilos en la Iteración 3, con gráficas, datos originales y análisis. Sigue el protocolo de la [estrategia de pruebas, sección 4](Sprint-3-%E2%80%90-Estrategia-de-pruebas#4-análisis-de-desempeño). Responsable de la consolidación: Óscar Rondón. Datos originales en [`docs/resultados/w8`](https://github.com/Osaron/vinilos-android/tree/develop/docs/resultados/w8) y resumen en [`docs/resultados-pruebas-w8.md`](https://github.com/Osaron/vinilos-android/blob/develop/docs/resultados-pruebas-w8.md).

## Entorno

| Elemento | Valor |
|---|---|
| Código | `develop` `28e2d93` (HU01–HU15), igual en código a la release v0.4.2-w8 |
| Dispositivo | Emulador Pixel 6, Android 14 (API 34), en Windows; gráficos por software. Las mediciones de HU12 incluyen además API 21 |
| Backend | BackVynils local con los datos iniciales |
| Herramientas | `adb shell am start -W`, `dumpsys meminfo`, `dumpsys gfxinfo`, Monkey y pruebas instrumentadas con cronómetro (`CommentsFavoritesPerformanceTest`, `ArtistDetailPerformanceTest`, pruebas de HU12 y HU13) |

No hay dispositivos físicos. Los valores absolutos describen este emulador; sirven para comparar recorridos y detectar fugas o bloqueos, no para fijar el desempeño en un teléfono.

## 1. Arranque en frío (PERF-01)

![Arranque en frío](https://raw.githubusercontent.com/Osaron/vinilos-android/develop/docs/graficas/perf-arranque-frio.png)

| Arranques | Mediana | Mínimo | Máximo | Primero |
|---:|---:|---:|---:|---:|
| 10 | **2414 ms** | 1951 ms | 3023 ms | 2504 ms |

`TotalTime` mide desde el toque del ícono hasta el primer fotograma del catálogo, con `am force-stop` antes de cada arranque. Las 10 terminaron con `Status: ok`. El valor incluye crear el proceso y la `Application` en un emulador sin aceleración de GPU. La medición es anterior al [PR #149](https://github.com/Osaron/vinilos-android/pull/149), que crea los clientes de red al primer uso (`by lazy`) en lugar de al arrancar. [Datos](https://github.com/Osaron/vinilos-android/blob/develop/docs/resultados/w8/arranque-frio.txt).

## 2. Tiempo de respuesta por historia

![Tiempos de respuesta](https://raw.githubusercontent.com/Osaron/vinilos-android/develop/docs/graficas/perf-tiempos-respuesta.png)

| Recorrido | Mediana | Fuente |
|---|---:|---|
| HU09 · abrir detalle de álbum con comentarios (20 ciclos) | 43 ms | [PR #128](https://github.com/Osaron/vinilos-android/pull/128), [artefactos](Sprint-3-%E2%80%90-Artefactos-de-prueba) |
| HU09 · publicar → comentario visible (10 ciclos) | 65 ms | PR #128 |
| HU10 · estado de favoritos listo (20 ciclos) | 37 ms | PR #128 |
| HU10 · agregar favorito → confirmación | 32 ms | PR #128 |
| HU13 · abrir catálogo de premios (10 veces) | 80,5 ms (máx. 94,9) | [Validación de Hernán](HU13-Validacion-y-perfilamiento-Hernan) |
| HU13 · crear premio → visible (10 veces) | 79,4 ms (máx. 112,3) | Validación de Hernán |
| HU12 · abrir selector de músicos, API 21 / API 34 | 300 / 349 ms | [Calidad de HU12](HU12-Calidad-en-emulador) |

**Análisis.** Todo lo que depende de la app sin red queda por debajo de 100 ms, el umbral a partir del cual el usuario percibe espera. HU12 mide de punta a punta con la sincronización de Espresso (espera de inactividad), por eso es más alto y no es comparable directamente. No hay tendencia a empeorar entre la primera y la segunda mitad de los ciclos.

## 3. Memoria

![Memoria](https://raw.githubusercontent.com/Osaron/vinilos-android/develop/docs/graficas/perf-memoria.png)

| Recorrido | PSS inicio | Después de los ciclos | Final | Heap Java |
|---|---:|---:|---:|---|
| HU04 · 100 aperturas del detalle de artista | 83,9 MB | 104,6 MB | **85,2 MB** tras espera y GC | — |
| HU09 · 20 aperturas + 10 comentarios | 73,6 MB | 145,9 MB | 132,1 MB | 4,1 → 6,7 MB |
| HU10 · 20 aperturas + agregar | 86,1 MB | 91,6 MB | 90,7 MB | 5,2 → 6,5 MB |
| HU12 · 10 ciclos, API 34 | 81,3 MB | — | 83,3 MB | — |
| HU13 · 20 ciclos | 94,8 MB | 93,5 MB | **88,2 MB** tras GC | — |
| Monkey · 2 × 500 eventos | — | 81,9 / 80,1 MB | **79,1 MB** en reposo | 11,5 MB |

**Análisis.**
- **Sin fugas observables.** Tras 100 aperturas del detalle de artista el PSS vuelve a 85 MB (+1,3 MB sobre el inicio) después del GC. Después de 1000 eventos aleatorios la app queda en 79 MB en reposo, por debajo de lo que tenía al final de cada corrida de Monkey. `meminfo` reporta 1 actividad y 2 `ViewRootImpl`: no quedan pantallas retenidas.
- **El salto de HU09 (+58 MB) es calentamiento del proceso**, no de la historia: es la primera prueba del proceso y absorbe carga de clases, JIT y cachés de dibujo. Su heap Java solo sube 2,7 MB, y HU10, con el proceso ya caliente, sube 4,6 MB.
- El heap Java se mantiene entre 4 y 12 MB en todos los recorridos; el resto del PSS es memoria nativa de dibujo y del motor de ejecución.

## 4. Fluidez

![Fotogramas durante Monkey](https://raw.githubusercontent.com/Osaron/vinilos-android/develop/docs/graficas/perf-fotogramas-monkey.png)

| Semilla | Fotogramas | Percentil 50 | Percentil 90 | Percentil 99 |
|---|---:|---:|---:|---:|
| 20261122 | 154 | 81 ms | 200 ms | 1000 ms |
| 20261123 | 249 | 81 ms | 150 ms | 750 ms |

**Análisis.** `gfxinfo` reporta el percentil 50 de GPU en 4950 ms y casi todos los fotogramas como "Slow issue draw commands": el emulador dibuja por software, así que el porcentaje de fotogramas lentos (89–93 %) refleja el entorno, no la app. Casi todos los fotogramas lentos se deben a la emisión de comandos de dibujo (135 de 154 y 230 de 249), no al hilo principal ("Slow UI thread": 39 y 80). Lo importante para el usuario es que no hubo ningún ANR con Monkey cambiando de pantalla, rotando y escribiendo sin pausa. La red, el JSON y el mapeo corren en `Dispatchers.IO` y `Dispatchers.Default` ([microoptimizaciones](Sprint-3-%E2%80%90-Microoptimizaciones-y-buenas-pr%C3%A1cticas)).

## 5. Robustez

| Ejecución | Cierres | ANR |
|---|---:|---:|
| Regresión en CI (API 21, 29 y 34), PR #148 y #149 | 0 | 0 |
| 131 instrumentadas en Pixel 6 API 34 | 0 | 0 |
| Monkey 2 × 500 eventos | 0 | 0 |

## Conclusiones

1. La app responde en menos de 100 ms en los recorridos medidos sin red y no muestra crecimiento sostenido de memoria tras ciclos repetidos ni tras 1000 eventos aleatorios.
2. El arranque en frío (2,4 s de mediana) es el valor más alto. En el emulador sin GPU domina la creación del proceso. Desde el PR #149 los clientes de red se crean al primer uso; conviene repetir la medición sobre ese corte para cuantificar el efecto.
3. La fluidez no se puede juzgar con el emulador por software; queda como limitación declarada.
4. No se encontraron defectos de desempeño que requieran issue en esta iteración.

[← Volver a Sprint 3](Sprint-3)
