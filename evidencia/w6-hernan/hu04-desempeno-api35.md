# Diagnóstico de memoria HU04 · API 35

En AVD `Vinilos_API_35`, Android 15, se ejecutaron 20 ciclos de listado → detalle → regreso con repositorio determinista en memoria, sin red ni imágenes. Tras solicitar recolección de basura y esperar cinco segundos, permanecía accesible una de 20 instancias de `ArtistDetailFragment`; ninguna de las 20 vistas seguía accesible.

Se analizó un volcado con Shark 2.14: la ruta más corta a la única instancia restante partía de una variable local del hilo `InstrumentationThread`, usado por la prueba. El analizador fue configurado para tratar la clase como candidata, por lo que su etiqueta automática no demuestra una fuga. El resultado no descarta otros escenarios. [Análisis de heap](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-hernan/analisis-heap-hu04.txt) · [registro de prueba](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-hernan/logcat-heap-api35.log).

La medición de Hernán se realizó en un emulador, según su decisión de trabajo; no acredita dispositivos físicos. No se cambió código de producción.
