# Integración de HU09, HU10 y HU12 — Sprint 3

Corte probado: `0d2043d6daf074419c82fd19d5e7cac09cdde6ab`, [PR #119](https://github.com/Osaron/vinilos-android/pull/119). La rama combina comentarios de álbum, favoritos del coleccionista y asociación de músicos a bandas sobre develop con el PR #117. Incorpora la corrección de identidad activa inexistente revisada en el PR #118.

## Comportamiento integrado

- Desde el detalle del álbum se abre el formulario de comentarios y se conservan sus validaciones y estados.
- El detalle del artista ofrece favoritos de HU10 y, para bandas con coleccionista activo, agregar músicos de HU12.
- El selector elimina una identidad que ya no aparece tras una respuesta correcta, incluida una lista vacía. Durante carga o error conserva la selección.
- Las pruebas de HU10 y HU12 usan repositorios controlados para las funciones vecinas y restauran las dependencias al terminar.

## Pruebas de interfaz de la integración

[Ejecución Android](https://github.com/Osaron/vinilos-android/actions/runs/44660121745).

| API | Suite | Casos | Fallos | Omitidos | Evidencia |
|---|---|---|---|---|---|
| 21 | CommentAlbumTest | 5 | 0 | 0 | [Reporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/integracion-sprint3/api-21-CommentAlbumTest.html) |
| 21 | FavoriteArtistTest | 5 | 0 | 0 | [Reporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/integracion-sprint3/api-21-FavoriteArtistTest.html) |
| 21 | BandMusicianFlowTest | 8 | 0 | 0 | [Reporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/integracion-sprint3/api-21-BandMusicianFlowTest.html) |
| 21 | ActiveCollectorSelectionTest | 6 | 0 | 0 | [Reporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/integracion-sprint3/api-21-ActiveCollectorSelectionTest.html) |
| 29 | CommentAlbumTest | 5 | 0 | 0 | [Reporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/integracion-sprint3/api-29-CommentAlbumTest.html) |
| 29 | FavoriteArtistTest | 5 | 0 | 0 | [Reporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/integracion-sprint3/api-29-FavoriteArtistTest.html) |
| 29 | BandMusicianFlowTest | 8 | 0 | 0 | [Reporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/integracion-sprint3/api-29-BandMusicianFlowTest.html) |
| 29 | ActiveCollectorSelectionTest | 6 | 0 | 0 | [Reporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/integracion-sprint3/api-29-ActiveCollectorSelectionTest.html) |
| 34 | CommentAlbumTest | 5 | 0 | 0 | [Reporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/integracion-sprint3/api-34-CommentAlbumTest.html) |
| 34 | FavoriteArtistTest | 5 | 0 | 0 | [Reporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/integracion-sprint3/api-34-FavoriteArtistTest.html) |
| 34 | BandMusicianFlowTest | 8 | 0 | 0 | [Reporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/integracion-sprint3/api-34-BandMusicianFlowTest.html) |
| 34 | ActiveCollectorSelectionTest | 6 | 0 | 0 | [Reporte](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/integracion-sprint3/api-34-ActiveCollectorSelectionTest.html) |


Se completaron 72 ejecuciones de las cuatro suites seleccionadas, sin fallos ni omisiones. Los reportes seleccionados son de los flujos de comentarios, favoritos, músicos y selector de coleccionista. Los recorridos instrumentados usan repositorios controlados y no se presentan como persistencia contra un servidor real.

## Otras comprobaciones del corte

- [Calidad HU12 API 21/34 con fuente 100 %/130 %](https://github.com/Osaron/vinilos-android/actions/runs/44660122090), repetida sobre esta integración.
- [Artistas contra BackVynils real](https://github.com/Osaron/vinilos-android/actions/runs/44660127921).
- [Coleccionistas contra BackVynils real](https://github.com/Osaron/vinilos-android/actions/runs/44660128049).
- El [reporte específico de HU12](HU12-Calidad-en-emulador) conserva capturas y mediciones del corte fef25ad anterior a esta integración y delimita la revisión automática de accesibilidad y el [recorrido posterior con TalkBack](HU12-TalkBack-en-emulador).
- Hernán aportó [validación de HU09 contra backend real](HU09-Validación-de-Hernán), sobre su corte 9d78ebf. Esa evidencia tiene sus propios datos y versión y no se atribuye a la ejecución actual.

Hernán también publicó [HU08 real y regresión conjunta](HU08-Regresión-Sprint-3-Hernán), con versiones y datos propios del corte e6f3c0e y 4f5f3f0.

## Estado de entrega

El PR #119 quedó integrado en develop el 19 de noviembre de 2026 a las 21:40 (Colombia), commit `4575bd29e791f1feb86f640eb78115d7b16f302c`. Se compararon sus archivos con el corte probado `0d2043d`: los árboles son idénticos. Build, matriz API 21/29/34 y workflows de artistas y coleccionistas contra backend real terminaron aprobados. La aceptación del sprint y su gráfica de velocidad final se concilian con la release distribuida. Las pruebas de la rama no acreditan todavía un APK final publicado del Sprint 3.

[Historias del Sprint 3](Sprint-3-‐-Historias-de-usuario) · [Artefactos](Sprint-3-‐-Artefactos-de-prueba)
