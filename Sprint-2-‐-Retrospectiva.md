# Retrospectiva de la Iteración 2 de Vinilos

[Gráfica de velocidad y estimación](Estimación-y-velocidad-de-la-Iteración-2)

![Sprint 2: 11 puntos planificados y 11 entregados](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/velocidad/velocidad-sprint-2.png)

## Situación

Empezamos la Iteración 2 con tres historias comprometidas y 11 puntos por entregar. Queríamos que quien usara Vinilos pudiera encontrar un artista, consultar su detalle y, como coleccionista, crear un álbum. Durante la semana también adelantamos las pantallas de coleccionistas y el flujo para agregar una canción. Ese último flujo nos puso a trabajar sobre la misma historia desde cuatro frentes. El reparto quedó registrado en el [Acta 06](Actas-de-reunión#acta-06--cierre-del-sprint-2-semana-6).

## Tarea

Nos propusimos cerrar HU03, HU04 y HU07 con un APK instalable y sus pruebas. Para adelantar HU08, teníamos que conseguir que el diseño, el formulario, la selección del álbum y el guardado funcionaran juntos. Una pregunta concreta guio la prueba integrada: si alguien cambia de álbum y gira el teléfono mientras escribe, ¿se conserva lo que escribió y se guarda la canción en el álbum que eligió?

## Acción

Dividimos el flujo para que cada persona pudiera avanzar y pedir revisión sobre una parte concreta. Luego reunimos esas piezas y probamos el recorrido completo. También aprovechamos los emuladores para revisar TalkBack y observar el comportamiento de las pantallas de detalle.

| Integrante | Aporte al cierre |
|---|---|
| **Tibisay Tarazona** | Diseñó el flujo de HU08 desde el detalle del álbum, con formulario, validaciones y estados de guardado. Verificó la navegación de HU05 con TalkBack en API 21 y preparó el PR de la release W6 con HU08 completa. [Diseño](https://github.com/Osaron/vinilos-android/pull/77) · [TalkBack](https://github.com/Osaron/vinilos-android/issues/55#issuecomment-6903974303) · [PR de release](https://github.com/Osaron/vinilos-android/pull/105) |
| **Hernán Gordillo** | Implementó el formulario de HU08 y la conservación del borrador. En un emulador y con BackVynils aislado, comprobó que al rotar se conservaran los campos y que la canción se guardara en el álbum elegido. También midió memoria y navegación y trasladó el mapeo de HU04 y HU06 fuera del hilo principal. [Formulario](https://github.com/Osaron/vinilos-android/pull/97) · [Prueba integrada](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w6-hernan/hu08-integrada/VALIDACION_INTEGRADA.md) · [Perfilamiento](Perfilamiento-HU04-y-HU06-issue-52) |
| **Donaldo Gándara** | Implementó la selección de álbum y la conservación del ID al recrear la pantalla. Integró el servicio de asociación de canciones, verificó el contrato contra BackVynils y preparó el primer corte W6 con APK, SHA-256 y evidencia de CI. [Selección](https://github.com/Osaron/vinilos-android/pull/101) · [Servicio](https://github.com/Osaron/vinilos-android/pull/100) · [Primer corte](https://github.com/Osaron/vinilos-android/pull/102) |
| **Óscar Rondón** | Conectó el envío de HU08, manejó los estados de éxito y error y añadió pruebas de guardado, reintento y actualización del detalle. Revisó el diseño y el formulario y dio seguimiento a la regresión del corte. [Envío y pruebas](https://github.com/Osaron/vinilos-android/pull/103) · [Regresión](https://github.com/Osaron/vinilos-android/issues/54) |

## Resultado

- Se entregaron **11 de 11 puntos** del compromiso de HU03, HU04 y HU07. Los adelantos de HU05, HU06 y HU08 quedaron registrados en el seguimiento de la Iteración 3 para evitar duplicar puntos. [Cómputo de velocidad](Estimación-y-velocidad-de-la-Iteración-2)
- La release **v0.3.1-w6** incorporó el recorrido completo de HU08. Su CI aprobó la compilación y las pruebas instrumentadas en API 21, 29 y 34. [Release W6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6) · [CI](https://github.com/Osaron/vinilos-android/actions/runs/43782097855)
- La retroalimentación de W6 señaló la falta de la gráfica de velocidad en la wiki. Después de la calificación se publicó la gráfica con la reflexión, los puntos por historia y sus fuentes. [Seguimiento de la retroalimentación](Retroalimentación-cierre-W6)

## Qué nos dejó la coevaluación

Los cuatro integrantes completamos la coevaluación y la valoración general entre compañeros fue positiva. Al revisar lo que hicimos durante la iteración, vimos un ejemplo concreto de lo que queremos mantener: cada integrante se hizo cargo de una parte de HU08, recibió revisión y luego probamos juntos que el flujo completo funcionara. Por eso decidimos seguir repartiendo el trabajo por partes que se puedan revisar y reservar una prueba integrada antes del cierre.

La devolución sobre la gráfica de velocidad también nos mostró un punto de mejora. Para la siguiente iteración acordamos registrar la aceptación de las historias a medida que se cierran y revisar desde la wiki que se puedan abrir las evidencias que pide la rúbrica.

## Qué mantener y qué mejorar

La prueba de HU08 nos mostró el valor de revisar juntos lo que cada uno había construido. La devolución sobre la gráfica nos dejó otro aprendizaje. Habíamos hecho el trabajo, pero a quien evaluó le faltó una evidencia que debía encontrar en la wiki. En la siguiente entrega queremos revisar esos enlaces con la misma atención con la que revisamos el APK.

- **Mantener la división de los flujos que requieren varias capas.** En HU08 permitió revisar el formulario, la selección, el servicio y el envío por etapas. Reservar también una prueba integrada con el mismo corte y registrar el álbum elegido y el resultado del guardado.
- **Registrar la aceptación de cada historia en el tablero cuando ocurra.** Guardar la fecha, los puntos y la evidencia facilita cerrar la velocidad y reconstruir el trabajo pendiente durante el sprint.
- **Revisar la wiki contra la rúbrica antes de entregar.** Comprobar desde la página del sprint que se puede abrir la gráfica, el acta, los reportes y el APK. En los informes de desempeño, registrar el emulador, el commit, el escenario y las repeticiones para que las mediciones sean comparables.

## Aplicación en la planeación de la Iteración 3

La división del trabajo y la revisión cruzada funcionaron bien en HU08. Para la siguiente iteración conservamos ese reparto por flujo y acordamos vincular cada PR con su issue, solicitar revisión antes de integrar y registrar el corte y la evidencia de las pruebas. La distribución del trabajo y los acuerdos quedaron registrados en el [Acta 07](Actas-de-reunión#acta-07--planeación-del-sprint-3-semana-7).

[[← Volver a Sprint 2|Sprint 2]]
