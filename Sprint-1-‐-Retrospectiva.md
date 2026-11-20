# Retrospectiva de la Iteración 1 · W5

**Equipo 11 · ChatGP Team · Actualización: 8 de noviembre de 2026**

Esta revisión analiza la primera iteración (HU01 y HU02) y toma sus aprendizajes como insumo para la Iteración 2. Se utiliza el formato mantener, mejorar y acciones de seguimiento.

## Comparación de la estimación con la ejecución

[Gráfica de velocidad y reflexión de estimación](Estimación-y-velocidad-de-la-Iteración-1)

![Velocidad del Sprint 1: 6 puntos planificados y 6 entregados](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/velocidad/velocidad-sprint-1.png)

| Historia | Estimación inicial | Resultado al cierre de la Iteración 1 | Puntos del alcance entregado |
|---|---:|---|---:|
| HU01 · Consultar catálogo de álbumes | 3 SP | Implementada e integrada en la release v0.1.0 | 3 SP |
| HU02 · Consultar detalle de álbum | 3 SP | Implementada e integrada en la release v0.1.0 | 3 SP |
| **Total** | **6 SP · 2 HU** | **2 de 2 HU entregadas** | **6 SP** |

La comparación muestra un cumplimiento del 100 % del alcance funcional planificado. Los puntos entregados conservan la estimación inicial de las historias; no representan horas reales ni una nueva estimación del esfuerzo. No se dispone de un registro consolidado de horas para calcular desviaciones de tiempo.

Aunque se completó el alcance previsto, la ejecución incluyó correcciones de compatibilidad visual, ajustes de pruebas y resolución de conflictos de integración. El aprendizaje para la siguiente iteración es reservar capacidad explícita para integración, regresión, documentación y publicación del APK, además de la implementación funcional.

