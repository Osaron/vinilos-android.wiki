# Inception – Retrospectiva

Retrospectiva del sprint de Inception (semanas 1 y 2). Se construyó con tres insumos: el trabajo del equipo, la retroalimentación del equipo Uniandes sobre la semana 1 y los **resultados de la autoevaluación y coevaluación**. Sus conclusiones alimentaron la planeación del Sprint 1, registrada en el [Acta 03](Actas-de-reuni%C3%B3n#acta-03--iteraci%C3%B3n-1-semana-3).

**Formato:** ¿Qué salió bien? / ¿Qué se puede mejorar? / Acciones, complementado con los resultados de la coevaluación.

## 1. Resultados de la autoevaluación y coevaluación

Cada integrante diligenció cuatro formularios (uno sobre sí mismo y uno por cada compañero), para un total de **16 evaluaciones**. Todas las preguntas se respondieron **"Sí"** para los cuatro integrantes.

| Dimensión | Qué evalúa | Donaldo | Hernán | Tibisay | Óscar |
|---|---|---|---|---|---|
| Compromiso | Proactividad, cumplimiento de compromisos y de las reglas del contrato | Sí | Sí | Sí | Sí |
| Comunicación | Comunicación escrita y oral de diseños y soluciones, reporte de problemas, presentación según el público | Sí | Sí | Sí | Sí |
| Solidaridad | Escucha, argumentación de decisiones, aporte al bien colectivo y respeto | Sí | Sí | Sí | Sí |
| Uso de herramientas | Manejo de GitFlow y de la wiki, trabajo con issues y sus estados | Sí | Sí | Sí | Sí |

## 2. Valoración del grupo sobre su proceso

- **Clima de equipo:** el resultado unánime muestra que el equipo se percibe comprometido, respetuoso y colaborativo. No hubo conflictos y las decisiones se tomaron por consenso, como establece el contrato.
- **Brecha entre percepción y resultado:** la primera revisión del Inception obtuvo **54/100**. Las fallas no fueron de actitud sino de **organización, visibilidad y verificación**: tablero no visible, wiki dispersa, bitácora de una sola semana y falta de revisión previa a la entrega.
- **Limitación de la coevaluación:** una escala Sí/No respondida "Sí" por todos no permite distinguir fortalezas ni oportunidades de mejora individuales. Para la iteración 1 se necesita una coevaluación con más detalle.
- **Lo que confirma la segunda semana:** una vez repartidas las correcciones con responsable, todos los comentarios de la semana 1 quedaron atendidos (ver [Retroalimentación semana 1](Retroalimentaci%C3%B3n-semana-1)). Las tareas con responsable y fecha se cumplen; las que dependen de "alguien" se acumulan al final.

## 3. ¿Qué salió bien?

- El equipo acordó rápidamente el contrato, las reglas de trabajo y la franja de reunión de los lunes (12/12 en la evaluación).
- El prototipo de UX/UI en Figma es navegable y cubre las pantallas de las 8 historias de usuario (20/20 en calidad de wireframe navegable).
- El backlog incluye historia, criterios de aceptación, estimación en Story Points y sprint para cada HU.
- Las 8 HU se descompusieron en 35 issues de diseño, implementación y pruebas, repartidos de forma equilibrada entre los cuatro integrantes.
- El repositorio quedó configurado con GitFlow (`main` / `develop`), integración por *squash and merge* y ramas protegidas.

## 4. ¿Qué se puede mejorar?

- **Visibilidad del tablero:** el tablero no estaba accesible ni enlazado de forma clara para el evaluador, por lo que no se reconoció el trabajo de columnas, milestones y responsables.
- **Organización de la wiki:** la información de cada HU estaba repartida en varias secciones (detalle, tareas y diseño), y los sprints no tenían subsecciones.
- **Diseño por rol:** el prototipo no diferenciaba las funcionalidades del visitante y del coleccionista.
- **Bitácora de reuniones:** en la primera revisión solo estaba documentada la reunión de una de las dos semanas.
- **Revisión previa a la entrega:** no se verificó la entrega como la vería el evaluador (sin sesión iniciada) antes de enviarla.
- **Carga al final:** buena parte de la documentación se concentró en el último día antes de la entrega.

## 5. Seguimiento de las acciones de la semana 2

| Acción | Responsable | Estado |
|---|---|---|
| Separar los flujos de visitante y coleccionista con una pantalla inicial de selección de rol | Donaldo | ✅ Hecho |
| Reorganizar el backlog en una subsección con una página por HU (criterios, puntos, sprint, tareas y diseño) | Hernán | ✅ Hecho |
| Hacer público el tablero, poner fechas a los milestones y mostrar milestone, responsable y etiquetas | Tibisay | ✅ Hecho |
| Documentar el acta de cada reunión con evidencia (captura o grabación) | Tibisay | ✅ Completo: actas 01, 02, 03 ya tiene evidencia |
| Organizar la wiki con subsecciones por sprint y registrar cómo se atiende la retroalimentación | Óscar | ✅ Hecho |
| Revisar la entrega sin sesión iniciada antes de enviarla | Todos | ✅ Hecho en las entregas siguientes |

## 6. Decisiones para la iteración 1

| # | Decisión | Por qué (insumo) | Responsable | Cuándo |
|---|---|---|---|---|
| 1 | Tomar una captura del huddle al inicio de cada reunión de los lunes y adjuntarla al acta ese mismo día. | Evidencia de reuniones exigida desde la semana 3 | Tibisay | Cada lunes |
| 2 | Cada integrante entrega su parte (PR o página de la wiki) a más tardar el **viernes** anterior a cada entrega; el sábado se hace la revisión conjunta. | Carga concentrada al final | Todos | Cada entrega |
| 3 | Revisar repositorio, wiki y tablero sin sesión iniciada antes del cierre. | Revisión previa a la entrega | Óscar | Sábado anterior a cada entrega |
| 4 | Toda tarea se trabaja como issue con responsable, milestone y estado actualizado en el tablero; los bloqueos se avisan en Slack en menos de 24 horas y se redistribuyen en la reunión del lunes. | Visibilidad del tablero y tareas sin responsable | Todos | Permanente |
| 5 | Integrar a `develop` solo mediante PR con aprobación de un compañero y CI en verde, verificando la rama destino. | GitFlow (dimensión "Uso de herramientas") | Todos | Cada PR |
| 6 | En la coevaluación de la iteración 1, además del Sí/No, cada integrante escribe **una fortaleza y una oportunidad de mejora** por compañero, para que el resultado sirva de insumo real. | Limitación de la coevaluación | Óscar propone el formato; todos lo diligencian | Cierre del Sprint 1 (1-nov) |

## 7. Aporte de cada integrante

| Integrante | Qué aportó | Qué mejorar en la iteración 1 |
|---|---|---|
| Donaldo | Prototipo navegable en Figma (20/20) y separación de los flujos Visitante/Coleccionista tras la retroalimentación. | Mantener el diseño sincronizado con la arquitectura y el código de cada HU. |
| Hernán | Estimación y estructura inicial del backlog. | Avisar a tiempo si una tarea no se puede terminar, para redistribuirla sin afectar la entrega. |
| Tibisay | Tablero público con milestones, etiquetas y responsables; consolidación del backlog y de las páginas por HU. | Repartir la carga de documentación para no concentrarla en el último día. |
| Óscar | Repositorio, GitFlow, organización de la wiki por sprint y seguimiento de la retroalimentación. | Revisar la entrega sin sesión iniciada antes del día límite, no solo a última hora. |

[[← Volver a Inception|Inception]]
