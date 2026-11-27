# Sprint 3 – Estrategia de pruebas

## Objetivo y alcance

Validar el MVP HU05, HU06 y HU08 y las historias adicionales HU09, HU10 y HU12, junto con la regresión de los recorridos ya entregados. Los adelantos de W6 se vuelven a comprobar sobre el APK final del Sprint 3. El [estado por historia](Sprint-3-‐-Historias-de-usuario) distingue ramas intermedias, develop y release.

## Estrategia acumulativa de las tres iteraciones

| Iteración | Qué se incorpora a la regresión de cierre | Fuentes |
|---|---|---|
| Sprint 1 | Catálogo y detalle de álbumes (HU01 y HU02). | [Estrategia Sprint 1](Sprint-1-‐-Estrategia-de-pruebas) · [Artefactos Sprint 1](Sprint-1-‐-Artefactos-de-prueba) |
| Sprint 2 | Listado y detalle de artistas y creación de álbumes (HU03, HU04 y HU07), además de los recorridos del Sprint 1. | [Estrategia Sprint 2](Sprint-2-‐-Estrategia-de-pruebas) · [Artefactos Sprint 2](Sprint-2-‐-Artefactos-de-prueba) |
| Sprint 3 | Regresión de HU01 a HU08 y ampliaciones de la iteración, con evidencia por historia, entorno y tipo de prueba. | [Matriz MVP W8](Matriz-de-evidencias-del-MVP-W8) · [Artefactos Sprint 3](Sprint-3-‐-Artefactos-de-prueba) · [Ampliaciones W8](Historias-adicionales-W8) |

La estrategia conserva los escenarios de las iteraciones anteriores. La matriz y los artefactos identifican qué recorridos se ejecutaron con Espresso, BackVynils, exploración y herramientas de accesibilidad, y qué evidencia corresponde a cada corte.

## Niveles de prueba

| Nivel | Alcance | Herramientas y evidencia |
|---|---|---|
| Unitarias | Estados del ViewModel, validaciones, selección, éxito y error | JUnit y pruebas de corrutinas. |
| Contrato controlado | Rutas, IDs, respuestas HTTP, errores y red | Retrofit y MockWebServer. |
| Interfaz | Navegación, guardado, cancelación, reintento y visibilidad según coleccionista activo | Espresso con repositorios controlados. |
| Backend real | Correspondencia de IDs y datos persistidos | Backend aislado con datos nuevos; registrar URL, versión y resultados. |
| Exploración y accesibilidad | Recorridos completos, foco, TalkBack, fuente ampliada y regreso | Registrar dispositivo/API, APK y resultado por caso. |
| Desempeño | Tiempo de respuesta de interfaz, memoria y operaciones fuera del hilo principal | Perfilamiento en emulador con versión, escenario y repeticiones comparables. |

## Entornos

Se utilizan emuladores porque el equipo no dispone de dispositivos físicos. La matriz de regresión Android comprende API 21, 29 y 34 cuando la ejecución de CI lo acredita. Cualquier otra API se identifica en su reporte. Los resultados de emuladores se documentan con ese alcance.

Para cada ejecución registrar commit, APK o SHA-256 cuando corresponda, API, backend utilizado, resultado y enlace al reporte. Mantener las credenciales fuera de la wiki.

## Entrada

- Cambio integrado en la rama que se va a probar, con dependencias identificadas.
- Datos de prueba disponibles y backend operativo para los casos reales.
- Casos asociados a los criterios de aceptación de cada historia.

## Salida del cierre

- Pruebas de los recorridos del MVP y de las adicionales incluidas en la entrega aprobadas sobre el corte final.
- Compatibilidad comprobada en la matriz de emuladores registrada.
- Defectos identificados con resultado de corrección o impacto pendiente explícito.
- APK de la release descargado e instalado y recorrido básico registrado.
- Artefactos, fuentes de las gráficas de velocidad y estado de cada historia coherentes con la release.

## Seguimiento al 19 de noviembre de 2026

HU12 cuenta con cinco escenarios Espresso aprobados en cada API 21, 29 y 34, pruebas unitarias y de contrato y cuatro pruebas del servicio contra BackVynils real. Los [artefactos](Sprint-3-‐-Artefactos-de-prueba) conservan los reportes. La [evidencia específica de HU12](HU12-Calidad-en-emulador) registra comprobaciones automáticas de accesibilidad, casos de exploración y mediciones de tiempo y PSS en API 21/34 con fuente 100 %/130 %. El [recorrido automatizado con TalkBack](HU12-TalkBack-en-emulador) pasó en API 29 con fuente 100 %/130 %, conservando foco, gestos y textos enviados al sintetizador. Se documenta una mejora pendiente de conservación del foco; no se realizó escucha humana de audio. La publicación en la release final se verifica al cierre.

## Revisión de accesibilidad de todas las historias (21 de noviembre de 2026)

La revisión de accesibilidad cubre las 8 historias del MVP y las ampliaciones HU09, HU10 y HU12 en tres niveles:

| Nivel | Cómo | Cuándo |
|---|---|---|
| Automático | `AppAccessibilityTest` revisa 13 pantallas con Accessibility Test Framework (el motor de Accessibility Scanner) con fuente 100 %, fuente 130 %, horizontal y estados de error, vacío y validación. Falla si aparece un hallazgo de tipo ERROR | En cada PR, en la CI de API 21, 29 y 34 |
| Manual | Accessibility Scanner pantalla por pantalla sobre la app con BackVynils, con captura de cada resultado en `docs/accesibilidad/scanner/` | Antes de integrar cambios de interfaz y al cierre del sprint |
| Lector de pantalla | Recorrido con TalkBack de una tarea por historia | Al cierre del sprint, sobre la versión final |

Cada hallazgo se registra como issue con la etiqueta `accessibility` y se corrige antes de integrar; la prueba automática evita que vuelva a aparecer. Resultados, capturas, issues (#131–#136) y decisiones en el [análisis de accesibilidad](Sprint-3-‐-Análisis-de-accesibilidad) ([PR #129](https://github.com/Osaron/vinilos-android/pull/129)).

[← Volver a Sprint 3](Sprint-3)
