# Plan de cierre de Vinilos · Semana 8

Fecha límite confirmada en Coursera: **sábado 28 de noviembre de 2026, 11:59 p. m. de Colombia**, para la Entrega de la Iteración 3 y la Reunión de equipo W8. W7 está entregada y su acceso fue confirmado por el equipo. [Cierre W7 y requisitos W8](Requisitos-Coursera-Sprint-3-verificados).

## Alcance y responsables

HU01–HU08 y las ampliaciones HU09, HU10 y HU12 ya están integradas. El siguiente corte debe conservar su regresión. Para las cuatro ampliaciones propuestas, cada persona completa criterios, diseño en Figma, Kotlin, PR, pruebas y evidencia en la wiki.

| Responsable | Historia y tarjeta | Revisión cruzada | Cierre de W8 |
|---|---|---|---|
| Tibisay | [HU11 · Álbum para una colección #140](https://github.com/Osaron/vinilos-android/issues/140) | Óscar | Acta 08, captura y enlaces de la wiki |
| Hernán | [HU13 · Crear premio #138](https://github.com/Osaron/vinilos-android/issues/138) | Donaldo | Perfilamiento y accesibilidad |
| Donaldo | [HU14 · Asignar premio #139](https://github.com/Osaron/vinilos-android/issues/139) | Hernán | CI, release desde main y SHA-256 |
| Óscar | [HU15 · Álbum para un artista #141](https://github.com/Osaron/vinilos-android/issues/141) | Tibisay | Exploración, reconocimiento aleatorio y prueba del APK |

HU11 y HU15 comparten el selector de álbumes. HU13 y HU14 comparten el contrato de premios. Donaldo puede iniciar HU14 con premios existentes. Al preparar este plan los cuatro issues están abiertos y no hay PR abiertos. [Diseño y criterios por historia](Historias-adicionales-W8) · [Tablero](https://github.com/users/Osaron/projects/2/views/1).

**Avance al 23 de noviembre:** HU15 tiene Figma (Flow 10), código y pruebas en el [PR #142](https://github.com/Osaron/vinilos-android/pull/142), en revisión por Tibisay. El selector de álbumes quedó en `ui/albums/picker` para que HU11 lo reutilice. [Resultados de HU15](Historias-adicionales-W8#hu15--implementación-y-pruebas).

**Avance al 25 de noviembre:** HU14 tiene Figma (Flow 11), código y pruebas en el [PR #143](https://github.com/Osaron/vinilos-android/pull/143), fusionado en `develop` con revisión de Hernán y CI aprobada en API 21, 29 y 34 y contra BackVynils aislado. El contrato de premios quedó comprobado para HU13: fecha `yyyy-MM-dd` y lectura previa para no repetir entregas. [Resultados de HU14](Historias-adicionales-W8#hu14--implementación-y-pruebas).

## Fechas internas propuestas

| Fecha | Resultado esperado |
|---|---|
| Lun. 23 | Reunión W8. Confirmar alcance y roles de las historias extra con el enunciado, estimar y acordar el selector y el contrato compartidos. |
| Mar. 24 a mié. 25 | Publicar flujos en Figma y abrir un PR por HU hacia develop, con pruebas y enlaces de evidencia. |
| Jue. 26 | Revisión cruzada y pruebas contra BackVynils aislado. Cerrar qué ampliaciones entran en el candidato según integración y resultados. |
| Vie. 27 | Pasar la regresión del MVP y de las ampliaciones incluidas. Consolidar accesibilidad, perfilamiento y exploración. Preparar la integración a main y verificar la descarga e instalación del APK. |
| Sáb. 28 | Verificar los enlaces de release, APK, reportes y acta desde la wiki. Cerrar las actividades de Coursera antes de las 11:59 p. m. |

## Verificación del corte

- [ ] Integrar los PR aprobados, verificar CI en API 21, 29 y 34 e identificar el commit exacto del corte.
- [ ] Ejecutar recorridos del MVP y de las ampliaciones incluidas, con BackVynils aislado donde corresponda. Registrar exploración, accesibilidad, perfilamiento y hallazgos. [Plan de pruebas](Perfilamiento-y-exploración-del-MVP-W8).
- [ ] Publicar la release definitiva desde main, actualizar el README y registrar el SHA-256. La etiqueta v0.4.0-w8 ya existe y el APK de avance W7 declara código de versión 6. Para un APK superior, elegir un tag nuevo y un código de versión mayor que 6.
- [ ] Descargar el APK publicado, cotejar el hash, instalarlo en API 21 y verificar arranque, catálogo y detalle con BackVynils. [Historial de cortes](Corte-de-Vinilos-0.4.0-W8).

## Acta 08 y Coursera

Para el acta, registrar después de la reunión la fecha y horario reales, asistentes, estado de cada HU, acuerdos de integración, responsables, bloqueos y captura. Publicarla en [Actas de reunión](Actas-de-reunión) y entregar su enlace en [Reunión de equipo W8](https://www.coursera.org/learn/ingenieria-de-software-para-aplicaciones-moviles/assignment-submission/7fBks/reunion-de-equipo-w8).

Cada integrante completa su autoevaluación y las tres coevaluaciones antes de la retrospectiva. Confirmar el estado de la entrega final en la plataforma y el acceso del evaluador a GitHub. El examen final individual abre el 25 de noviembre. [Actividades y plazos en Coursera](Requisitos-Coursera-Sprint-3-verificados#verificación-de-w8-en-coursera).
