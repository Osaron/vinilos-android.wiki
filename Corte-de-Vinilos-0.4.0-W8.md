# Corte de Vinilos 0.4.0 · W8

**21 de noviembre de 2026.** [Release v0.4.0-w8 publicada](https://github.com/Osaron/vinilos-android/releases/tag/v0.4.0-w8) tras aprobar la CI e integrar el [PR #127](https://github.com/Osaron/vinilos-android/pull/127). [Descargar APK](https://github.com/Osaron/vinilos-android/releases/download/v0.4.0-w8/vinilos-v0.4.0-w8-debug.apk).

## Código y APK

- La ejecución compiló el merge de prueba `4dfc70223bb8d4e7a15323e4c36fe89fff92b4d3`. Su árbol Git coincide con el de la rama del PR y con el del commit publicado en main, `6d64f34f2042efa98a2e1c307b1eb0ae7861e853`.
- APK debug 0.4.0, código de versión 5, paquete `co.edu.uniandes.vinilos`, Android 5.0 (API 21) como mínimo. Firma del APK verificada.
- SHA-256 del artefacto `vinilos-debug`: `2b26ad07a2ba0bfb520904ce2242aaee86c6afa2ffd83f62caaa5ace4e9e85e8`.

## Resultados de CI

[Compilación, Lint y pruebas instrumentadas](https://github.com/Osaron/vinilos-android/actions/runs/44919003898). Cifras extraídas del resumen HTML de cada emulador.

| Android API | Pruebas informadas | Fallos | Omitidas |
|---|---:|---:|---:|
| 21 | 81 | 0 | 5 |
| 29 | 82 | 0 | 6 |
| 34 | 82 | 0 | 6 |

La [matriz de evidencias del MVP](Matriz-de-evidencias-del-MVP-W8) cruza los reportes de esta ejecución con HU01 a HU08.

## Verificación de entrega

- [x] Integrar el PR aprobado a main y cotejar el árbol del commit con el árbol probado en CI.
- [x] Crear el tag `v0.4.0-w8` y publicar el APK de CI con su SHA-256.
- [x] Descargar el APK publicado y comprobar su SHA-256 e identidad binaria con el artefacto de CI.
- [ ] Instalar el APK descargado en API 21 y probar el arranque con BackVynils. El emulador local no arrancó durante la verificación del candidato.
- [x] Registrar los enlaces de la release y la descarga en esta página.


## Candidato posterior del 22 de noviembre

El candidato de develop `f915d34` incorpora accesibilidad, perfilamiento de HU09/HU10 y el ícono nuevo. Su árbol coincide con el merge de prueba `52ffb79` de la [CI del PR #129](https://github.com/Osaron/vinilos-android/actions/runs/45063258773), que aprobó API 21, 29 y 34.

El artefacto `vinilos-debug` de esa ejecución declara versión 0.4.0 (5), minSdk 21 y SHA-256 `c1a9b9ad389b31e7a0614dec68b0963f00be823cbfbdb8ae653e16ae329b4e9c`. Para adoptar este corte en la entrega queda confirmar el alcance del equipo, integrar a main y publicar un tag nuevo con el APK verificado. [Matriz del MVP](Matriz-de-evidencias-del-MVP-W8).

## Avance W7 publicado

El [PR #137](https://github.com/Osaron/vinilos-android/pull/137) quedó integrado a main en `1be386e` con versión **0.4.1** y código de versión **6**. Se verificó que el árbol coincide con el merge de prueba `94caeee` de la [CI del corte](https://github.com/Osaron/vinilos-android/actions/runs/45077444726). Pasaron build y pruebas instrumentadas en API 21, 29 y 34.

- [Pre-release v0.4.1-w7](https://github.com/Osaron/vinilos-android/releases/tag/v0.4.1-w7) · [Descargar APK](https://github.com/Osaron/vinilos-android/releases/download/v0.4.1-w7/vinilos-v0.4.1-w7-debug.apk).
- SHA-256: `58142855c994e3674d32d9a63e57ff0255fc41387f3ffffe32b371d7c0345dd1`. El APK descargado de GitHub coincide byte por byte con el de CI.
- [x] El 22 de noviembre se instaló el APK publicado en Android Studio (Nexus 5, Android 5.0, API 21). Se verificó la versión 0.4.1 (6), el arranque, la carga de cinco álbumes desde BackVynils local y la apertura del detalle de «Buscando América». La prueba se hizo en una copia del emulador porque la versión anterior tenía una firma distinta.
- La foto de la reunión se incorpora al [Acta 07](Actas-de-reunión#acta-07--planeación-del-sprint-3-semana-7) cuando esté disponible.
