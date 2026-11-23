# Historias adicionales de Vinilos · W8

El backlog del equipo registra HU01–HU10 y HU12. Para ampliar el alcance, se propone incorporar HU11, HU13, HU14 y HU15. La numeración y el alcance se cotejaron con el catálogo de otro equipo del curso y con las rutas de BackVynils. Validar la redacción y los roles con el enunciado oficial antes de cerrar la aceptación. Las cuatro historias están en diseño.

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
| HU14 | POST /prizes/{prizeId}/musicians/{musicianId} o /prizes/{prizeId}/bands/{bandId}, con premiationDate. Comprobar lectura y formato de fecha con una instancia aislada antes de fijar el DTO Android. |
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
| [HU11 · #140](https://github.com/Osaron/vinilos-android/issues/140) | Diseño inicial | Disponible | Pendiente | Pendiente | Casos previstos |
| [HU13 · #138](https://github.com/Osaron/vinilos-android/issues/138) | Diseño inicial | Disponible | Pendiente | Pendiente | Casos previstos |
| [HU14 · #139](https://github.com/Osaron/vinilos-android/issues/139) | Diseño inicial | Disponible | Pendiente | Pendiente | Casos previstos |
| [HU15 · #141](https://github.com/Osaron/vinilos-android/issues/141) | Diseño inicial | Disponible | Pendiente | Pendiente | Casos previstos |

Para cerrar cada historia, confirmar alcance y rol con el enunciado, estimar en el tablero, publicar los enlaces de Figma, vincular el PR revisado, ejecutar las pruebas y registrar resultados de API real, accesibilidad y desempeño. Tras integrar, asociar el commit y las evidencias al APK de W8 que las incluya.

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

- **W7:** entrega y acceso del evaluador confirmados por el equipo. Acta 07, retrospectiva, gráfica, coevaluación y APK probado documentados en el [checklist W7](Requisitos-Coursera-Sprint-3-verificados#avance-esperado-w7).
- **Código integrado:** HU01–HU08 y ampliaciones HU09, HU10 y HU12. Se cerraron los tickets #92–#95 de servicio, selección, estados y pruebas de HU12. El #91 conserva pendiente la confirmación de revisión del diseño. El #121 registra la corrección del foco y las pruebas del sintetizador; queda verificar el anuncio mediante escucha humana. [Evidencias de HU12](Sprint-3-‐-Artefactos-de-prueba).
- **W8 pendiente:** ejecutar y documentar las pruebas finales, cerrar el Acta 08, completar las actividades de Coursera y verificar el APK definitivo. Las cuatro ampliaciones nuevas están en TO-DO en el [tablero](https://github.com/users/Osaron/projects/2/views/1).
