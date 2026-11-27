# Historias adicionales de Vinilos · W8

El backlog del equipo registra HU01–HU10 y HU12. Para ampliar el alcance, se propone incorporar HU11, HU13, HU14 y HU15. La numeración y el alcance se cotejaron con el catálogo de otro equipo del curso y con las rutas de BackVynils. Validar la redacción y los roles con el enunciado oficial antes de cerrar la aceptación. El estado inicial era diseño; el seguimiento siguiente y las actualizaciones fechadas distinguen los avances de cada historia.

| Historia | Necesidad | Flujo para Figma | Criterios de aceptación |
|---|---|---|---|
| HU11 · Agregar un álbum a un coleccionista | Como coleccionista quiero asociar un álbum del catálogo a mi colección para mantenerla actualizada. | Detalle del coleccionista activo → Agregar álbum → buscar y elegir álbum → completar datos → guardar → volver a la colección. | Solo se edita la colección activa. Se identifican álbumes ya asociados. Se valida precio y estado. El álbum aparece tras recargar. Si falla, se conserva la selección y el borrador. |
| HU13 · Crear premios | Como coleccionista quiero registrar un premio para tenerlo disponible al reconocer a un artista. | Catálogo de premios → Crear premio → nombre, descripción y organización → guardar → catálogo actualizado. | Campos requeridos y espacios en blanco validados. Se bloquea el envío mientras guarda. El premio creado queda seleccionable en HU14. Si falla, se conserva el formulario. |
| HU14 · Agregar un premio a un artista | Como coleccionista quiero registrar qué premio recibió un artista y cuándo. | Detalle de músico o banda → Agregar premio → elegir premio → indicar fecha → guardar → regresar al detalle. | El premio y la fecha son obligatorios. Se conserva el artista y su tipo incluso al rotar. Tras guardar y recargar, se muestra el reconocimiento en el artista correcto. Verificar comportamiento de asociaciones repetidas con el backend. |
| HU15 · Agregar un álbum a un artista | Como coleccionista quiero asociar un álbum existente a un músico o banda para completar su discografía. | Detalle de músico o banda → Agregar álbum → buscar y elegir → confirmar → discografía actualizada. | Se preserva tipo e ID del artista, se excluyen álbumes asociados y el álbum elegido aparece al volver a consultar la discografía. |

## Diseño técnico

Reutilizar los detalles de HU04 y HU06, el álbum del catálogo de HU01 y el selector de coleccionista activo. Mantener la estructura Fragment → ViewModel → Repository → Service Adapter. Transportar los identificadores en los argumentos de navegación y conservar selección, filtros y borradores durante la recreación de la pantalla. Actualizar el detalle desde el backend después del guardado. Si el resultado de una escritura es incierto, consultar primero el estado remoto antes de ofrecer repetirla.

