Detalle de las microoptimizaciones del código y de las buenas prácticas aplicadas en Vinilos para **memoria**, **evitar ANR** y **accesibilidad**, con el archivo donde se ve cada una y la evidencia que la respalda. Complementa [Microoptimizaciones del Sprint 2](Microoptimizaciones-Sprint-2), el [reporte de perfilamiento](Sprint-3-%E2%80%90-Reporte-de-perfilamiento) y el [análisis de accesibilidad](Sprint-3-%E2%80%90-An%C3%A1lisis-de-accesibilidad).

## 1. Microoptimizaciones realizadas

| # | Microoptimización | Antes | Después | Dónde | Evidencia |
|---|---|---|---|---|---|
| M1 | **Un solo cliente HTTP** | `VinilosApplication` creaba **15 `OkHttpClient` y 15 `Retrofit`**, uno por servicio. Cada `OkHttpClient` trae su pool de conexiones, su `Dispatcher` con pool de hilos y su caché de TLS | **1 `OkHttpClient`** base y **2 `Retrofit`** (lectura y escritura sin reintento). Las variantes se derivan con `newBuilder()`, que comparte hilos y conexiones; un solo `GsonConverterFactory` | [`VinilosApplication.kt`](https://github.com/Osaron/vinilos-android/blob/develop/app/src/main/java/co/edu/uniandes/vinilos/VinilosApplication.kt) · [PR #149](https://github.com/Osaron/vinilos-android/pull/149) | Respuesta a "Clientes HTTP duplicados" de la calificación de W6. Regresión completa en CI API 21, 29 y 34 |
| M2 | **Red, JSON y mapeo en `Dispatchers.IO`** | Las corrutinas se lanzaban en `viewModelScope` (hilo principal) y dependían de que Retrofit cambiara de hilo; la validación y el mapeo de DTOs corrían en el hilo principal | Los 22 métodos de los repositorios remotos y `CollectorAlbumRepository` usan `withContext(Dispatchers.IO)` mediante `DataDispatchers.onIo`; el dispatcher es sustituible en pruebas | [`DataDispatchers.kt`](https://github.com/Osaron/vinilos-android/blob/develop/app/src/main/java/co/edu/uniandes/vinilos/data/DataDispatchers.kt) · [PR #149](https://github.com/Osaron/vinilos-android/pull/149) | `DataDispatchersTest` comprueba que el servicio corre en el hilo de E/S. Respuesta a "Faltan corrutinas por ajustar el dispatcher" |
| M3 | Mapeo pesado en `Dispatchers.Default` | El detalle de artista y coleccionista se transformaba en el hilo principal | `withContext(Dispatchers.Default)` en los adaptadores de detalle | [PR #104](https://github.com/Osaron/vinilos-android/pull/104) | 30 respuestas de 5000 álbumes: 27 ms en el hilo principal antes, 0 ms después ([informe](Perfilamiento-HU04-y-HU06-issue-52)) |
| M4 | Listas con `ListAdapter` + `DiffUtil` | — | Los catálogos de álbumes, artistas y coleccionistas solo redibujan las filas que cambian al filtrar | `AlbumAdapter`, `ArtistAdapter`, `CollectorAdapter` | Búsquedas sin recrear la lista; fluidez en el [reporte](Sprint-3-%E2%80%90-Reporte-de-perfilamiento) |
| M5 | Selector de álbumes que **reutiliza las vistas** | Recrear todas las opciones en cada tecla | `AlbumOptionsRenderer` conserva las vistas si los IDs no cambian; filtra con texto normalizado una sola vez por consulta | [`AlbumPicker.kt`](https://github.com/Osaron/vinilos-android/blob/develop/app/src/main/java/co/edu/uniandes/vinilos/ui/albums/picker/AlbumPicker.kt) (HU11, HU15) | Menos asignaciones al escribir y TalkBack no pierde el foco (ESC-47, ESC-52) |
| M6 | Cliente de imágenes con TLS heredado **solo en API 21–24** | — | Coil usa su cliente por defecto; el certificado ISRG Root X1 se agrega solo donde falta | `VinilosApplication.newImageLoader`, `LegacyImageTls.kt` | Portadas en API 21 ([informe](https://github.com/Osaron/vinilos-android/blob/develop/docs/portadas-api21.md)) |
| M7 | `SharedPreferences` perezoso y escritura con `apply()` | — | El almacén del coleccionista activo se crea al primer uso y guarda en segundo plano | `ActiveCollectorStore.kt` | No bloquea el arranque ni el hilo principal al elegir coleccionista |
| M8 | Lint | Advertencias de accesibilidad y configuración | 0 errores; `LabelFor` resuelto en el selector de HU15 | [Informe Lint](https://github.com/Osaron/vinilos-android/blob/develop/docs/lint-sprint2.md) | `lintDebug` sin errores el 26 de noviembre |

## 2. Buenas prácticas para el consumo de memoria

| Práctica | Cómo se aplica | Dónde |
|---|---|---|
| Un solo cliente HTTP y un solo convertidor JSON | M1 | `VinilosApplication` |
| Sin referencias a vistas fuera del ciclo de vida | El `binding` es una variable local de `onViewCreated` y nunca un campo del fragmento; los adaptadores de lista se sueltan en `onDestroyView` | Todos los fragmentos; `PrizeCatalogFragment`, `AssignPrizeFragment`, `AddTrackFragment` |
| ViewModel sin `Context` ni vistas | El estado es un `StateFlow` inmutable; los ViewModel reciben repositorios por constructor | `ui/**/**ViewModel.kt` |
| Recolección atada al ciclo de vida | `viewLifecycleOwner.repeatOnLifecycle(STARTED)` detiene la recolección cuando la pantalla no se ve | 15 fragmentos |
| Cancelación de trabajo al salir | `viewModelScope` cancela las peticiones al cerrar la pantalla; una respuesta tardía no reabre el detalle | Detalles de artista y coleccionista |
| Estado mínimo para rotación | `SavedStateHandle` guarda solo IDs y texto de búsqueda, no listas completas | 12 ViewModel |
| Listas eficientes | `RecyclerView` + `ListAdapter` + `DiffUtil` (M4) | Catálogos |
| Imágenes asíncronas con caché | Coil descarga, reduce y guarda en caché las portadas fuera del hilo principal | Catálogo y detalle |
| Verificación de fugas | 20 a 100 ciclos de abrir y cerrar detalle: el PSS vuelve al nivel inicial tras GC | [Reporte de perfilamiento](Sprint-3-%E2%80%90-Reporte-de-perfilamiento) |

## 3. Buenas prácticas para evitar ANR

| Práctica | Cómo se aplica | Dónde |
|---|---|---|
| Nada de red en el hilo principal | Retrofit con funciones `suspend` y `withContext(Dispatchers.IO)` (M2) | Repositorios remotos |
| Trabajo de CPU en `Dispatchers.Default` | Mapeo de detalles grandes (M3) | Adaptadores de detalle |
| Dispatchers inyectables | `DataDispatchers.io` y `mappingDispatcher` se sustituyen en pruebas para verificar el hilo | `DataDispatchersTest`, `DetailMappingDispatcherTest` |
| Corrutinas con alcance | Solo `viewModelScope` y `lifecycleScope`; no se usa `GlobalScope`, `runBlocking`, `Thread.sleep` ni `AsyncTask` en el código de la app | `app/src/main` |
| Tiempo límite de red | `callTimeout` de 20 s: un backend que no responde termina en error con **Reintentar**, nunca en una pantalla congelada | Cliente HTTP |
| Un solo envío | Los formularios ignoran el doble toque mientras envían y consultan antes de reenviar si se perdió la respuesta | HU07, HU08, HU09, HU11, HU13, HU14, HU15 |
| Escrituras sin reintento automático | El cliente de escritura no reintenta para no duplicar registros | `writeApi` |
| Disco en segundo plano | `SharedPreferences.apply()` (M7) | `ActiveCollectorStore` |
| Verificación | 0 ANR en la regresión de CI, en las mediciones y en las 1000 acciones de Monkey | [Reporte de perfilamiento](Sprint-3-%E2%80%90-Reporte-de-perfilamiento) |

## 4. Buenas prácticas de accesibilidad

| Práctica | Cómo se aplica |
|---|---|
| Nombre para cada control | `contentDescription` en imágenes y botones de ícono; descripciones completas en filas de lista ("Seleccionar álbum X, de Y") |
| Etiquetas enlazadas | `labelFor` entre etiqueta y campo; sin texto de ayuda duplicado |
| Encabezados | `accessibilityHeading` en los títulos de pantalla y sección para navegar por encabezados con TalkBack |
| Anuncios de estado | Regiones `accessibilityLiveRegion="polite"` para cargando, error, vacío y "guardado" |
| Objetivos táctiles | Mínimo 48 dp en botones, opciones y filas |
| Texto escalable | Tamaños en `sp`; pantallas revisadas con fuente al 130 % y en horizontal |
| Contraste | Texto de ayuda `#666666` (5,5:1) desde API 22 y botones secundarios con borde (7:1) |
| Errores por campo | El mensaje dice a qué campo pertenece ("Nombre: Este campo es obligatorio.") |
| Foco conservado | Al volver de un selector el foco regresa al control que lo abrió (HU12) |
| Idioma | Todos los textos en `strings.xml`, incluidos los botones de diálogos ("Cancelar") |
| Verificación continua | `AppAccessibilityTest` revisa todas las pantallas en cada CI con Accessibility Test Framework |

[← Volver a Sprint 3](Sprint-3)