Fuentes: [estimación del backlog](Backlog-de-producto), [integración del cierre — PR #48](https://github.com/Osaron/vinilos-android/pull/48) y [release v0.1.0](https://github.com/Osaron/vinilos-android/releases/tag/v0.1.0).

## Autoevaluación y coevaluación: valoración compartida

La autoevaluación y la coevaluación de los cuatro integrantes coinciden en una valoración positiva del trabajo realizado: todos cumplieron sus responsabilidades y contribuyeron al logro de los objetivos de la iteración. El equipo reconoce como fortalezas el compromiso, la comunicación, el uso de herramientas, la solidaridad y la ética. La siguiente síntesis organiza esta valoración según las dimensiones del formulario:

| Dimensión | Síntesis de la valoración positiva |
|---|---|
| Compromiso | Proactividad, contribución al proyecto, cumplimiento de compromisos y respeto de las reglas del equipo. |
| Comunicación | Claridad oral y escrita al explicar diseños y soluciones, comunicación adecuada de problemas y consideración del público objetivo. |
| Uso de herramientas | Uso de GitFlow, repositorio, wiki e issues para desarrollar y dar seguimiento a las tareas. |
| Solidaridad | Escucha respetuosa, argumentación de decisiones, apoyo al bien colectivo y respeto de la individualidad. |
| Ética | Reconocimiento del trabajo de los compañeros y consideración del impacto social y ambiental de los productos propuestos. |

El equipo considera que estas fortalezas deben mantenerse en la siguiente iteración. La valoración positiva del desempeño individual se utiliza como insumo para mejorar la coordinación, anticipar las pruebas y mantener actualizado el seguimiento del proyecto.

## Reflexión y decisiones para la Iteración 2

La valoración positiva del cumplimiento individual se complementa con oportunidades de mejora del proceso. La revisión por pares y la colaboración permitieron completar el alcance; aun así, la actualización del tablero y la preparación de la versión distribuible deben acompañar el desarrollo para reducir trabajo concentrado al cierre.

| Decisión | Responsable de seguimiento | Aplicación | Comprobación |
|---|---|---|---|
| Mantener GitFlow y revisión por otro integrante disponible | Autor y revisor de cada PR | En cada integración | PR aprobado, CI y pruebas registrados. |
| Actualizar issues y tablero junto con el código | Cada responsable; Tibisay revisa coherencia documental | Durante la Iteración 2 | Estado, PR, resultados y bloqueos actualizados. |
| Anticipar compatibilidad y regresión | Óscar coordina pruebas; cada autor valida su módulo | Durante el sprint y antes del cierre del 15 de noviembre | Resultados registrados para API 21 y demás entornos de prueba. |
| Preparar y verificar la versión distribuible | Donaldo prepara release/APK; Óscar verifica instalación | Antes de cada envío | APK publicado, descargado y probado. |
| Mantener asignaciones explícitas y controlar el alcance | Los cuatro integrantes | Planificación y seguimiento semanal | HU03/HU04/HU07 prioritarias; HU05/HU06 como adelanto según el plan. |

La distribución por integrante y los horarios de las sesiones se encuentran en el [Acta 05](Actas-de-reuni%C3%B3n#acta-05--avance-del-sprint-2-semana-5). El alcance base de la Iteración 2 comprende 3 HU nuevas, estimadas en 11 SP, para alcanzar 5 HU acumuladas al cierre del 15 de noviembre. Los adelantos de coleccionistas se siguen por separado, sin sustituir ese compromiso base.

---

## Análisis y evidencias del cierre de la Iteración 1

**Equipo 11 · ChatGP Team · HU01 y HU02**

**Registro del cierre W4.** Análisis del cierre de la primera iteración, con base en la implementación, los PR, las pruebas y la instalación del APK publicado.

## 1. Resultado de la iteración

Se implementaron el catálogo de álbumes (HU01) y el detalle del álbum con canciones y navegación de regreso (HU02). El cierre se integró en main mediante el [PR #48](https://github.com/Osaron/vinilos-android/pull/48) y se publicó la [release v0.1.0](https://github.com/Osaron/vinilos-android/releases/tag/v0.1.0). La validación manual del APK descargado en Nexus 5 API 21 comprobó instalación, carga del catálogo, apertura del detalle, visualización de canciones y regreso con Atrás. Esta comprobación complementa las pruebas automatizadas y no las sustituye.

## 2. ¿Qué salió bien?

- **Desarrollo por historias:** catálogo y detalle se trabajaron mediante PR separados (#36 y #38), facilitando su revisión e integración.
- **Detección y corrección de defectos:** las pruebas permitieron identificar problemas de teclado y fondos en Android 5.0 y corregirlos (#40, #43 y #44). El PR #47 amplió los escenarios de estados, búsqueda, navegación y rotación y corrigió BUG-01.
- **Compatibilidad:** se mantuvo minSdk 21 y una matriz automatizada de API 21, 29 y 34. La instalación del APK publicado en Nexus 5 API 21 permitió comprobar el recorrido básico en el mínimo de Android requerido.
- **Trazabilidad:** los PR, los issues, los reportes de pruebas y la release permiten relacionar las funcionalidades entregadas con sus evidencias.
- **Reproducción del entorno:** el README incorporó requisitos, configuración del backend, construcción e instalación. La estrategia distingue las pruebas con repositorios controlados de las ejecutadas contra BackVynils real.
- **Coordinación:** el acta W4 documenta la reunión ordinaria del lunes, el reparto de responsabilidades y la sesión adicional de cierre con pantalla compartida.

## 3. ¿Qué dificultades encontramos?

| Situación | Efecto | Aprendizaje |
|---|---|---|
| Estados del tablero y de los issues desactualizados frente a los PR integrados | La planificación visible no reflejaba el avance real | Actualizar tarea y evidencia durante cada integración |
| APK no disponible como archivo de la release en la evaluación del avance W3 | El profesor indicó adjuntar el APK a los archivos de la release al generar el tag de versión | Observación atendida en W4: APK vinilos-v0.1.0-debug.apk publicado en Assets de la release v0.1.0, descargado e instalado satisfactoriamente en Nexus 5 API 21 |
| Diferencia entre el avance W3 y los cambios posteriores de develop | Riesgo de entregar un APK anterior al código documentado | Identificar claramente cada release y su código probado |
| Conflictos del PR #42 después del squash de la entrega anterior | Trabajo adicional de integración al cierre | El PR #48 permitió preparar la release desde main y conservar los cambios de develop; revisar divergencias con anticipación |
| Diferencias visuales en API 21 | Superposición y contraste inadecuados en pantallas | Probar desde temprano en la versión mínima de Android |
| Dos emuladores conectados durante la instalación | ADB no pudo elegir el dispositivo de destino | Identificar el dispositivo y usar su serial con la opción -s |
| Conflicto de permiso duplicado con la instalación anterior del emulador | El primer intento de instalar el APK descargado falló | Registrar el procedimiento de instalación limpia para el entorno de prueba; tras retirar la app anterior, la instalación finalizó con Success |

La instalación limpia elimina los datos locales de la app anterior. Se trata de una medida utilizada en el emulador de pruebas, no de una validación de actualización conservando datos.

## 4. Acciones de mejora para la siguiente iteración

Plan de seguimiento derivado del análisis del sprint. Los roles corresponden a las actividades de desarrollo, revisión, pruebas e integración; no representan una nueva asignación nominal de tareas.

| Acción | Rol de seguimiento | Momento de aplicación | Criterio de cumplimiento |
|---|---|---|---|
| Vincular issue, PR y resultado de pruebas y actualizar el tablero | Autor y revisor del PR | En cada integración | Estado y enlaces coherentes con el código integrado |
| Comprobar divergencias entre main y develop | Integración | Antes de preparar la release | Conflictos identificados y resueltos con revisión de cambios |
| Ejecutar pruebas en la API mínima y mantener la matriz de CI | Desarrollo y pruebas | Durante la implementación de cada HU | Resultados de API 21 y versiones adicionales registrados |
| Probar el APK descargado de la release, además del ejecutado desde Android Studio | Pruebas e integración | Antes del envío de cada iteración | Instalación y recorrido de aceptación comprobados sobre el archivo publicado |
| Documentar serial del emulador, entorno y procedimiento de instalación | Pruebas | En cada validación manual | Registro reproducible del dispositivo y del resultado |
| Revisar navegación, enlaces y nombres de entregables | Documentación | Antes del cierre de cada iteración | Wiki consistente y entregables localizables |
| Incorporar una comprobación obligatoria de publicación del APK en el checklist de cada entrega | Integración, con verificación de otro integrante | Antes de enviar cada avance o cierre en Coursera | Tag y release publicados; APK adjunto en Assets; descarga e instalación verificadas; enlace a la release en README |
| Reservar tiempo para pruebas finales, correcciones y publicación | Coordinación del equipo | Desde la planificación del sprint | Hitos internos previos al vencimiento oficial |

### Control preventivo de publicación del APK

Para evitar repetir la observación de W3, se establece como mejora del proceso revisar la siguiente lista en cada entrega. La revisión debe completarse antes del envío en Coursera y debe comprobarla un integrante distinto de quien publica la release.

- [ ] Crear el tag y publicar la release correspondiente al avance o cierre.
- [ ] Adjuntar el archivo .apk en Assets de esa release.
- [ ] Comprobar la correspondencia entre el APK, el código probado y la versión publicada.
- [ ] Descargar el APK desde la release e instalarlo en el emulador de prueba.
- [ ] Ejecutar el recorrido básico de aceptación y registrar el resultado.
- [ ] Verificar que el README enlace a la release y registrar la revisión en la tarea de cierre.

**Aplicación en W4:** la release v0.1.0 contiene el APK descargable; su instalación finalizó con Success en Nexus 5 API 21 y se comprobó catálogo, detalle, canciones y regreso. La lista anterior es reutilizable para las próximas entregas.

## 5. Prácticas que debemos mantener

Mantener la revisión por otro integrante, el uso de GitFlow, la integración mediante PR y las pruebas automatizadas. Conservar evidencias diferenciadas de pruebas controladas y backend real, y tratar la documentación, el APK y la release como parte del cierre de cada historia e iteración.

## 6. Conclusión

La primera iteración entregó el recorrido de consulta de álbumes y detalle con canciones. La principal mejora para el siguiente sprint consiste en mantener sincronizados el código, el tablero, la documentación y el APK publicado, y anticipar la integración y las pruebas de compatibilidad. La validación manual del APK en API 21 cerró la comprobación básica de instalación y navegación del artefacto distribuido.

## Referencias

- [Release del Sprint 1](https://github.com/Osaron/vinilos-android/releases/tag/v0.1.0)
- [PR de integración del cierre](https://github.com/Osaron/vinilos-android/pull/48)
- [Ampliación de escenarios y corrección de BUG-01](https://github.com/Osaron/vinilos-android/pull/47)
- [Estrategia de pruebas](Sprint-1-‐-Estrategia-de-pruebas)
- [Artefactos de prueba](Sprint-1-‐-Artefactos-de-prueba)
- [Acta W4](Actas-de-reunión#acta-04--cierre-de-sprint-1-semana-4)

[← Volver a Sprint 1](Sprint-1)