| HU | Contrato identificado en el código de BackVynils |
|---|---|
| HU11 | GET /collectors/{collectorId}/albums y POST /collectors/{collectorId}/albums/{albumId}. El DTO contiene price y status (Active o Inactive). |
| HU13 | GET /prizes y POST /prizes con name, description y organization. |
| HU14 | POST /prizes/{prizeId}/musicians/{musicianId} o /prizes/{prizeId}/bands/{bandId}, con premiationDate. Comprobado con una instancia aislada: la fecha se envía como `yyyy-MM-dd` ([detalle](#hu14--implementación-y-pruebas)). |
| HU15 | GET /musicians/{id}/albums o /bands/{id}/albums y POST a la ruta del tipo de artista con el ID del álbum al final. |

## Prototipo y pruebas

Agregar cuatro flujos en el [Figma del equipo](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI), reutilizando los componentes y las pantallas de detalle. Preparar estados de carga, vacío, error, envío y éxito. En los formularios, anunciar errores con TalkBack y devolver el foco al detalle tras guardar. Comprobar que el texto ampliado conserve acceso a las acciones.

1. HU11: dos coleccionistas y dos álbumes de prueba. Asociar a uno, recargar y comprobar que el otro no cambió.
2. HU13: intentar un envío vacío, corregirlo y comprobar que el premio se puede recuperar tras reabrir el catálogo.
3. HU14: crear o seleccionar un premio y asignarlo con fecha a un músico y a una banda de prueba. Verificar cada asociación por tipo e ID.
4. HU15: asociar un álbum a un músico y a una banda. Recargar ambos detalles, confirmar persistencia y verificar que otro artista no cambió.
5. En las cuatro historias, probar rotación, regreso, fallo de red, doble toque y recorrido con TalkBack. Ejecutar las rutas reales en BackVynils aislado y la regresión de CI en API 21, 29 y 34.

Orden propuesto: HU11 y HU13 pueden avanzar en paralelo. HU14 usa premios existentes o los creados por HU13. HU15 puede reutilizar el selector de álbum de HU11. Integrar con PR, pruebas y evidencia por historia antes de incluirlas en el APK final.

[Backlog del equipo](Backlog-de-producto) · [Catálogo de referencia del otro equipo](https://github.com/misw-is-aplicaciones-moviles/MobileVynils/wiki/Backlog-de-Producto)

## Seguimiento por historia

| HU | Historia, criterios y contrato | Prototipo HTML | Figma del equipo | Código y PR | Pruebas y evidencias |
|---|---|---|---|---|---|
| [HU11 · #140](https://github.com/Osaron/vinilos-android/issues/140) | [Contrato y flujo](https://github.com/Osaron/vinilos-android/blob/28e2d93/docs/HU11-album-coleccion.md) | Disponible | Pendiente | [PR #145](https://github.com/Osaron/vinilos-android/pull/145) integrado en `develop` (`28e2d93`) | [CI y prueba de guardado](#hu11--implementación-y-pruebas) |
| [HU13 · #138](https://github.com/Osaron/vinilos-android/issues/138) | Contrato HTTP comprobado; rol/acuerdo de equipo pendientes | Disponible | [Flow 12](https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2445&starting-point-node-id=154-2445&scaling=scale-down) · [catálogo](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2474) · [formulario](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2500) | [PR144](https://github.com/Osaron/vinilos-android/pull/144) integrado en develop6f52aa4 | [Pruebas, perfilamiento e integración con HU14](HU13-Validacion-y-perfilamiento-Hernan); [accesibilidad y límites](Matriz-de-accesibilidad-W8-Hernan) |
| [HU14 · #139](https://github.com/Osaron/vinilos-android/issues/139) | Criterios y contrato verificados ([detalle](#hu14--implementación-y-pruebas)) | Disponible | [Flow 11 · HU14](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI): frames `HU14-01` a `HU14-08` | [PR #143](https://github.com/Osaron/vinilos-android/pull/143) fusionado en `develop` (revisó Hernán) · [Corrección #146](https://github.com/Osaron/vinilos-android/pull/146) integrada (`cc75082`) | ESC-53 a ESC-59, 27 unitarias, backend real y accesibilidad ([resultados](#hu14--implementación-y-pruebas)) |
| [HU15 · #141](https://github.com/Osaron/vinilos-android/issues/141) | Criterios y contrato verificados ([detalle](#hu15--implementación-y-pruebas)) | Disponible | [Flow 10](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=126-2): [discografía](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=126-2) · [agregar](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=126-70) · [agregado](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=126-149) | [PR #142](https://github.com/Osaron/vinilos-android/pull/142) integrado en `develop` (`1ff9bd9`) | ESC-46 a ESC-52, 24 unitarias, backend real y accesibilidad ([resultados](#hu15--implementación-y-pruebas)) |

Para cerrar cada historia, confirmar alcance y rol con el enunciado, estimar en el tablero, publicar los enlaces de Figma, vincular el PR revisado, ejecutar las pruebas y registrar resultados de API real, accesibilidad y desempeño. Tras integrar, asociar el commit y las evidencias al APK de W8 que las incluya.

## HU11 · Implementación y pruebas

La HU11 reutiliza el selector de HU15 desde el detalle del coleccionista activo. En Android 5.0, el primer guardado del corte corregido confirmó el álbum y lo mostró al regresar al detalle. La consulta de BackVynils verificó una sola asociación, el precio y el estado, además de que la segunda colección conservó sus datos.

Los 11 chequeos del PR pasaron. El reporte de la prueba instrumentada `guardaDesdeElDetalleYRecargaLaColeccionActiva` registra el resultado aprobado con BackVynils aislado. [Ejecución](https://github.com/Osaron/vinilos-android/actions/runs/45918996889) · [Reporte descargable](https://github.com/Osaron/vinilos-android/actions/runs/45918996889/artifacts/15164011717).

En el candidato 0.4.2 del [PR #148](https://github.com/Osaron/vinilos-android/pull/148), la prueba de guardado y recarga de la colección activa volvió a pasar con BackVynils aislado. [Reporte del corte](https://github.com/Osaron/vinilos-android/actions/runs/45921780317/artifacts/15164766364).

Queda el enlace específico de HU11 en Figma. TalkBack se comprobó sobre el candidato del PR #148. La release oficial se registra en el cierre W8 de esta página. [Plan de pruebas](https://github.com/Osaron/vinilos-android/blob/28e2d93/docs/HU11-plan-pruebas.md).

## HU15 · Implementación y pruebas

Responsable: Óscar ([@Osaron](https://github.com/Osaron)). Rama `feature/HU15-album-artista`, commit `b0574b5`, [PR #142](https://github.com/Osaron/vinilos-android/pull/142) hacia `develop`.

**Flujo:** Detalle de músico o banda → **+ Agregar álbum** (visible con coleccionista activo, como HU12) → buscar por nombre o intérprete → elegir → confirmar → vuelve al detalle con el aviso "Álbum agregado a la discografía." y la discografía recargada.

**Hallazgo en BackVynils y decisión de contrato.** La ruta prevista arriba, `POST /bands/{id}/albums/{albumId}`, reemplaza los intérpretes del álbum (`album.performers = [band]`): asociar una banda borraría a los músicos o bandas que ya tenía. Por eso la app usa las rutas del lado del álbum, que agregan sin borrar:

| Acción | Ruta usada |
|---|---|
| Leer discografía | `GET /musicians/{id}/albums/` · `GET /bands/{id}/albums/` |
| Asociar | `POST /albums/{albumId}/musicians/{id}` · `POST /albums/{albumId}/bands/{id}` |

**Selector compartido con HU11.** `AlbumPicker` y `view_album_picker.xml` (paquete `ui/albums/picker`) excluyen los álbumes ya asociados, filtran sin tildes por nombre o intérprete y ofrecen opciones de 48 dp con descripción completa para TalkBack, sin perder el foco al filtrar.

| Caso | Prueba | Qué verifica |
|---|---|---|
| ESC-46 | `ArtistAlbumFlowTest` | Sin coleccionista activo no aparece **+ Agregar álbum** |
| ESC-47 | `ArtistAlbumFlowTest` | Músico: buscar, elegir, rotar (conserva búsqueda y selección), confirmar y ver el aviso en el detalle |
| ESC-48 | `ArtistAlbumFlowTest` | Banda: la asociación usa la ruta de bandas con su ID |
| ESC-49 | `ArtistAlbumFlowTest` | Error de red al cargar: mensaje y **Reintentar** |
| ESC-50 | `ArtistAlbumFlowTest` | Cancelar la confirmación (botón en español) no envía nada |
| ESC-51 | `ArtistAlbumFlowTest` | Si todos los álbumes ya están asociados se muestra el estado vacío |
| ESC-52 | `ArtistAlbumFlowTest` | Accessibility Test Framework sobre la pantalla, sin ERROR |
| Unitarias | `AlbumPickerTest` (3) · `ArtistAlbumServiceAdapterTest` (8, MockWebServer) · `ArtistAlbumViewModelTest` (13) | Filtro y exclusión, rutas por tipo, validación de la respuesta, un solo envío, consulta antes de reenviar si se pierde la respuesta |
| Backend real | `ArtistAlbumBackendRealTest` + workflow `artist-albums-real.yml` | Contra BackVynils aislado: tras asociar solo cambia la discografía del artista elegido; álbum inexistente responde 404 |

**Resultados locales (22 nov, Pixel 6 API 34 a 320×640):** 24/24 unitarias, suite instrumentada completa con 97 pruebas y 0 fallos (6 omitidas por requerir backend real), lint sin errores. La CI del PR (API 21, 29 y 34 y backend real) queda enlazada en el [PR #142](https://github.com/Osaron/vinilos-android/pull/142/checks).

## HU14 · Implementación y pruebas

La corrección de HU14 comprueba que la fecha confirmada por BackVynils coincida con la elegida. La regresión pasó en API 21, 29 y 34, y la suite de HU14 con BackVynils real registró 5 de 5 pruebas aprobadas. [CI Android](https://github.com/Osaron/vinilos-android/actions/runs/45869895654) · [Backend real](https://github.com/Osaron/vinilos-android/actions/runs/45869895690).

Responsable: Donaldo ([@gandaraco](https://github.com/gandaraco)). Rama `feature/HU14-premio-artista`, commits `a648622` y `a5bfc1a`, [PR #143](https://github.com/Osaron/vinilos-android/pull/143) fusionado en `develop` el 25 de noviembre (commit `f5cf482`), con revisión de Hernán. Documento técnico: [`docs/HU14-asignar-premio.md`](https://github.com/Osaron/vinilos-android/blob/develop/docs/HU14-asignar-premio.md).

**Flujo:** Detalle de músico o banda → sección **Premios** (nombre · organización · fecha) → **+ Agregar premio** (visible con coleccionista activo, como HU12 y HU15) → elegir un premio existente → **Elegir fecha** en el calendario del sistema, sin fechas futuras → **Asignar premio** → vuelve al detalle con el aviso "Premio asignado." y los premios recargados. Diseño en el [Figma del equipo](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI), Flow 11, frames `HU14-01` a `HU14-08`.

**Contrato comprobado con BackVynils aislado** (commit `7178f83`) **y decisiones:**

| Acción | Ruta usada |
|---|---|
| Catálogo de premios | `GET /prizes` |
| Premios del artista | `GET /musicians/{id}` · `GET /bands/{id}` (`performerPrizes` trae solo ID y fecha; la app cruza con `/prizes` para mostrar el nombre) |
| Asignar | `POST /prizes/{prizeId}/musicians/{id}` · `POST /prizes/{prizeId}/bands/{id}` con `{"premiationDate":"yyyy-MM-dd"}` |

| Hallazgo en el backend | Decisión en la app |
|---|---|
| Con `dd/MM/yyyy` guarda otra fecha sin avisar (lee mes/día); sin fecha responde 500 | Se envía siempre `yyyy-MM-dd` y se muestra `dd/MM/yyyy`; el botón exige premio y fecha |
| Repetir el mismo envío crea dos entregas | Se leen los premios del artista antes de enviar y se bloquea el mismo premio con la misma fecha; otra fecha sí se permite |
| El `POST` no valida el tipo: acepta un ID de banda en la ruta de músicos | La lectura previa por la ruta del tipo responde 404 y evita el envío |
| Si se pierde la respuesta, no se sabe si guardó | Se vuelve a leer al artista para confirmar antes de ofrecer el reintento; no hay reintento automático |

**Integración con HU13:** el selector usa solo `id`, `name` y `organization` de `GET /prizes`, así que un premio creado en HU13 aparece sin cambios. Integración posterior comprobada el26nov sobre develop6f52aa4: premioID7 creado por HU13 y asignado al músico100 y banda101; el otro artista no cambió. El selector se abrió programáticamente, sin acreditar recorrido manual completo desde ArtistDetail. [Evidencia](HU13-Validacion-y-perfilamiento-Hernan).

| Caso | Prueba | Qué verifica |
|---|---|---|
| ESC-53 | `ArtistPrizeFlowTest` | Sin coleccionista activo se ven los premios, pero no **+ Agregar premio** |
| ESC-54 | `ArtistPrizeFlowTest` | Músico: elegir premio y fecha, rotar (conserva el borrador), asignar y ver el aviso en el detalle |
| ESC-55 | `ArtistPrizeFlowTest` | Banda: la asignación usa su tipo y su ID |
| ESC-56 | `ArtistPrizeFlowTest` | Un error al guardar conserva premio y fecha, y el reintento guarda |
| ESC-57 | `ArtistPrizeFlowTest` | No permite repetir el mismo premio con la misma fecha |
| ESC-58 | `ArtistPrizeFlowTest` | Fallo de red al cargar: mensaje y **Reintentar** |
| ESC-59 | `ArtistPrizeFlowTest` | Accessibility Test Framework sobre el formulario y los premios del detalle, sin ERROR |
| Unitarias | `AssignPrizeViewModelTest` (15) · `ArtistPrizeServiceAdapterTest` (12, MockWebServer) | Premio y fecha obligatorios, fecha futura rechazada, un solo envío con doble toque, borrador tras recrear, rutas por tipo, validación de la confirmación, sin reintento automático |
| Backend real | `ArtistPrizeBackendRealTest` (5) + workflow `artist-prizes-real.yml` | Contra BackVynils aislado: tras asignar a un músico y a una banda solo cambian los premios del artista elegido; premio inexistente responde 404; un ID de otro tipo responde 404 en la lectura |

**Resultados.** Local (24 nov): 234 unitarias sin fallos (15 omitidas por requerir backend real), las 5 de backend real aprobadas contra una instancia aislada y lint sin errores; sin emulador local, las instrumentadas se ejecutaron en la CI. CI del PR sobre `a5bfc1a` (25 nov), todo aprobado: [Android](https://github.com/Osaron/vinilos-android/actions/runs/45615401614) con las pruebas instrumentadas en API 21, 29 y 34, [HU14 Backend real](https://github.com/Osaron/vinilos-android/actions/runs/45615401559), [HU03 Backend real](https://github.com/Osaron/vinilos-android/actions/runs/45615401635) y [Portada HTTPS real](https://github.com/Osaron/vinilos-android/actions/runs/45615401841). La primera corrida falló en `ArtistDetailNavigationTest` porque la sección Premios dejaba el álbum fuera de pantalla; la prueba ahora se desplaza hasta el álbum.

**Pendiente:** recorrido manual con TalkBack y texto ampliado, recorrido manual completo desde el detalle y evidencia sobre el APK final que incluya la historia. La integración HTTP con HU13 ya está documentada el26nov.

Referencias del proceso anterior: [Diseño UX/UI del MVP](Diseño-UX-UI) · [Matriz de regresión HU01–HU08](Matriz-de-evidencias-del-MVP-W8) · [Integración HU09, HU10 y HU12](Integración-Sprint-3-HU09-HU10-HU12) · [Artefactos de calidad](Sprint-3-‐-Artefactos-de-prueba).

## Reparto propuesto para W8

Cada responsable lleva su historia desde la estimación y el flujo en Figma hasta Kotlin, PR, pruebas con BackVynils aislado, accesibilidad y evidencia en la wiki. Los responsables son una propuesta de planificación.

| Responsable | Historia | Tarea de cierre | Revisa |
|---|---|---|---|
| Tibisay | HU11 · Álbum para una colección. Preparar el selector reutilizable con Óscar. | Coordinar acta W8, captura y enlaces de entregables en la wiki. | HU15 |
| Hernán | HU13 · Crear premio. Entregar el catálogo de premios y alinear su contrato con Donaldo. | Consolidar perfilamiento y resultados de accesibilidad del corte final. | HU14 |
| Donaldo | HU14 · Asignar premio a músico o banda, con fecha. Usar premios existentes para comenzar. | Coordinar CI, tag, SHA-256 y publicación del APK final desde main. | HU13 |
| Óscar | HU15 · Álbum para la discografía de músico o banda. Reutilizar el selector con Tibisay. | Coordinar exploración sistemática, reconocimiento aleatorio e instalación del APK publicado. | HU11 |

Primero validar criterios y producir los cuatro flujos en Figma. HU11 y HU15 comparten diseño del selector; HU13 y HU14 comparten el contrato de premios. Después abrir un PR por historia a develop, hacer revisión cruzada y ejecutar regresión sobre el candidato. Para el cierre, confirmar el alcance integrado, publicar desde main y verificar el APK descargado. El MVP obligatorio debe pasar su regresión aunque alguna ampliación todavía esté en revisión.

## Estado del cierre

Las ocho historias del MVP y las ampliaciones HU09 a HU15 están en la [release oficial v0.4.2-w8](https://github.com/Osaron/vinilos-android/releases/tag/v0.4.2-w8), commit `e0747b3` de `main`. El [PR #151](https://github.com/Osaron/vinilos-android/pull/151) pasó ocho chequeos, incluida la matriz Android API 21, 29 y 34 y las pruebas contra BackVynils real. Se descargó el [APK oficial](https://github.com/Osaron/vinilos-android/releases/download/v0.4.2-w8/vinilos-v0.4.2-w8-debug.apk) y se comprobó su firma y SHA-256 `d33f2910b3dbc62d8fd19d398e4d994d29b96e9570658d2d8c1a6a5c437a1bde`.

| Tarjeta | Estado | Evidencia o pendiente |
|---|---|---|
| [HU15 · #141](https://github.com/Osaron/vinilos-android/issues/141) | Cerrada | Figma, PR #142, recorridos instrumentados, accesibilidad automatizada y [BackVynils en el corte final](https://github.com/Osaron/vinilos-android/actions/runs/45921780347). |
| [HU14 · #139](https://github.com/Osaron/vinilos-android/issues/139) | Abierta | Implementación y regresión aprobadas. Queda el recorrido manual desde el detalle con TalkBack y texto ampliado en el APK de entrega. |
| [HU13 · #138](https://github.com/Osaron/vinilos-android/issues/138) | Abierta | Figma, código y confirmación manual de TalkBack documentados. Queda ratificar el rol y completar la evidencia de anuncios de error y éxito, texto ampliado y orientación horizontal. |
| [HU11 · #140](https://github.com/Osaron/vinilos-android/issues/140) | Abierta | Guardado y recarga aprobados con BackVynils. En el candidato de CI del PR #148 se verificaron búsqueda, foco, selección, precio y guardado con TalkBack en Android 17. Tibisay confirmó que la voz se escuchó con claridad. Queda el flujo específico de HU11 en Figma. |

En HU12, #92–#95 están cerradas. #91 queda pendiente de confirmación de la revisión de diseño y #121 de verificar el anuncio mediante escucha humana. [Evidencias de HU12](Sprint-3-‐-Artefactos-de-prueba).

El equipo confirmó el envío de la entrega final de Móviles en Coursera. La reunión y su captura quedaron en el [Acta 08](Actas-de-reunión#acta-08--entrega-final-de-vinilos-semana-8). La prueba manual de Android 17 corresponde al candidato del PR #148. Al intentar instalar el APK oficial sobre ese candidato, Android rechazó la actualización por diferencia de firmas. Los resultados del APK de cierre y su CI están en las notas de la release oficial.

W7 se entregó con acceso del evaluador confirmado. [Checklist W7](Requisitos-Coursera-Sprint-3-verificados#avance-esperado-w7).


## Revisión cruzada HU14 · Hernán · 26nov2026

R03 ejecutada:27 pruebas JVM y7 recorridos API35 del corte integrado aprobados. Se detectó una confirmación de fecha incompleta mediante respuesta simulada; la corrección y2 pruebas nuevas están en [PR146](https://github.com/Osaron/vinilos-android/pull/146), conCI aprobada enAPI21/29/34 ybackend real;fusionado en developcc75082 yvalidado después delmerge. [Informe de revisión y evidencias](HU14-Revision-Hernan-W8). La corrección está integrada en la release oficial documentada arriba.
