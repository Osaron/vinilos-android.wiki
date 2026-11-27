Registro de coordinación del **ChatGP Team**. Las reuniones se realizan por **Slack** y se documenta el medio utilizado en cada sesión; la franja habitual de los lunes y las reglas vigentes están en [Reglas de trabajo y contrato](Reglas-de-trabajo-y-contrato).

| Semana | Fecha y horario (Colombia) | Registro |
|---|---|---|
| 1 | 9 de octubre de 2026 · 1:00–2:00 p. m. | [Acta 01](#acta-01--inception-semana-1) |
| 2 | 14 de octubre de 2026 · 8:00–10:00 p. m. | [Acta 02](#acta-02--inception-semana-2) |
| 3 | 19 de octubre de 2026 · 8:00–9:00 p. m. | [Acta 03](#acta-03--iteración-1-semana-3) |
| 4 | Lunes 26 de octubre de 2026 · reunión obligatoria; domingo 1 de noviembre · sesión adicional de entrega | [Acta 04](#acta-04--cierre-de-sprint-1-semana-4) |
| 5 | Lunes 2 de noviembre · 7:00–9:00 p. m.; domingo 8 de noviembre · 12:00–1:00 p. m. (Colombia) | [Acta 05](#acta-05--avance-del-sprint-2-semana-5) |
| 6 | Lunes 9 de noviembre de 2026 · 7:00–9:00 p. m.; domingo 15 de noviembre de 2026 · 7:00–9:00 p. m. | [Acta 06](#acta-06--cierre-del-sprint-2-semana-6) |
| 7 | Lunes 16 de noviembre de 2026 · 6:00–8:00 p. m. | [Acta 07](#acta-07--planeación-del-sprint-3-semana-7) |
| 8 | Jueves 26 de noviembre de 2026 · 8:20–10:30 p. m. | [Acta 08](#acta-08--entrega-final-de-vinilos-semana-8) |

## Acta 08 · Entrega final de Vinilos, semana 8

| Campo | Información |
|---|---|
| Fecha y horario | Jueves 26 de noviembre de 2026, de 8:20 a 10:30 p. m., hora de Colombia. Duración de 2 horas y 10 minutos. |
| Medio | Reunión de Slack con pantalla compartida. |
| Participantes | Tibisay Paola Tarazona Uribe, Donaldo Andrés Gándara Correa, Hernán Enrique Gordillo Garzón y Óscar Andrés Rondón Estupiñán. |
| Propósito | Reunir al equipo para hacer la entrega final del proyecto Vinilos. |

Durante la sesión se compartió el catálogo de álbumes de Vinilos en el emulador Android. Como parte de las validaciones de cierre, se comprobó que HU11 permite buscar y seleccionar un álbum, ingresar el precio y guardarlo en la colección activa. BackVynils confirmó el guardado. Tibisay confirmó que la voz de TalkBack se escuchó con claridad durante la validación.

### Evidencia de la reunión

![Reunión de entrega final de Vinilos en Slack con el catálogo de álbumes en el emulador](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8/reunion-entrega-final-2026-11-26.png)


## Acta 07 · Planeación del Sprint 3, semana 7

La reunión de Móviles se realizó el **lunes 16 de noviembre de 2026, de 6:00 a 8:00 p. m. (hora de Colombia)**. Duró dos horas. El equipo organizó el avance de Vinilos para la semana del 16 al 22 de noviembre y dejó previstos los siguientes pasos para el cierre del Sprint 3.

### Distribución del trabajo

| Integrante | Semana 7 · 16 al 22 de noviembre | Seguimiento para el cierre |
|---|---|---|
| **Tibisay Paola Tarazona Uribe** | Liderar HU12, agregar un músico a una banda. Dejar revisables el diseño del flujo de Coleccionista, el servicio validado con BackVynils y la selección de músicos. Abrir un PR con evidencia y revisar en Coursera las actividades W7 y W8. Revisar la evidencia de accesibilidad de HU05 y la trazabilidad de la gráfica y el Acta 06. [HU12](HU12-Agregar-músicos-a-una-banda) · [#55](https://github.com/Osaron/vinilos-android/issues/55) · [#51](https://github.com/Osaron/vinilos-android/issues/51) | Completar guardado, estados de éxito y error, reintento y pruebas del recorrido integrado de HU12. Actualizar la wiki y la matriz del sprint. |
| **Hernán Enrique Gordillo Garzón** | Coordinar con Óscar el formulario de HU09, sus validaciones y la conservación del borrador. Preparar la regresión de HU06 y HU08. Comprobar que el detalle conserve el ID elegido y que la canción se guarde en el álbum correcto. Apoyar la revisión de HU12. | Validar el envío, los errores y el comentario visible en el álbum correcto. Apoyar la regresión del corte integrado y registrar la evidencia de emulador y BackVynils. |
| **Donaldo Andrés Gándara Correa** | Revisar la evidencia del APK W6 para el issue #53. Preparar la rama, la revisión y la compilación del corte del Sprint 3. Confirmar con Tibisay el contrato de HU12 y la configuración de BackVynils para los emuladores. [#53](https://github.com/Osaron/vinilos-android/issues/53) | Coordinar la publicación del APK desde el código aprobado. Registrar tag, SHA-256 y CI, y verificar descarga e instalación. |
| **Óscar Andrés Rondón Estupiñán** | Priorizar HU10, agregar artistas favoritos, en un PR propio. Coordinar con Hernán la integración de HU09, incluida la selección del coleccionista activo y el uso del servicio existente. [HU09](HU09-Comentar-un-álbum) · [HU10](HU10-Agregar-artistas-favoritos) | Completar HU10 y las pruebas de HU09 y HU10. Coordinar la regresión del corte en emuladores con Hernán y Donaldo. |

### Seguimiento

- Vincular cada PR con su issue y solicitar revisión a otro integrante antes de integrar a `develop`.
- Actualizar el tablero y la wiki con el avance, los resultados y los pendientes. Registrar el commit o APK probado, el entorno, el recorrido y el enlace a la evidencia.
- Consultar la planeación, los artefactos y el corte en [Sprint 3](Sprint-3). [Tablero de Móviles](https://github.com/users/Osaron/projects/2).

### Evidencia de la semana 7

Captura de la sesión de revisión del avance de Vinilos. La pantalla compartida muestra el proyecto en Android Studio y el catálogo de álbumes en el emulador.

![Revisión del avance de Vinilos en Android Studio durante la semana 7](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/reunion-w7.png)

## Acta 06 · Cierre del Sprint 2, semana 6

**Reunión de planeación.** Lunes 9 de noviembre de 2026, de **7:00 a 9:00 p. m. (hora Colombia)**. Duración: **2 horas**.

El equipo distribuyó el trabajo de Móviles para el cierre de la semana 6 y adelantó la planeación de la HU08, que permite asociar una canción a un álbum.

### Distribución acordada

| Integrante | Responsabilidades |
|---|---|
| Tibisay Tarazona | Diseñar el flujo de HU08 desde el detalle del álbum, incluidos el formulario, las validaciones y los estados de guardado ([#30](https://github.com/Osaron/vinilos-android/issues/30)). Dar seguimiento a la validación de accesibilidad del listado de coleccionistas, HU05 ([#55](https://github.com/Osaron/vinilos-android/issues/55)). |
| Hernán Gordillo | Implementar el formulario y sus validaciones, conservar el borrador al rotar y coordinar la integración con la selección del álbum y el guardado ([#32](https://github.com/Osaron/vinilos-android/issues/32)). Revisar corrutinas y memoria, y aportar mediciones de las pantallas de detalle ([#52](https://github.com/Osaron/vinilos-android/issues/52)). |
| Donaldo Gándara | Implementar la selección del álbum y conservar su ID al rotar ([#31](https://github.com/Osaron/vinilos-android/issues/31)). Implementar el contrato, DTO, adaptador de servicio y repositorio para asociar canciones ([#33](https://github.com/Osaron/vinilos-android/issues/33)). Preparar la release con APK, SHA-256 y enlace a CI ([#53](https://github.com/Osaron/vinilos-android/issues/53)). |
| Óscar Rondón | Implementar el guardado y sus estados, prevenir envíos duplicados, conservar el borrador ante fallos y refrescar el álbum ([#34](https://github.com/Osaron/vinilos-android/issues/34)). Probar persistencia, rotación, cancelación y fallas de red ([#35](https://github.com/Osaron/vinilos-android/issues/35)). Coordinar la regresión y consolidar el perfilamiento en emuladores ([#54](https://github.com/Osaron/vinilos-android/issues/54)). |

### Acuerdos del equipo

- Abrir los PR hacia `develop` con su issue y evidencia de pruebas. Actualizar las tarjetas de desarrollo y documentación en el [tablero](https://github.com/users/Osaron/projects/2) y registrar avances, resultados y pendientes en la [wiki](https://github.com/Osaron/vinilos-android/wiki).

### Seguimiento para el cierre

| Frente | Responsable y estado |
|---|---|
| Diseño de HU08 | Tibisay · [PR #77](https://github.com/Osaron/vinilos-android/pull/77) aprobado por Óscar e integrado en develop. |
| Formulario y mediciones | Hernán · #32 y pendiente #52 de memoria y corrutinas. |
| Selección, servicio y release | Donaldo · #31, #33 y #53. |
| Guardado, pruebas y regresión | Óscar · #34, #35 y #54. |
| Accesibilidad de HU05 | Tibisay · [#55](https://github.com/Osaron/vinilos-android/issues/55). TalkBack pendiente de ejecución el jueves 12 de noviembre. |

### Matriz de evidencias · corte del 11 de noviembre

| Historia | Referencia de evidencia | Seguimiento |
|---|---|---|
| HU01 · Listado de álbumes | [Tarea de pruebas #4](https://github.com/Osaron/vinilos-android/issues/4) cerrada | Regresión W6 en #54 |
| HU02 · Detalle de álbum | [Tarea de pruebas #8](https://github.com/Osaron/vinilos-android/issues/8) cerrada | Regresión W6 en #54 |
| HU03 · Listado de artistas | [Tarea de pruebas #12](https://github.com/Osaron/vinilos-android/issues/12) cerrada | Regresión W6 en #54 |
| HU04 · Detalle de artista | [Tarea de pruebas #16](https://github.com/Osaron/vinilos-android/issues/16) cerrada | Mediciones en emulador documentadas en #52 y #54 |
| HU05 · Listado de coleccionistas | [Prueba con backend real y letra al 150 %](https://github.com/Osaron/vinilos-android/actions/runs/42397075265) | TalkBack pendiente; perfilamiento en emulador registrado |
| HU06 · Detalle de coleccionista | [Historia #56](https://github.com/Osaron/vinilos-android/issues/56) cerrada | Mediciones en emulador documentadas en #52 y #54 |
| HU07 · Crear un álbum | [Tarea de pruebas #21](https://github.com/Osaron/vinilos-android/issues/21) · creación manual W5 con verificación en listado y detalle | Regresión W6 en #54 |
| HU08 · Asociar una canción | [Diseño integrado](https://github.com/Osaron/vinilos-android/pull/77) y [CI del PR](https://github.com/Osaron/vinilos-android/actions/runs/42948576025) | Implementación y pruebas funcionales en #31–#35 |


### Actualización de evidencia de Hernán · 14 de noviembre

| Alcance | Evidencia y resultado | Pendiente |
|---|---|---|
| HU08 · formulario #32 | [PR #97](https://github.com/Osaron/vinilos-android/pull/97) aprobado por Óscar e integrado a `develop` en `ee5c545`; [CI 43648100307](https://github.com/Osaron/vinilos-android/actions/runs/43648100307): compilación, unitarias, Lint y pruebas en API 21, 29 y 34 aprobadas. | Selección de álbum #31, servicio #33, envío/estados #34 y pruebas integradas #35. El formulario aislado no guarda canciones. |
| HU08 · validación local | Espresso API 35: campos obligatorios, duración inválida, recreación de actividad y resultado válido; [capturas y alcance](HU08-Asociar-tracks-con-un-%C3%A1lbum#evidencia-del-formulario--14-de-noviembre). | Probar rotación de orientación y recorrido completo con backend y APK integrado. |
| HU04 · desempeño #52 | [Diagnóstico y análisis de memoria API 35](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-hernan/hu04-desempeno-api35.md): la única instancia restante se alcanzó desde una variable local del hilo de instrumentación. | Mantener la limitación del escenario de prueba; registrar el AVD y los límites de la medición. |
| HU06 y regresión local | [33 pruebas instrumentadas aprobadas, HU06 y mediciones API 35](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-hernan/hu06-regresion-api35.md); [captura con datos simulados](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/images/hu06-detalle-diagnostico-api35.png). | No son el flujo HU08 integrado; HU06 se midió con repositorio simulado. |


### Validación integrada de Hernán · 15 de noviembre

| Alcance | Evidencia y resultado | Límite y seguimiento |
|---|---|---|
| HU08 · formulario integrado #32 | En `develop` `a15f832`, 9/9 pruebas en emulador API 35 con dobles; con BackVynils y base temporal aislada, giro real conservó álbum y campos, y el servidor confirmó guardado en álbum 101, no en 100. [Informe detallado](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-hernan/hu08-integrada/VALIDACION_INTEGRADA.md). | Error y respuesta perdida probados con dobles; la release `v0.3.0-w6` es anterior al PR #103 y requiere un corte actualizado para incluir el envío. |

### Actualización de evidencia de Donaldo · 15 de noviembre

| Alcance | Evidencia y resultado | Pendiente |
|---|---|---|
| HU08 · selección del álbum #31 | [PR #101](https://github.com/Osaron/vinilos-android/pull/101) integrado a `develop` en `a3c5252`. CI aprobado: build, unitarias, Lint y Espresso en API 21, 29 y 34. `AddTrackAlbumSelectionTest` comprueba cambiar y cancelar el álbum, la recreación con el álbum y el borrador conservados y el `albumId` correcto. El issue está cerrado. | Rotación del emulador y recorrido completo con envío (#34, #35, #54). |
| HU08 · servicio #33 | [PR #100](https://github.com/Osaron/vinilos-android/pull/100) integrado en `8d3b9ee`. Pruebas con MockWebServer: 12/12. Contra BackVynils real: 3/3 en local y en el job `tracks-real` del CI. [Contrato y resultados](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-donaldo/hu08-contrato-backend.md). El doble de prueba quedó compartido para #32, #34 y #35. El issue está cerrado. | Conectar el envío y sus estados (#34). |
| Release W6 #53 | [v0.3.0-w6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.0-w6) sobre `main` `0c5952a` ([PR #102](https://github.com/Osaron/vinilos-android/pull/102)), con el mismo árbol que el commit probado `67902d9`. [CI 43723011354](https://github.com/Osaron/vinilos-android/actions/runs/43723011354) aprobada en API 21, 29 y 34. [APK oficial `vinilos-v0.3.0-w6-debug.apk`](https://github.com/Osaron/vinilos-android/releases/download/v0.3.0-w6/vinilos-v0.3.0-w6-debug.apk), versión 0.3.0 (3), minSdk 21. SHA-256 `ec67817a9e9eb012ddbcaa96f585234fb6966cb1943044a676cdb6efbcd5f96c`, comprobado al descargarlo del enlace público. El README tiene la sección *Descargar el APK*. | Instalación por otro integrante y mediciones en emulador (#53, #54). El issue sigue en Pruebas. |
| Integración de PR | El conflicto de HU10 se resolvió con el [PR #99](https://github.com/Osaron/vinilos-android/pull/99), que es el commit de Óscar rebasado tras el squash de HU09. Luego se rebasó #100 sobre `develop`. [#98](https://github.com/Osaron/vinilos-android/pull/98) entró como commit vacío y no duplicó código. | — |

### Reunión de cierre de la entrega · domingo 15 de noviembre

| Campo | Información |
|---|---|
| Horario | Domingo 15 de noviembre de 2026, de 7:00 a 9:00 p. m., hora Colombia. Duración de 2 horas. |
| Medio | Reunión de Slack con pantalla compartida. |
| Participantes | Tibisay Paola Tarazona Uribe, Donaldo Andrés Gándara Correa, Hernán Enrique Gordillo Garzón y Oscar Andrés Rondón Estupiñán. |
| Propósito | Preparar la entrega de la Iteración 2 de Vinilos y revisar la aplicación y su documentación. |

Durante la sesión de cierre, Hernán compartió la Wiki de Vinilos y el catálogo de álbumes en un emulador Android API 35. La captura se tomó a las 7:29 p. m. y documenta esa revisión conjunta.

![Reunión de cierre de la semana 6 en Slack con la Wiki de Vinilos y el catálogo en el emulador](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/images/reunion-cierre-w6-2026-11-15.png)

**Referencias de la entrega**

- [Release v0.3.1-w6 y APK de entrega con HU08 completa](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6). Build y pruebas en API 21, 29 y 34 aprobados en [GitHub Actions](https://github.com/Osaron/vinilos-android/actions/runs/43782097855).
- [Validación de navegación y TalkBack de HU05 en API 21](https://github.com/Osaron/vinilos-android/issues/55#issuecomment-6903741492) y [repetición aprobada con letra al 100 %](https://github.com/Osaron/vinilos-android/issues/55#issuecomment-6903974303).
- El equipo acordó usar emuladores para el perfilamiento porque no dispone de teléfonos físicos para estas pruebas. Hernán documentó el perfilamiento de HU04 y HU06, incluida la revisión de memoria, navegación y corrutinas, en el emulador Android API 35. El [informe de Hernán](Perfilamiento-HU04-y-HU06-issue-52) está enlazado en los [artefactos de prueba del Sprint 2](Sprint-2-%E2%80%90-Artefactos-de-prueba). Consultar también el [seguimiento de regresión y perfilamiento](https://github.com/Osaron/vinilos-android/issues/54).

## Acta 05 · Avance del Sprint 2, semana 5

### Información general

| Campo | Información |
|---|---|
| Proyecto y equipo | Vinilos · ChatGP Team |
| Primera reunión | Lunes, 2 de noviembre de 2026 · 7:00–9:00 p. m. · duración: 2 horas |
| Segunda reunión | Domingo, 8 de noviembre de 2026 · 12:00–1:00 p. m. · duración: 1 hora |
| Zona horaria | Colombia (GMT-5) |
| Medio | Huddle de Slack con pantalla compartida |
| Participantes | Tibisay Paola Tarazona Uribe; Donaldo Andrés Gándara Correa; Hernán Enrique Gordillo Garzón; Oscar Andrés Rondón Estupiñán |
| Objeto del registro | Distribución de asignaciones de la semana 5 y reunión de cierre para culminar la entrega |

### Desarrollo de las reuniones

#### Primera reunión · Lunes 2 de noviembre

El equipo se reunió de **7:00 a 9:00 p. m., hora Colombia**, durante dos horas, para realizar la distribución de las asignaciones de la semana. Se acordó la siguiente distribución, conforme al plan semanal del 2 al 8 de noviembre:

| Integrante | Responsabilidades asignadas | Issues |
|---|---|---|
| Tibisay Paola Tarazona Uribe | Implementar HU03 (listado de artistas) y adelantar HU05 (listado de coleccionistas), con estados y pruebas. Preparar la gráfica y reflexión de estimado frente a ejecutado del Sprint 1, la retrospectiva, el acta y las evidencias W5. | #9–#12, #22–#25, #51 y #55 |
| Hernán Enrique Gordillo Garzón | Implementar HU04 (detalle de artista) y adelantar HU06 (detalle de coleccionista), con navegación, estados y pruebas. Revisar corrutinas y memoria, aportar perfilamiento y comprobar el estado de los envíos W5. | #13–#16, #26–#29, #52 y #56 |
| Donaldo Andrés Gándara Correa | Desarrollar el contrato, servicio, repositorio y formulario base de HU07 (crear álbum), coordinando la integración con Óscar. Mantener CI, compatibilidad API 21 y Lint; preparar la release, el APK y su documentación. | #17, #19 y #53 |
| Oscar Andrés Rondón Estupiñán | Desarrollar las validaciones, ViewModel y estados de HU07. Ejecutar Espresso y regresión de HU01/HU02; coordinar el perfilamiento y consolidar resultados, además de comprobar la instalación del APK. | #18, #20, #21 y #54 |

Se priorizó HU03/HU04/HU07 y el adelanto de HU05/HU06. HU08 y la propuesta HU09 quedaron fuera del alcance semanal.

#### Segunda reunión · Domingo 8 de noviembre

El equipo se reunió nuevamente de **12:00 a 1:00 p. m., hora Colombia**, durante una hora, para culminar la entrega de la semana 5. La captura adjunta corresponde a esta sesión de cierre.

### Evidencia de la reunión

Captura de la reunión del equipo del 8 de noviembre, con pantalla compartida del proyecto Vinilos para la revisión conjunta del avance semanal.

<img width="1100" alt="Reunión W5 del equipo Vinilos, 8 de noviembre de 2026" src="https://github.com/user-attachments/assets/e2e6305f-b77b-498e-9920-a23a905f1b27" />

### Acuerdos y compromisos

- Cada integrante actualizará sus issues y tarjetas conforme al avance, con responsable, milestone, PR, resultados y bloqueos.
- Los PR podrán ser revisados y aprobados por cualquier integrante disponible distinto del autor.
- Tibisay preparará los envíos W5 del 8 de noviembre y Hernán comprobará su estado.
- Cada integrante realizará personalmente su autoevaluación y las tres coevaluaciones antes de la retrospectiva.
- Para el cierre del Sprint 2, el 15 de noviembre, se continuará con la integración, las pruebas y el perfilamiento en tres configuraciones Android de emulador.

### Trazabilidad

- [Seguimiento del Sprint 2](Sprint-2).
- [Artefactos de prueba del Sprint 2](Sprint-2-‐-Artefactos-de-prueba).
- [Repositorio del proyecto](https://github.com/Osaron/vinilos-android).

Este registro reúne la distribución de asignaciones del lunes 2 y la sesión de cierre del domingo 8. Los horarios y objetivos de ambas reuniones fueron confirmados por el equipo; la captura corresponde a la segunda sesión.

---

## Acta 04 · Cierre de Sprint 1, semana 4

### 1. Información general

| Campo | Información |
|---|---|
| Proyecto | Vinilos · ChatGP Team |
| Etapa | Sprint 1 · Semana 4 · HU01 y HU02 |
| Reunión semanal obligatoria | Lunes, 26 de octubre de 2026 |
| Reunión adicional de cierre y entrega | Domingo, 1 de noviembre de 2026 |
| Hora de la evidencia de la sesión adicional | 7:59 p. m., según el reloj visible del equipo de captura; zona horaria no visible |
| Inicio, fin y duración | No registrados en la evidencia disponible |
| Medio de la sesión adicional | Videollamada con pantalla compartida (interfaz de Google Meet) |
| Participantes | Tibisay Paola Tarazona Uribe; Donaldo Andrés Gándara Correa; Hernán Enrique Gordillo Garzón; Oscar Andrés Rondón Estupiñán |
| Objeto del registro | Documentar la reunión semanal obligatoria y la sesión adicional para consolidar y entregar los productos del Sprint 1 |

### 2. Desarrollo de las reuniones

#### Reunión semanal obligatoria · Lunes 26 de octubre

El equipo se reunió el lunes 26 de octubre de 2026, en cumplimiento de la reunión semanal obligatoria establecida en el contrato de trabajo. Esta sesión se registra como la reunión ordinaria de la semana 4.

En esta reunión se distribuyeron las responsabilidades para cerrar HU01 y HU02 durante la semana del 26 de octubre al 1 de noviembre:

| Integrante | Responsabilidades asignadas |
|---|---|
| Oscar Andrés Rondón Estupiñán | Liderar las pruebas funcionales de HU01/HU02; completar los escenarios Espresso de catálogo, detalle, estados y navegación; corregir los defectos funcionales encontrados y publicar los reportes, distinguiendo las pruebas controladas de la validación contra BackVynils real. |
| Donaldo Andrés Gándara Correa | Liderar compatibilidad y construcción; reproducir el proyecto desde un clon limpio; validar Android 5.0/API 21 y las versiones adicionales de CI; corregir problemas de entorno e interfaz, conservar los fondos corregidos, completar el README y generar el APK del corte integrado. |
| Hernán Enrique Gordillo Garzón | Realizar la revisión técnica de PR y la integración según GitFlow; comprobar la coherencia de MVVM, Repository y Service Adapter; coordinar la aceptación con Tibisay y preparar/publicar la release final en main con APK y trazabilidad al código probado. |
| Tibisay Paola Tarazona Uribe | Validar los criterios de aceptación sobre el corte integrado; revisar la coherencia entre pantallas, escenarios y evidencias; organizar la revisión final de wiki y tablero y documentar el acta W4. |

**Hitos acordados:** integración del código el jueves 29 de octubre; pruebas y correcciones el viernes 30; cierre y entrega el domingo 1 de noviembre de 2026 antes de las 11:59 p. m., hora Colombia (GMT-5). El alcance de este cierre se mantiene en HU01/HU02 y se conserva la release W3 como evidencia del avance anterior.

El reparto registra los compromisos de la reunión del lunes; su cumplimiento se consulta en los PR, reportes de pruebas y release correspondientes.

#### Reunión adicional de cierre y entrega · Domingo 1 de noviembre

Adicionalmente, el equipo se reunió el domingo 1 de noviembre de 2026 para consolidar los entregables y realizar el cierre de la entrega del Sprint 1.

La captura de esta sesión adicional muestra a los cuatro integrantes conectados y una pantalla compartida de Android Studio con el proyecto Vinilos. Se observan:

- El README del proyecto y la identificación de los integrantes del ChatGP Team.
- El emulador **Nexus 5 API 21 (Android 5.0)** con el catálogo de álbumes, el campo de búsqueda y cuatro álbumes indicados en pantalla.
- La rama `fix/HU02-fondo-detalle-api21` y, en la terminal, el registro del commit `4662fd7`, relativo al fondo claro del detalle del álbum, y su envío al repositorio remoto.

La sesión incluyó la revisión técnica del proyecto y de la compatibilidad visual en API 21. La captura documenta el catálogo y el ajuste de HU02; los resultados de pruebas y la versión final se consultan en los artefactos y la release enlazados.

### 3. Trazabilidad del cierre

| Elemento | Referencia |
|---|---|
| Ajuste del detalle visible en la terminal | [PR #44: fondo del detalle en API 21](https://github.com/Osaron/vinilos-android/pull/44) |
| Integración del cierre del Sprint 1 | [PR #48, fusionado](https://github.com/Osaron/vinilos-android/pull/48) |
| Versión de cierre | [Release v0.1.0](https://github.com/Osaron/vinilos-android/releases/tag/v0.1.0) |
| Pruebas y resultados | [Artefactos de prueba del Sprint 1](Sprint-1-‐-Artefactos-de-prueba) |
| Seguimiento de entrega | [Sprint 1](Sprint-1) |

Estas referencias permiten consultar el estado del repositorio y no implican que todos sus resultados se hayan mostrado durante la videollamada.

### 4. Acuerdos y seguimiento

El seguimiento se realiza conforme a las responsabilidades y los hitos registrados en la reunión del lunes. El cierre comprende la revisión de los entregables, la retrospectiva y el envío de los enlaces en Coursera.

### 5. Evidencia de la reunión adicional del 1 de noviembre

<img width="1100" alt="Reunión W4 del equipo Vinilos, 1 de noviembre de 2026" src="https://github.com/user-attachments/assets/39262f34-50da-4f65-be1c-f393506ae0de" />


**Fuente:** captura de la reunión del equipo. El reloj visible indica 7:59 p. m. y fecha 11/1/2026, consistente con el domingo 1 de noviembre previsto para la sesión.

[← Volver al seguimiento del Sprint 1](Sprint-1)

---

## Acta 03 · Iteración 1, semana 3

| Campo | Información |
|---|---|
| Fecha | Lunes, 19 de octubre de 2026 |
| Horario | 8:00–9:00 p. m. · Colombia (GMT-5) |
| Medio | Huddle de Slack |
| Participantes | Hernán Enrique Gordillo Garzón; Donaldo Andrés Gándara Correa; Oscar Andrés Rondón Estupiñán; Tibisay Paola Tarazona Uribe |
| Objetivo | Planear el avance de la primera semana de la iteración 1 y repartir responsabilidades. |
| Elaboración del acta | 25 de octubre de 2026. |

### Acuerdos y compromisos

| Responsable | Compromisos para el domingo 25 de octubre (11:59 p. m., GMT-5) |
|---|---|
| Tibisay | Avanzar HU01 (catálogo de álbumes) y organizar el tablero con responsables y la planificación de las tres iteraciones. |
| Hernán | Avanzar HU02 (detalle del álbum) y la integración inicial con la API REST, coordinando modelos con HU01. |
| Donaldo | Preparar la arquitectura y la estructura base: diagramas de clases, paquetes y componentes con MVVM, Repository y Service Adapter. |
| Óscar | Preparar la estrategia de pruebas (E2E manual y automatizada con Espresso) con los escenarios iniciales, el README de construcción, el acta W3 y la retrospectiva del Inception. |
| Todos | Aportar código mediante GitFlow (PR hacia `develop` con squash and merge) y comprobar que el proyecto compila localmente. |

**Actividades individuales recordadas:** Parcial 1, Retrospectiva Inception W3 y autoevaluación/coevaluación del Inception (cuatro formularios por integrante), con vencimiento el 25 de octubre.

### Evidencia documental

La sesión del lunes 19 de octubre no quedó en captura. Como evidencia de la reunión del equipo en la semana 3 se adjunta la captura de la **sesión de revisión final de la entrega**:

| Campo | Información |
|---|---|
| Fecha | Domingo, 25 de octubre de 2026 · 4:14 p. m. (GMT-5) |
| Medio | Huddle de Slack, con pantalla compartida de la wiki |
| Participantes | Donaldo Gándara, Hernán Gordillo, Tibisay Tarazona y Óscar Rondón |
| Objetivo | Revisar en conjunto el repositorio y la wiki antes del cierre del avance de la iteración 1. |

<img width="1100" height="662" alt="acta03-huddle-25oct" src="https://github.com/user-attachments/assets/129f534e-0489-4739-babe-d9402c9f1036" />

---

## Acta 02 · Inception semana 2

| Campo | Información |
|---|---|
| Fecha | Miércoles, 14 de octubre de 2026 |
| Horario | 8:00–10:00 p. m. · Colombia (GMT-5) |
| Medio | Slack |
| Participantes | Hernán Enrique Gordillo Garzón; Donaldo Andrés Gándara Correa; Oscar Andrés Rondón Estupiñán; Tibisay Paola Tarazona Uribe |
| Objetivo | Distribuir los ajustes para cerrar el Inception y atender la retroalimentación de la semana 1. |
| Elaboración del acta | 18 de octubre de 2026. |

### Acuerdos y compromisos

| Responsable | Compromisos para el cierre de la semana 2 |
|---|---|
| Donaldo · UX/UI | Incorporar el selector Visitante/Coleccionista; separar HU01–HU06 de las acciones exclusivas de HU07–HU08; exportar las capturas y compartirlas con Hernán. |
| Hernán · Backlog | Consolidar el backlog y el plan por sprint; reunir en una página por HU su historia, criterios, puntos, sprint, tareas enlazadas y diseño; dejar Inception como índice. |
| Tibisay · Tablero y actas | Verificar acceso al tablero, fechas de milestones, campos visibles y etiquetas HU de los 35 issues; documentar las reuniones de ambas semanas y corregir el medio de reunión a Slack. |
| Óscar · Wiki y entrega | Organizar secciones y navegación por sprint; mantener la trazabilidad de la retroalimentación; revisar el acceso sin sesión y enviar por Coursera el enlace del repositorio. |

Los compromisos corresponden al reparto de trabajo confirmado de la sesión; su registro no implica que estuvieran terminados durante la reunión. El seguimiento de las correcciones se consulta en [Retroalimentación semana 1](Retroalimentación-semana-1).

### Evidencia documental

Esta acta documenta la sesión. No se dispone de captura ni grabación de la reunión.

---

## Acta 01 · Inception semana 1

### 1. Información general

| Campo | Información |
|---|---|
| **Proyecto** | Vinilos |
| **Equipo** | ChatGP Team |
| **Etapa** | Inception – Semana 1 |
| **Fecha** | Viernes, 9 de octubre de 2026 |
| **Hora de inicio** | 1:00 p. m. |
| **Hora de finalización** | 2:00 p. m. |
| **Duración** | 1 hora |
| **Zona horaria** | Colombia (GMT-5) |
| **Medio** | Slack |
| **Tema** | Definición del contrato y acuerdos de trabajo del equipo |

### 2. Integrantes del equipo

| Integrante | Correo institucional | Usuario GitHub |
|---|---|---|
| Hernán Enrique Gordillo Garzón | h.gordillog@uniandes.edu.co | [@h-gordillog](https://github.com/h-gordillog) |
| Tibisay Paola Tarazona Uribe | t.tarazona@uniandes.edu.co | [@Tibisaytarazona](https://github.com/Tibisaytarazona) |
| Oscar Andrés Rondón Estupiñán | o.rondon@uniandes.edu.co | [@Osaron](https://github.com/Osaron) |
| Donaldo Andrés Gándara Correa | d.gandara@uniandes.edu.co | [@gandaraco](https://github.com/gandaraco) |

### 3. Objetivo de la reunión

Establecer los acuerdos de trabajo del equipo ChatGP Team para el desarrollo del proyecto Vinilos, definiendo los mecanismos de comunicación, colaboración, organización, seguimiento de actividades, control de calidad y gestión del repositorio.

### 4. Temas tratados y decisiones

#### 4.1. Comunicación efectiva

Se establecieron los siguientes acuerdos:

- Mantener una comunicación constante y respetuosa entre los integrantes.
- Utilizar WhatsApp y Slack como canales de comunicación.
- Responder oportunamente los mensajes relacionados con las actividades del curso.
- Informar cualquier dificultad, retraso o impedimento que pueda afectar el cumplimiento de las actividades.

#### 4.2. Cumplimiento de responsabilidades

Se acordó que cada integrante deberá:

- Completar las tareas asignadas dentro de los plazos establecidos.
- Entregar su trabajo con suficiente anticipación para permitir la revisión.
- Participar activamente en las reuniones, decisiones y actividades del proyecto.
- Colaborar con los demás integrantes cuando se presenten dificultades.

#### 4.3. Calidad del trabajo

Antes de integrar o entregar cualquier actividad, el equipo verificará:

- El cumplimiento de los requerimientos establecidos.
- Los criterios de evaluación de la asignatura.
- Los estándares de calidad acordados.
- La correcta integración de los componentes desarrollados.

#### 4.4. Reuniones semanales

Se definió una franja obligatoria de reunión semanal:

| Aspecto | Acuerdo |
|---|---|
| **Día** | Lunes |
| **Horario** | 8:00 p. m. a 9:00 p. m. |
| **Duración** | 1 hora |
| **Medio** | Slack |
| **Asistencia** | Obligatoria para los cuatro integrantes |

Se podrán programar reuniones adicionales según las necesidades del proyecto.

Cada reunión se documentará en la página de Actas de reunión de la Wiki.

#### 4.5. Metodología de trabajo

El equipo adoptará una metodología colaborativa apoyada en prácticas ágiles.

Se establecieron las siguientes prácticas:

- Revisar semanalmente los requerimientos y entregables.
- Distribuir las actividades de manera equitativa.
- Establecer responsables y fechas de cumplimiento.
- Utilizar GitHub para gestionar el código fuente y dar seguimiento a los cambios.
- Compartir documentos y recursos mediante Microsoft OneDrive.
- Revisar conjuntamente los entregables antes de su presentación.
- Tomar decisiones técnicas y organizativas mediante discusión y consenso.
- Evaluar el desempeño del equipo al finalizar cada iteración e identificar oportunidades de mejora.

#### 4.6. Gestión de actividades en GitHub

Se acordó que toda actividad deberá registrarse como un Issue en el tablero del proyecto.

Cada Issue deberá incluir:

- Responsable asignado.
- Milestone correspondiente.
- Etiquetas de identificación.

El tablero utilizará los siguientes estados:

1. TO-DO
2. Diseño
3. Implementación
4. Integración
5. Pruebas
6. Done

Cada tarjeta deberá actualizarse conforme avance el trabajo.

#### 4.7. Estrategia de ramas

Cada funcionalidad se desarrollará en una rama creada desde `develop`, utilizando la convención:

`feature/HUxx-descripcion`

#### 4.8. Pull Requests e integración

Se establecieron las siguientes reglas:

- Todo Pull Request deberá contar con revisión de código.
- Las pruebas locales deberán ejecutarse exitosamente.
- Cada Pull Request requerirá la aprobación de al menos otro integrante.
- La integración a `develop` se realizará mediante **squash and merge**.
- El paso a `main` para generar releases requerirá ejecutar todas las pruebas en diferentes versiones de dispositivos y APIs de Android.

### 5. Compromisos del equipo

| N.º | Compromiso | Responsable | Plazo o frecuencia |
|---|---|---|---|
| 1 | Participar en las reuniones semanales obligatorias | Todos los integrantes | Lunes, 8:00 p. m. – 9:00 p. m. |
| 2 | Mantener comunicación constante, respetuosa y oportuna | Todos los integrantes | Permanente |
| 3 | Cumplir las tareas asignadas | Cada integrante | Según las fechas acordadas |
| 4 | Informar oportunamente impedimentos o retrasos | Cada integrante | Cuando se presenten |
| 5 | Registrar y actualizar las tareas en GitHub | Responsable de cada tarea | Durante el desarrollo |
| 6 | Realizar revisión conjunta de los entregables | Todos los integrantes | Antes de cada entrega |
| 7 | Cumplir las reglas de ramas, Pull Requests e integración | Integrantes que desarrollen código | Durante el desarrollo |
| 8 | Evaluar el desempeño e identificar oportunidades de mejora | Todos los integrantes | Al finalizar cada iteración |

### 6. Conclusiones

Se estableció el contrato de equipo de ChatGP Team como documento de referencia para organizar el trabajo colaborativo del proyecto Vinilos.

Los acuerdos contemplan la comunicación, la participación, el cumplimiento de responsabilidades, la calidad de los entregables, la gestión de actividades y las prácticas de desarrollo e integración de código.

La franja de reunión semanal quedó establecida para los lunes de 8:00 p. m. a 9:00 p. m., mediante Slack, con asistencia obligatoria de los cuatro integrantes.

### 7. Documentos relacionados

- [Contrato de equipo – ChatGP Team](https://github.com/Osaron/vinilos-android/wiki/Reglas-de-trabajo-y-contrato)
- [Repositorio GitHub – Vinilos](https://github.com/Osaron/vinilos-android)

### 8. Seguimiento

Los compromisos establecidos en el contrato de equipo serán objeto de seguimiento durante las reuniones semanales.

Las nuevas decisiones, los impedimentos y los acuerdos adicionales se documentarán en las actas correspondientes.



### Evidencia adicional de Hernán · issue #52

En `develop` `297bcd3`, se repitió tres veces la prueba de 20 recorridos HU04 en AVD API 35 (3/3 aprobadas), además de un diagnóstico con espera (1/1), 7 pruebas JVM de corrutinas/ViewModels y 9 pruebas de navegación. En el diagnóstico con espera, PSS y heap Java disminuyeron después de 5 segundos y otra solicitud de GC; esto es compatible con liberación diferida en esa ejecución, pero no descarta fugas en general. El reporte registra las mediciones en emulador y conserva las limitaciones: [informe y resultados](https://github.com/Osaron/vinilos-android/wiki/Perfilamiento-HU04-y-HU06-issue-52). Después se completaron los diagnósticos adicionales indicados abajo y se cerró el issue con sus limitaciones documentadas.

> **Aclaración posterior de Hernán:** el profesor indicó realizar las mediciones con emuladores y no hay mediciones físicas confirmadas. Las referencias históricas de esta acta a teléfonos físicos deben conciliarse; no se requieren teléfonos físicos para continuar estas pruebas. Las cifras atribuidas a Firebase se conservan como fueron reportadas por el equipo, pendientes de confirmar el tipo de entorno.

**Seguimiento adicional #52:** se completaron 100 recorridos HU04 en AVD API 35 y la memoria disminuyó después de una espera y GC. Se comparó el mapeo real del adaptador de artista con una carga sintética en el hilo principal y con `Dispatchers.Default`; el bloque medido se ejecutó fuera del hilo principal con Default. Son diagnósticos acotados, sin garantía general de ausencia de fugas ni mejora de latencia real. [Informe y registros](https://github.com/Osaron/vinilos-android/wiki/Perfilamiento-HU04-y-HU06-issue-52).
