# Sprint 2 – Historias de usuario

> **Release oficial actual:** [v0.3.1-w6-dispatchers](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6-dispatchers) · [descargar APK](https://github.com/Osaron/vinilos-android/releases/download/v0.3.1-w6-dispatchers/vinilos-v0.3.1-w6-dispatchers-debug.apk). Código `main` `8d9294d`: HU08 y PR #107. SHA-256 `437386f1851691ee8a6cfc41957dde0254b745a5a1b74ed4f93fc53bf7f46755`. La versión interna continúa en 0.3.1 (4).

> **Actualización de release:** [v0.3.1-w6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.1-w6) fue la release anterior en `main` `984b3fd` e incluye el envío de HU08 mediante [PR #105](https://github.com/Osaron/vinilos-android/pull/105). [Descargar APK](https://github.com/Osaron/vinilos-android/releases/download/v0.3.1-w6/vinilos-v0.3.1-w6-debug.apk) · [CI aprobada API 21/29/34](https://github.com/Osaron/vinilos-android/actions/runs/43782097855). Las referencias a v0.3.0-w6 abajo describen el corte anterior.

Historias de usuario planeadas para el Sprint 2 (detalle completo de cada HU en el [[Backlog de producto]]).

| Id | Historia de usuario | Rol | Puntos |
|---|---|---|---:|
| HU03 | Consultar el listado de artistas | Visitante | 3 |
| HU04 | Consultar la información detallada de un artista | Visitante | 3 |
| HU07 | Crear un álbum | Coleccionista | 5 |
| | **Total** | | **11** |

Al cierre del sprint se tendrán **5 historias de usuario acumuladas**.

## Estado de implementación

| Id | Estado | Pull request |
|---|---|---|
| HU03 | Integrada en `develop`: listado de músicos y bandas, búsqueda, estados y selección; incluye validación del listado contra BackVynils real. | [#60](https://github.com/Osaron/vinilos-android/pull/60), [#62](https://github.com/Osaron/vinilos-android/pull/62) |
| HU04 | Integrada en `develop`: detalle de músico o banda, navegación y estados. La revisión de memoria y corrutinas se documentó en #52. | [#73](https://github.com/Osaron/vinilos-android/pull/73), [#74](https://github.com/Osaron/vinilos-android/pull/74), [perfilamiento](https://github.com/Osaron/vinilos-android/wiki/Perfilamiento-HU04-y-HU06-issue-52) |
| HU07 | Integrada en develop (versión 0.2.0): formulario, validaciones, envío a POST /albums y manejo de éxito y error. 12 pruebas unitarias y 7 escenarios E2E con CI verde en API 21, 29 y 34 | [#57](https://github.com/Osaron/vinilos-android/pull/57), [#61](https://github.com/Osaron/vinilos-android/pull/61), [#68](https://github.com/Osaron/vinilos-android/pull/68) |

## Avances adicionales integrados

Estas historias están planificadas en el Sprint 3; se registran aquí como adelantos y no se suman a los 11 puntos planeados del Sprint 2.

| Id | Avance | Evidencia |
|---|---|---|
| HU05 | Listado de coleccionistas integrado; la historia [#55](https://github.com/Osaron/vinilos-android/issues/55) permanece abierta para validaciones adicionales. | [#65](https://github.com/Osaron/vinilos-android/pull/65), [#66](https://github.com/Osaron/vinilos-android/pull/66), [#67](https://github.com/Osaron/vinilos-android/pull/67) |
| HU06 | Detalle de coleccionista integrado; navegación y pruebas registradas. | [#75](https://github.com/Osaron/vinilos-android/pull/75), [historia #56](https://github.com/Osaron/vinilos-android/issues/56) |
| HU08 | Formulario, selección de álbum y envío integrados en `develop`; recorrido validado en emulador con backend local aislado. | [#97](https://github.com/Osaron/vinilos-android/pull/97), [#101](https://github.com/Osaron/vinilos-android/pull/101), [#100](https://github.com/Osaron/vinilos-android/pull/100), [#103](https://github.com/Osaron/vinilos-android/pull/103), [evidencia integrada](https://github.com/Osaron/vinilos-android/wiki/Actas-de-reuni%C3%B3n#validaci%C3%B3n-integrada-de-hern%C3%A1n--15-de-noviembre) |

**Release anterior:** [release v0.3.0-w6](https://github.com/Osaron/vinilos-android/releases/tag/v0.3.0-w6) · [descarga directa](https://github.com/Osaron/vinilos-android/releases/download/v0.3.0-w6/vinilos-v0.3.0-w6-debug.apk) (`main` `0c5952a`). La validación posterior de HU08 integrada y PR #104 corresponde a `develop` `297bcd3`, posterior a ese corte; no se atribuye al APK de esa release anterior.

[[Diseño arquitectónico|Sprint 2 ‐ Diseño arquitectónico]] · [[Estrategia de pruebas|Sprint 2 ‐ Estrategia de pruebas]] · [[Artefactos de prueba|Sprint 2 ‐ Artefactos de prueba]]

[[← Volver a Sprint 2|Sprint 2]]
