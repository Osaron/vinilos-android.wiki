# Perfilamiento y exploración del MVP · W8

## Recorridos por historia

Usar el APK candidato de W8 en API 21 y repetir en API 34 cuando esté disponible. Registrar la versión y SHA-256, API, escala de fuente, backend y datos iniciales. Ejecutar las escrituras contra una base de prueba aislada y verificar el resultado al reabrir el detalle.

| HU | Exploración sistemática y resultado esperado | Medición de desempeño |
|---|---|---|
| HU01 · Catálogo de álbumes | Buscar un término con coincidencias, otro sin resultados y limpiar la búsqueda. El catálogo recupera la lista completa. | Tiempo hasta la primera lista visible y hasta el resultado del filtro. |
| HU02 · Detalle de álbum | Abrir dos álbumes distintos, girar la pantalla y volver al catálogo. Título y canciones corresponden al álbum seleccionado. | Tiempo desde el toque hasta el detalle visible. |
| HU03 · Catálogo de artistas | Buscar un músico y una banda, borrar el filtro y reintentar después de un error de red controlado. Cada resultado abre el artista elegido. | Tiempo hasta el listado inicial y hasta el resultado del filtro. |
| HU04 · Detalle de artista | Alternar músico y banda. Salir durante una carga y comprobar que la respuesta tardía no reabre el detalle. | Tiempo hasta datos visibles y PSS antes y después de 20 ciclos de apertura y retorno. |
| HU05 · Catálogo de coleccionistas | Buscar un nombre, rotar, probar una búsqueda sin coincidencias y limpiar. Se conserva el filtro al girar y se recupera la lista al limpiarlo. | Tiempo hasta la lista inicial y hasta el resultado del filtro. |
| HU06 · Detalle de coleccionista | Abrir desde una lista filtrada, verificar el nombre y los datos del seleccionado, y volver. La búsqueda sigue activa. | Tiempo hasta los datos visibles y PSS tras ciclos repetidos. |
| HU07 · Crear álbum | Enviar con un campo requerido vacío, corregirlo y guardar un álbum identificable. Reabrir el catálogo y verificar que aparece una sola vez. | Tiempo desde el envío válido hasta confirmación visible. |
| HU08 · Asociar canción | Elegir un álbum de prueba, corregir una duración inválida y guardar. Reabrir el álbum elegido y otro para verificar que la canción quedó en el primero. | Tiempo desde el envío válido hasta la canción visible en el detalle. |
| HU15 · Álbum para un artista (ampliación W8) | Con coleccionista activo, asociar un álbum a un músico y otro a una banda buscando sin tildes. Cancelar una vez la confirmación, rotar con la búsqueda escrita y reabrir ambos detalles: el álbum aparece solo en la discografía elegida y los demás intérpretes del álbum se conservan. | Tiempo desde la confirmación hasta el aviso "Álbum agregado a la discografía." en el detalle. |

Para latencias, registrar por separado la primera carga y diez repeticiones con la app ya abierta. Informar mediana y máximo de las repeticiones, con datos comparables y el mismo emulador. Cuando se mida memoria, registrar PSS inicial, final y después de una espera fija, además de la cantidad de ciclos. Para HU07 y HU08 usar registros nuevos en cada repetición. Registrar ANR o cierres observados junto con el log y el issue correspondiente. Un resultado sin incidentes solo describe esa ejecución.

## HU13 · medición del 26 de noviembre

Corte develop6f52aa4, API35, HTTP real local aislado. Primera apertura645.25 ms;10 aperturas mediana80.46/máximo94.94 ms;10 creaciones mediana79.41/máximo112.32 ms;20 ciclos, PSS94 814→93 473→88 173 KB tras espera5 s/GC. Se registró1 fallo del GET auxiliar final y verificación posterior separada; no se presenta el diagnóstico como completamente aprobado. [Informe, datos originales, entorno y límites](HU13-Validacion-y-perfilamiento-Hernan). No reemplaza las mediciones pendientes del APK oficial en API21/34.

## Mediciones localizadas

- **HU04.** En API 35, con repositorio en memoria, el diagnóstico de 100 ciclos pasó de 83 857 KB de PSS inicial a 104 611 KB en el ciclo 100 y a 85 223 KB después de una espera de cinco segundos y otra solicitud de GC. El informe también conserva la medición sintética del mapeo. [Informe y registros](Perfilamiento-HU04-y-HU06-issue-52).
- **HU06.** El mismo informe verifica el despacho del trabajo del adaptador y contiene pruebas de navegación. La medición sintética de duración se hizo en el adaptador de artista. Sigue pendiente medir la latencia y el PSS propios del recorrido de coleccionista. [Informe y registros](Perfilamiento-HU04-y-HU06-issue-52).
- **HU01–HU03, HU05, HU07 y HU08.** La matriz documenta regresión funcional. Queda registrar las mediciones comparables de la tabla para cada una. [Matriz W8](Matriz-de-evidencias-del-MVP-W8).
- **Ampliaciones.** HU09/HU10 tienen pruebas de perfilamiento en el PR #128. HU12 tiene mediciones de apertura y PSS en API 21 y 34, con fuente al 100 % y 130 %. [PR #128](https://github.com/Osaron/vinilos-android/pull/128) · [Mediciones de HU12](HU12-Calidad-en-emulador).

## Reconocimiento aleatorio

Ejecutar Android Monkey limitado al paquete de Vinilos en un emulador de prueba con BackVynils aislado. Usar semillas fijas 20261122 y 20261123, 500 eventos por semilla e intervalo de 200 ms. Registrar eventos completados, cierres, ANR y última pantalla observada. Repetir cualquier fallo con la misma semilla y documentar un recorrido manual si se identifica. Conservar la salida de Monkey y el fragmento de logcat de esa ejecución.

## Estado

Quedan por ejecutar y registrar el reconocimiento aleatorio, la exploración sistemática completa y las mediciones pendientes sobre el candidato definitivo. La prueba publicada de W7 acredita arranque, carga del catálogo y apertura del detalle en API 21. [Prueba del APK W7](Corte-de-Vinilos-0.4.0-W8#avance-w7-publicado).

**Actualización 26 de noviembre (Óscar):** el reconocimiento aleatorio ya se ejecutó sobre `develop` `28e2d93` en un emulador Pixel 6 API 34 con BackVynils: semillas 20261122 y 20261123, **500/500 eventos cada una, 0 cierres, 0 ANR** y ningún error de la app en logcat. También se midieron 10 arranques en frío (mediana 2414 ms), la memoria al terminar (79–82 MB de PSS) y los fotogramas. Salidas originales en [`docs/resultados/w8`](https://github.com/Osaron/vinilos-android/tree/develop/docs/resultados/w8) · [Reporte de perfilamiento](Sprint-3-‐-Reporte-de-perfilamiento) · [Resultados en el repositorio](https://github.com/Osaron/vinilos-android/blob/develop/docs/resultados-pruebas-w8.md).
