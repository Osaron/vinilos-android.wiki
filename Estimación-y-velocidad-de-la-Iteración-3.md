# Estimación y gráfica de velocidad — Iteración 3 · W8

## Burnup de la iteración

![Burnup de Vinilos: 11 puntos al inicio y 22 desde la integración del 19 de noviembre, sobre un alcance de 22 puntos](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/velocidad/burnup-sprint-3.png)

La línea discontinua muestra los **22 puntos de historia (SP) del alcance base**. La línea escalonada muestra el avance técnico acumulado en hitos comprobables, con fechas de Colombia. Las líneas coinciden cuando todo el alcance base queda integrado. La evidencia disponible permite reconstruir hitos de integración y entrega.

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

[Comparación de las tres iteraciones](Velocidad-del-equipo) · [Sprint 3](Sprint-3)
