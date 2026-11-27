# Estimación y gráfica de velocidad — Iteración 3 · W8

## Burnup de la iteración

![Burnup del Sprint 3: 11 puntos al inicio, 22 el 19 de noviembre y 38 el 26 de noviembre, con la ampliación de 16 puntos de W8](https://raw.githubusercontent.com/Osaron/vinilos-android/develop/docs/graficas/burnup-sprint-3.png)

La línea naranja muestra el alcance: **22 SP del compromiso base** y, desde el 23 de noviembre, **38 SP** con la ampliación de W8 (HU11 5, HU13 3, HU14 5, HU15 3). La tabla siguiente detalla el alcance base; la ampliación está en la sección **Ampliación W8**. La línea escalonada muestra el avance técnico acumulado en hitos comprobables, con fechas de Colombia. Las líneas coinciden cuando todo el alcance base queda integrado. La evidencia disponible permite reconstruir hitos de integración y entrega.

| Hito | SP incorporados al seguimiento | SP acumulados | SP pendientes del alcance base | Evidencia |
|---|---:|---:|---:|---|
| 16 nov · inicio del sprint | 11 de adelantos W6 | 11 | 11 | [Cierre W6](Estimación-y-velocidad-de-la-Iteración-2) · [Planeación W7](Actas-de-reunión#acta-07--planeación-del-sprint-3-semana-7) |
| 19 nov · cierre de la integración en develop | 11 | 22 | 0 | [PR #119](https://github.com/Osaron/vinilos-android/pull/119) |
| 21 nov · primera release del alcance base | 0 | 22 | 0 | [PR #127](https://github.com/Osaron/vinilos-android/pull/127) · [v0.4.0-w8](https://github.com/Osaron/vinilos-android/releases/tag/v0.4.0-w8) |
| 26 nov · corte de cierre W8 | 0 | 22 | 0 | [PR #148](https://github.com/Osaron/vinilos-android/pull/148) · [Acta 08](Actas-de-reunión#acta-08--entrega-final-de-vinilos-semana-8) |

## Puntos por historia

| Historia del alcance base | Planificados (SP) | Integrados en el alcance (SP) | Origen |
|---|---:|---:|---|
| HU05 · Listado de coleccionistas | 3 | 3 | Adelanto W6 |
| HU06 · Detalle de coleccionista | 3 | 3 | Adelanto W6 |
| HU08 · Asociar canciones a un álbum | 5 | 5 | Adelanto W6 |
| HU09 · Comentar un álbum | 3 | 3 | Integración Sprint 3 |
| HU10 · Agregar artistas favoritos | 5 | 5 | Integración Sprint 3 |
| HU12 · Agregar músicos a una banda | 3 | 3 | Integración Sprint 3 |
| **Total del alcance base** | **22** | **22** | **11 SP de adelantos y 11 SP incorporados durante el sprint** |

Los 11 SP de adelantos corresponden al compromiso del Sprint 3 según el [backlog](Backlog-de-producto). Se registran una sola vez porque los 11 SP del Sprint 2 corresponden a HU03, HU04 y HU07. Para interpretar la velocidad, el alcance base entregado suma **22 SP** y el avance desde el punto inicial del Sprint 3 suma **11 SP**. Las ampliaciones W8 HU11, HU13, HU14 y HU15 se integraron al candidato del [PR #148](https://github.com/Osaron/vinilos-android/pull/148) y se registran en [Historias adicionales W8](Historias-adicionales-W8). El total conserva las seis historias con estimaciones documentadas en el compromiso base.

## Ampliación W8 · HU11, HU13, HU14 y HU15

El 23 de noviembre el equipo agregó una historia por integrante. Puntos por analogía con historias ya entregadas: HU11 y HU14 (5) equivalen a HU12 más un formulario con validación (precio y estado; premio y fecha); HU13 y HU15 (3) equivalen a HU12.

| Historia | Responsable | Puntos | Integrada en `develop` (hora de Colombia) | PR |
|---|---|---:|---|---|
| HU15 · Álbum para la discografía de un artista | Óscar | 3 | 23 nov | [#142](https://github.com/Osaron/vinilos-android/pull/142) |
| HU14 · Asignar un premio a un artista | Donaldo | 5 | 25 nov | [#143](https://github.com/Osaron/vinilos-android/pull/143) |
| HU13 · Crear un premio | Hernán | 3 | 26 nov | [#144](https://github.com/Osaron/vinilos-android/pull/144) |
| HU11 · Álbum para una colección | Tibisay | 5 | 26 nov | [#145](https://github.com/Osaron/vinilos-android/pull/145) |
| **Total ampliación** | | **16** | | Release v0.4.2-w8 · [PR #148](https://github.com/Osaron/vinilos-android/pull/148) |

**Velocidad total del Sprint 3: 38 SP** (22 del compromiso base + 16 de la ampliación), todos integrados el 26 de noviembre. [Burndown de los tres sprints](Velocidad-del-equipo#burndown-de-los-tres-sprints).

[Comparación de las tres iteraciones](Velocidad-del-equipo) · [Sprint 3](Sprint-3)
