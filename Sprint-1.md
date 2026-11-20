# Sprint 1

**Historias de usuario del sprint:** HU01, HU02 · **HU acumuladas al cierre:** 2

## Subsecciones

- [[Historias de usuario|Sprint 1 ‐ Historias de usuario]]
- [[Diseño arquitectónico|Sprint 1 ‐ Diseño arquitectónico]]
- [[Estrategia de pruebas|Sprint 1 ‐ Estrategia de pruebas]]
- [[Artefactos de prueba|Sprint 1 ‐ Artefactos de prueba]]
- [[Retrospectiva|Sprint 1 ‐ Retrospectiva]]
- [Gráfica de velocidad y reflexión de estimación](Estimación-y-velocidad-de-la-Iteración-1)


## Cierre y revisión de la entrega

**Fecha registrada para Sprint 1:** 1 de noviembre de 2026, 11:59 p. m., Colombia (GMT-5), confirmada directamente en Coursera el 31 de octubre al revisar Entrega de la iteración 1 W4.

### Estado al 31 de octubre de 2026

HU01 y HU02 están implementadas en develop. Los issues #1 a #8 se cerraron con evidencia de implementación y pruebas. El [PR #47](https://github.com/Osaron/vinilos-android/pull/47) agrega escenarios y corrige BUG-01. Los resultados detallados se conservan en Artefactos de prueba; las pruebas contra backend real son opt-in y se distinguen de las pruebas con repositorio controlado.

El [PR #48](https://github.com/Osaron/vinilos-android/pull/48), desde release/0.1.0-sprint1 hacia main, sustituye al PR #42 cerrado por conflictos. Conserva todo el código de develop 700475e y actualiza documentación; GitHub confirmó que puede integrarse sin conflictos. Su CI está en curso; todavía requiere aprobación. **Release final y APK actualizados pendientes:** el release v0.1.0-w3 es el avance anterior y no incluye automáticamente los cambios posteriores.

### Checklist de entrega

- [x] Catálogo HU01 y detalle HU02 integrados en develop.
- [x] Evidencia de pruebas registrada en Artefactos de prueba.
- [x] Guía de construcción y ejecución actualizada en README mediante PR #39.
- [x] Issues de implementación HU01/HU02 cerrados con trazabilidad.
- [x] Tablero sincronizado: los ocho issues HU01/HU02 cerrados pasaron a Done; vista observada con 9 tarjetas Done, 28 TO-DO y cero en Diseño, Implementación, Integración y Pruebas.
- [ ] Confirmar la entrega en Coursera de Retrospectiva Inception W3: el documento de la wiki ya existe. La [retrospectiva del Sprint 1](Sprint-1-‐-Retrospectiva) está documentada con resultados, dificultades y acciones de mejora; corresponde a una etapa distinta de la retrospectiva del Inception.
- [ ] Revisión de otro integrante e integración del PR de release.
- [ ] Verificar checks del commit final; publicar tag, release y APK del mismo commit. La consulta de checks de develop 700475e devolvió cero checks; las ejecuciones anteriores aprobadas no se atribuyen a ese SHA.
- [ ] Completar enlaces y evidencias exigidos por la rúbrica vigente y confirmar envío en Coursera.

Antes del envío revisar la rúbrica y el [seguimiento de retroalimentación](Retroalimentación-semana-1). No marcar comentarios como resueltos sin evidencia.


## Rúbrica W4 verificada en Coursera

[Fuente oficial](https://www.coursera.org/learn/ingenieria-de-software-para-aplicaciones-moviles/supplement/KVcUl/llego-la-hora-de-la-iteracion-1-de-desarrollo). Prácticas ágiles: 15 puntos; documentación: 5; diseño y construcción: 40; calidad: 40. Se exigen diagramas de clases, paquetes y componentes, patrones MVVM/Repository/Service Adapter, API REST, README reproducible, escenarios por HU, resultados y defectos, compatibilidad desde Android L y release/APK en main.

No se exige video de demostración en estas instrucciones. La evidencia de reuniones W3 y W4 puede ser acta, bitácora o video. La reunión W4 del 1 de noviembre está documentada en el [Acta 04, con captura de los cuatro integrantes](Actas-de-reunión#acta-04--cierre-de-sprint-1-semana-4). Queda por confirmar el registro de este enlace y el envío en la actividad de Coursera.

[Checklist y preparación de cierre en el PR de release](https://github.com/Osaron/vinilos-android/blob/release/0.1.0-sprint1/docs/entrega-sprint1.md). El reparto previamente acordado por el equipo se conserva; la reunión confirma responsables y avances reales.
