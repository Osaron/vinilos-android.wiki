# Matriz de evidencias del MVP · W8

Corte del 21 de noviembre de 2026. La [release v0.4.0-w8](Corte-de-Vinilos-0.4.0-W8) se publicó desde `main` en `6d64f34`, con el mismo árbol de código que compiló y probó la [CI del PR #127](https://github.com/Osaron/vinilos-android/actions/runs/44919003898).

## Regresión instrumentada por historia

Los conteos se verificaron en los HTML de `android-test-reports-api-21`, `android-test-reports-api-29` y `android-test-reports-api-34` de esa ejecución. Cada API registró 49 casos ejecutados en las suites de esta tabla, con cero fallos y cero omisiones. Los casos compartidos de álbumes se cuentan una vez. Las suites usan datos controlados y prueban los recorridos de interfaz. Las validaciones contra BackVynils tienen ejecuciones independientes.

| Historia | Suites en el reporte | Casos por API | Recorrido comprobado |
|---|---|---:|---|
| [HU01 · Catálogo de álbumes](HU01-Consultar-catálogo-de-álbumes) | `AlbumCatalogTest` | 3 | Mostrar y buscar álbumes, seleccionar por ID, manejar vacío y reintentar. |
| [HU02 · Detalle de álbum](HU02-Consultar-la-información-detallada-de-un-álbum) | `AlbumDetailTest` | 4 | Mostrar los datos y canciones del álbum correcto, volver al catálogo y reintentar ante un fallo. |
| HU01 y HU02 · Casos compartidos | `AlbumEstadosYNavegacionTest` | 8 | Comprobar carga, búsqueda, retorno al catálogo, selección entre varios álbumes y conservación del detalle al rotar. |
| [HU03 · Catálogo de artistas](HU03-Consultar-el-listado-de-artistas) | `ArtistCatalogTest` | 4 | Buscar, seleccionar por tipo e ID, rotar y comprobar estados vacíos, sin resultados y error. |
| [HU04 · Detalle de artista](HU04-Consultar-la-información-detallada-de-un-artista) | `ArtistDetailNavigationTest`, `ArtistDetailPerformanceTest` | 8 | Abrir músico o banda por tipo e ID, conservar el detalle al rotar, cancelar una carga, reintentar y medir ciclos de navegación. |
| [HU05 · Catálogo de coleccionistas](HU05-Consultar-listado-de-coleccionistas) | `CollectorCatalogTest` | 4 | Buscar y seleccionar por ID, rotar y comprobar estados vacíos, sin resultados y error. |
| [HU06 · Detalle de coleccionista](HU06-Consultar-la-información-detallada-de-coleccionista) | `CollectorDetailNavigationTest` | 2 | Abrir el detalle correcto, conservar la búsqueda al volver y reintentar ante un fallo. |
| [HU07 · Crear álbum](HU07-Crear-un-álbum) | `CreateAlbumNavigationTest`, `CreateAlbumValidacionesYErroresTest` | 7 | Crear y actualizar el catálogo, cancelar, validar campos, recuperar el borrador tras un fallo y evitar envíos duplicados. |
| [HU08 · Asociar canción con un álbum](HU08-Asociar-tracks-con-un-álbum) | `TrackFormTest`, `AddTrackAlbumSelectionTest`, `AddTrackEnvioTest` | 9 | Validar y conservar el borrador, seleccionar el álbum, guardar, refrescar el detalle y comprobar los estados de envío. |
| **Total** | | **49** | **Cero fallos y cero omisiones en las suites enumeradas.** |

## Validación del corte posterior a la publicación

El 22 de noviembre, develop integró perfilamiento de HU09 y HU10, revisión de accesibilidad del MVP y el nuevo ícono. El árbol del commit `f915d34` coincide con el del merge de prueba `52ffb79` compilado en la [CI del PR #129](https://github.com/Osaron/vinilos-android/actions/runs/45063258773). Pasaron build, Lint y la matriz instrumentada de API 21, 29 y 34. [Perfilamiento HU09/HU10](https://github.com/Osaron/vinilos-android/pull/128) · [Ícono de la app](https://github.com/Osaron/vinilos-android/pull/130).

Sobre `f915d34`, la [regresión de Hernán](Regresión-Hernán-develop-22nov) documenta 22 pruebas con repositorios controlados y tres recorridos adicionales con BackVynils aislado para HU06, HU08 y HU09 en API 35. El paquete de CI del corte posterior es candidato de revisión. La [release publicada](Corte-de-Vinilos-0.4.0-W8) sigue correspondiendo al PR #127.

## Evidencias complementarias y pendientes

- **BackVynils.** La [regresión de HU08](HU08-Regresión-Sprint-3-Hernán) documenta guardado real en el álbum elegido en un corte anterior. En la matriz ordinaria del #127 se omitieron los casos que requieren un backend real. El APK publicado de W7 (0.4.1, código 6) se instaló en API 21, cargó cinco álbumes desde BackVynils y abrió el detalle de «Buscando América». Repetir el recorrido con el APK definitivo de W8. [Prueba de instalación W7](Corte-de-Vinilos-0.4.0-W8#avance-w7-publicado).
- **Accesibilidad.** El [Acta 06](Actas-de-reunión#acta-06--cierre-del-sprint-2-semana-6) enlaza evidencia previa de HU05 con TalkBack. Las ampliaciones tienen evidencia de [Accessibility Scanner en HU09](HU09-Accessibility-Scanner-Hernán) y [TalkBack en HU12](HU12-Conservar-foco-TalkBack). El [análisis de accesibilidad del Sprint 3](Sprint-3-‐-Análisis-de-accesibilidad) ya reúne el inventario del MVP, la revisión automática de 13 pantallas y los escaneos manuales de 16 pantallas y estados. Esa evidencia corresponde al corte posterior en develop.
- **Desempeño.** HU04 tiene una prueba instrumentada de navegación en el corte final. El [informe de perfilamiento HU04 y HU06](Perfilamiento-HU04-y-HU06-issue-52) identifica los cortes previos, el entorno y el alcance de las mediciones. Queda consolidar escenarios y resultados para el resto del MVP.
- **Exploración.** La [evidencia de calidad de HU12](HU12-Calidad-en-emulador) documenta exploración de esa ampliación. Queda identificar y enlazar un reporte de reconocimiento aleatorio y reunir la exploración sistemática por historia para el MVP.

[Artefactos de prueba del Sprint 3](Sprint-3-‐-Artefactos-de-prueba) · [Estrategia de pruebas](Sprint-3-‐-Estrategia-de-pruebas)

## Preparación de la entrega definitiva de W8

Comparación del 22 de noviembre entre `main` (`1be386e`) y `develop` (`f915d34`). El código de la app, las pruebas y la configuración de CI coinciden entre ambas puntas. El diff directo contiene dos archivos: `README.md` y `app/build.gradle.kts`. Una simulación de merge señaló conflictos en ambos. Para la integración, conservar la documentación vigente de `main` y fijar un código de versión superior a 6 si se publica un nuevo APK. Las ocho HU del MVP y las ampliaciones HU09, HU10 y HU12 ya están integradas en el código de ambas ramas. [Comparación de código](https://github.com/Osaron/vinilos-android/compare/1be386e..f915d34).

| Bloque de la rúbrica | Evidencia disponible | Pendiente para W8 |
|---|---|---|
| Prácticas ágiles | [Acta W7 con captura](Actas-de-reunión#evidencia-de-la-semana-7), retrospectiva de Sprint 2, releases y prueba del APK W7. | Cerrar el acta W8 y verificar acceso del evaluador y estado de la coevaluación final en Coursera. |
| Documentación | Arquitectura, estrategia, estimación y velocidad de Iteración 2, microoptimizaciones y análisis de accesibilidad en la wiki. | Consolidar perfilamiento por HU del MVP e identificar entorno, corte, recorrido y resultados de cada medición. |
| Diseño y construcción | Código del MVP y ampliaciones en ambas ramas, README de compilación, integración con BackVynils y evidencias de accesibilidad. | Actualizar las referencias del README con la versión que el equipo escoja para distribuir. |
| Calidad | Regresión del MVP en API 21, 29 y 34 y validaciones con BackVynils y Accessibility Scanner en cortes identificados arriba. | Enlazar reconocimiento aleatorio y exploración sistemática del MVP. Asociar los defectos reproducibles a issues. Ejecutar CI sobre el corte final y repetir instalación, catálogo y detalle con el APK descargado. |

[Requisitos de Coursera](Requisitos-Coursera-Sprint-3-verificados) · [Plan y evidencias del Sprint 3](Sprint-3) · [Actas](Actas-de-reunión)

[Perfilamiento, exploración sistemática y reconocimiento aleatorio del MVP](Perfilamiento-y-exploración-del-MVP-W8).


## Aporte HU13 · 26 de noviembre

HU13 integrada en develop6f52aa4 mediante PR144. [Validación postmerge y perfilamiento medido](HU13-Validacion-y-perfilamiento-Hernan) · [Matriz de accesibilidad, evidencias y límites](Matriz-de-accesibilidad-W8-Hernan). El APK oficial y la regresión del candidato final siguen por confirmar; los cortes anteriores se conservan como antecedentes.
