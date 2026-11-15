# HU06 y regresión en emulador API 35

Fecha 14 de noviembre de 2026, hora Colombia. AVD `Vinilos_API_35`, Android 15/API 35. Fuentes de aplicación del commit `c325766` (PR #97); el APK debug instalado tiene SHA-256 `4c15e3135d886719defcb30d099c8d8086f94bee483433095ec04a29b0cc5acd`. La prueba instrumentada incluyó un método diagnóstico temporal, retirado luego de la rama.

## Resultado de regresión

Se ejecutaron nueve clases instrumentadas: AlbumCatalogTest, AlbumDetailTest, ArtistCatalogTest, ArtistDetailNavigationTest, CollectorCatalogTest, CollectorDetailNavigationTest, CreateAlbumNavigationTest, CreateAlbumValidacionesYErroresTest y TrackFormTest. **33 pruebas aprobadas, 0 fallos y 0 omitidas**. Ver [resultados XML](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-hernan/resultados-regresion-api35.xml) y [registro Gradle](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-hernan/gradle-regresion-api35.log).

Las pruebas incluyen casos de HU01–HU07 y el formulario aislado de HU08, con los datos y dobles definidos por cada clase. No equivalen a una regresión completa de todas las variantes ni a validación de HU08 extremo a extremo; selección, servicio y envío siguen pendientes de integración. No se utilizó backend real en el diagnóstico HU06 ni se ejecutaron las clases marcadas para backend real.

## Diagnóstico HU06

Se ejecutaron 20 ciclos de selección de coleccionista → detalle → regreso al listado. Los repositorios eran deterministas en memoria y el detalle con ID 100 utilizaba datos de prueba. Se solicitaron recolecciones de basura antes de cada muestra. La [captura](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/images/hu06-detalle-diagnostico-api35.png) muestra ese detalle simulado, no una respuesta del servidor.

| Muestra | PSS | Heap Java |
|---|---:|---:|
| Inicio | 89 378 KB | 5 260 KB |
| Tras 10 ciclos | 90 820 KB | 5 528 KB |
| Tras 20 ciclos | 93 016 KB | 5 919 KB |

Las medianas desde pulsar el botón de detalle hasta observar el título fueron 25 ms para el primer bloque y 26 ms para el segundo. El tiempo incluye interacción/espera de la prueba y usa un repositorio inmediato; no mide latencia real de red ni rendimiento de un teléfono. Las cifras son muestras puntuales del proceso de prueba, no prueban ausencia de fugas. No se inspeccionaron instancias retenidas de HU06 ni se ejecutó en dispositivos físicos. Ver [registro de medición](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-hernan/logcat-hu06-api35.log).
