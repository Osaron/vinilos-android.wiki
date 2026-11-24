# Sprint 3 – Historias de usuario

Historias de usuario planeadas para el Sprint 3 (detalle completo de cada HU en el [[Backlog de producto|Inception]]).

| Id | Historia de usuario | Rol | Puntos |
|---|---|---|---:|
| HU05 | Consultar listado de coleccionistas | Visitante | 3 |
| HU06 | Consultar la información detallada de un coleccionista | Visitante | 3 |
| HU08 | Asociar tracks con un álbum | Coleccionista | 5 |
| | **Total** | | **11** |

Al cierre del sprint se tendrán **8 historias de usuario acumuladas**.

### Historias adicionales (ampliación del MVP)

Acordadas por el equipo el 14 de noviembre de 2026. Se planean con la misma metodología de las historias del MVP.

| Id | Historia de usuario | Rol | Puntos | Responsable |
|---|---|---|---:|---|
| [[HU09|HU09 Comentar un álbum]] | Comentar un álbum | Coleccionista | 3 | @Osaron |
| [[HU10|HU10 Agregar artistas favoritos]] | Agregar artistas favoritos | Coleccionista | 5 | @Osaron |
| [[HU12|HU12 Agregar músicos a una banda]] | Agregar músicos a una banda | Coleccionista | 3 | @Tibisaytarazona |
| | **Total adicionales** | | **11** | |

**Ampliación W8** (una historia por integrante, [plan de cierre](Plan-de-cierre-W8)): HU11 (Tibisay, [#140](https://github.com/Osaron/vinilos-android/issues/140)), HU13 (Hernán, [#138](https://github.com/Osaron/vinilos-android/issues/138)), HU14 (Donaldo, [#139](https://github.com/Osaron/vinilos-android/issues/139)) y HU15 (Óscar, [#141](https://github.com/Osaron/vinilos-android/issues/141)). Criterios, diseño y resultados en [Historias adicionales W8](Historias-adicionales-W8). HU15 está en revisión en el [PR #142](https://github.com/Osaron/vinilos-android/pull/142).

Con las adicionales, el sprint cierra con **11 historias de usuario acumuladas**.

## Estado de implementación

| Id | Estado | Pull request |
|---|---|---|
| HU05 | Listado integrado como adelanto; pruebas reales y validaciones documentadas. Historia #55 sigue abierta para conciliar el cierre. | [#65–#67](https://github.com/Osaron/vinilos-android/pull/67) |
| HU06 | Detalle integrado como adelanto; revisar aceptación en el APK final del Sprint 3. | [#75](https://github.com/Osaron/vinilos-android/pull/75) |
| HU08 | Asociación integrada y publicada en W6 como adelanto. Conciliar su aceptación al cierre. | [#103](https://github.com/Osaron/vinilos-android/pull/103), [#105](https://github.com/Osaron/vinilos-android/pull/105) |
| HU09 | Comentarios integrados en develop mediante PR #119, commit 4575bd2. Pruebas API 21/29/34 aprobadas. Evidencia real de Hernán enlazada en el reporte de integración. | [#112](https://github.com/Osaron/vinilos-android/pull/112), [#119](https://github.com/Osaron/vinilos-android/pull/119) |
| HU10 | Favoritos integrados en develop junto con HU12 mediante PR #119, commit 4575bd2. Pruebas API 21/29/34 aprobadas. Falta validación del APK final. | [#113](https://github.com/Osaron/vinilos-android/pull/113), [#119](https://github.com/Osaron/vinilos-android/pull/119) |
| HU12 | Flujo integrado en develop mediante #116, commit f7b7843. Evidencia adicional integrada por #117. Ocho casos de HU12 aprobados por API 21/29/34 en la integración 0d2043d del PR #119. Corrección de foco integrada en develop `5550e8b` mediante #122. Falta inclusión en la release final. | [#114](https://github.com/Osaron/vinilos-android/pull/114), [#116](https://github.com/Osaron/vinilos-android/pull/116) |

Corte de verificación: 19 de noviembre de 2026. La integración de un PR en una rama intermedia se registra separadamente de su llegada a develop y a la release.

[[← Volver a Sprint 3|Sprint 3]]

[Resultados de la integración HU09/HU10/HU12](Integración-Sprint-3-HU09-HU10-HU12).
