# Gráficas de velocidad del equipo

La tabla compara los puntos de historia (SP) del compromiso base de cada sprint. El burnup de la Iteración 3 sigue los puntos acumulados frente al alcance por fecha. Los adelantos se registran una sola vez según la iteración a la que pertenecen en el backlog.

| Iteración | Entrega | Planificados (SP) | Entregados del compromiso (SP) | Gráfica y análisis |
|---|---|---:|---:|---|
| Sprint 1 | W4 | 6 | 6 | [Iteración 1](Estimación-y-velocidad-de-la-Iteración-1) |
| Sprint 2 | W6 | 11 | 11 | [Iteración 2](Estimación-y-velocidad-de-la-Iteración-2) |
| Sprint 3 | W8 · 26 de noviembre | 22 | 22 | [Burnup y desglose de Iteración 3](Estimación-y-velocidad-de-la-Iteración-3) |
| Sprint 3 · ampliación W8 | 23 – 26 de noviembre | 16 | 16 | HU11 (5), HU13 (3), HU14 (5) y HU15 (3) · [burnup con la ampliación](#burndown-de-los-tres-sprints) |

En el Sprint 3, el total incluye 11 SP adelantados en W6 y 11 SP incorporados durante la iteración.

## Burndown de los tres sprints

Puntos de historia (SP) pendientes del compromiso base de cada sprint, día a día. Una historia se descuenta el día en que quedó integrada en `develop` con la CI en verde (hora de Colombia). Datos y script: [`docs/graficas`](https://github.com/Osaron/vinilos-android/tree/develop/docs/graficas).

![Burndown de los sprints 1, 2 y 3](https://raw.githubusercontent.com/Osaron/vinilos-android/develop/docs/graficas/burndown-sprints.png)

| Sprint | Compromiso | Historias e integración | Lectura |
|---|---:|---|---|
| Sprint 1 | 6 SP | HU01 y HU02 · 28 oct | Todo el alcance llegó en un solo escalón, cuando las pruebas E2E pasaron en API 21, 29 y 34 |
| Sprint 2 | 11 SP | HU03 · 7 nov; HU04 y HU07 · 8 nov | Se cerró una semana antes del fin del sprint, lo que permitió adelantar HU05, HU06 y HU08 |
| Sprint 3 | 22 SP + 16 SP de W8 | HU05, HU06 y HU08 · adelantos (11 SP al inicio); HU09, HU10 y HU12 · 19 nov; HU15 · 23 nov; HU14 · 25 nov; HU13 y HU11 · 26 nov | El alcance base quedó integrado a mitad del sprint; el 23 de noviembre entraron 16 SP de W8 (HU11 5, HU13 3, HU14 5, HU15 3) y se integraron en cuatro días |

![Burnup del Sprint 3 con la ampliación de W8](https://raw.githubusercontent.com/Osaron/vinilos-android/develop/docs/graficas/burnup-sprint-3.png)

**Velocidad del Sprint 3: 38 SP** (22 del compromiso base + 16 de la ampliación de W8).

La entrega llega en escalones y no de forma continua porque una historia solo cuenta cuando su PR pasa toda la CI. El [burnup de la Iteración 3](Estimación-y-velocidad-de-la-Iteración-3) muestra el mismo avance acumulado.

## Sprint 1

![Sprint 1: 6 puntos planificados y 6 entregados](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/velocidad/velocidad-sprint-1.png)

## Sprint 2 · W6

![Sprint 2: 11 puntos planificados y 11 entregados](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/velocidad/velocidad-sprint-2.png)

## Sprint 3 · W8

![Sprint 3: burnup de 11 a 22 puntos acumulados](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/velocidad/burnup-sprint-3.png)
