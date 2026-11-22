# Revisión independiente HU09 · Hernán

19 de noviembre de 2026. PR #112, commit `94c57562fecdaefed2123a1929e4accf48790a15`, incluye dependencia #111. Ambos siguen abiertos. La revisión es local, sin publicación de comentarios ni aprobación del PR.

## Resultado

- CI consultada: #111 y #112 aprobados en compilación y API 21/29/34.
- Local: testDebugUnitTest, lintDebug, assembleDebug y assembleDebugAndroidTest aprobados. Entre las suites relevantes: 13 pruebas CommentAlbumViewModel, 3 AlbumCommentsViewModel, 6 ActiveCollectorStore y 6 CommentServiceAdapter, sin fallos.
- AVD Vinilos_API_35, Android 15: nueve escenarios existentes de selector y HU09 aprobados; usan repositorios simulados. XML y log en esta carpeta. Primer intento no ejecutó pruebas por versionCode menor al APK instalado; se permitió downgrade conservando datos y se repitió correctamente.
- Los criterios de #82 están implementados salvo la diferencia de rango a conciliar: texto obligatorio/espacios, errores por campo, calificación y borrador. No se debe crear un segundo formulario.

## Hallazgo reproducido · selector #111

Prioridad media: `ActiveCollectorFragment` solo elimina una identidad activa que desapareció del servidor cuando la lista recibida no está vacía. Si la lista es vacía, conserva un ID inexistente y lo muestra como coleccionista actual, pudiendo llevar a errores posteriores al comentar.

Reproducción en prueba temporal: repositorio devuelve `emptyList()`, store contiene `ActiveCollector(99, "Eliminado")`; abrir selector, esperar mensaje de lista vacía y comprobar que se olvidó la identidad. Resultado: falla, esperaba null y recibió ActiveCollector(99, "Eliminado"). Ver `lista-vacia.xml`, `lista-vacia.log` y código diagnóstico conservado. El archivo del PR se restauró y la rama quedó limpia.

Corrección propuesta para acordar: cuando la carga finalizó correctamente, contrastar el ID incluso si la lista está vacía; no borrar identidad por una carga todavía no iniciada/fallida. Añadir caso de regresión para vacío y para error que conserve la selección.

## Contrato de calificación a conciliar

El formulario ofrece 1–5. El servicio integrado documenta 0–5 y BackVynils local valida rating > -1 y < 6; #82 pide el rango aceptado por backend. Confirmar si el diseño exige 1–5 o se debe incluir 0. No se declara defecto de negocio definitivo sin ese acuerdo.

## Aporte propuesto de Hernán

1. Revisar con Óscar el hallazgo del selector y el rango; acordar quién implementa la corrección antes de duplicar trabajo.
2. Aportar validación independiente de HU09 con backend real: álbum e identidad correctos, persistencia y ausencia en otro álbum. Todavía no ejecutada.
3. Probar respuesta perdida, doble envío y cancelación con escenarios controlados; los tests existentes no demuestran todos los casos de backend real.
4. Ejecutar regresión HU06/HU08 sobre el corte actualizado y conservar capturas.
5. Repetir tras integrar #111 y retargetear #112 a develop; las pruebas actuales cubren la rama del PR, no la integración final.

No se modificaron issues, responsables ni PR. El formulario es trabajo de Óscar; esta revisión y los registros son el aporte de Hernán. No se ha acordado la división por mensajes con el equipo.

## Seguimiento: corrección y recorrido real

- PR de corrección [#118](https://github.com/Osaron/vinilos-android/pull/118), commit `d8d8f05`, dirigido a la rama de #111. Seis pruebas de selector aprobadas en API 35, incluyendo vacío y fallo de red. Pendiente revisión e integración; no incluye todo HU09 en su diff.
- Hernán confirmó por este chat la escala **1 a 5** para HU09. La diferencia frente al rango amplio del backend queda resuelta como decisión de producto comunicada por Hernán.
- La rama de #112 avanzó durante el trabajo: se actualizó a `9d78ebf`, que incorpora también cambios de HU10. La validación real y regresión siguientes corresponden a ese commit, no a la primera revisión `94c5756`. La corrección de #118 se probó aparte y no se mezcló en la validación de #112.
- HU09 contra BackVynils local aislado en puerto 3001: 1/1 prueba instrumentada aprobada. Selección real de Manolo Bellon, álbum Poeta del pueblo, comentario único y calificación 4; borrador conservado tras `ActivityScenario.recreate()` y publicación visible al volver al álbum. Es recreación de Activity, no prueba de muerte de proceso ni giro físico.
- Consulta GET: comentario presente en `/albums/101/comments`, ausente en `/albums/100/comments`. Como el GET no expone la identidad, se contrastó en PostgreSQL temporal: comentario ID 1, albumId 101, collectorId 100, rating 4. Ver JSON y `persistencia-db.txt`.
- APK del código revisado con URL `http://10.0.2.2:3001/`, SHA-256 `4e27b5fe0087f09d04cbbeb25891fb80699920cbc59093c1f62877849a2853df`. AVD Vinilos_API_35 / Android 15. El test temporal solo agregó código de pruebas y se retiró; no hay cambios de producción en la rama de revisión.
- Regresión adicional de HU06/HU08: **11/11 pruebas instrumentadas aprobadas**, con repositorios simulados. No acredita todavía persistencia real de HU08 en este nuevo corte.
- Capturas `borrador-real.png` y `guardado-real.png`, código temporal `Hu09RealValidationTest.kt`, XML y logs en esta carpeta.

Pendiente: integrar la corrección de #118, revisar el corte integrado final, repetir HU08 contra backend real y pruebas de accesibilidad. Los fallos/reintentos de HU09 se cubrieron en la suite simulada; no se inyectaron fallos al servidor real. El resultado no supone aprobación o merge de PR ajenos.

## Capturas de la validación real

![Borrador tras recrear la pantalla](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/hu09/borrador-real.png)

![Comentario visible en el álbum elegido](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/hu09/guardado-real.png)

[Persistencia en base temporal](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/hu09/persistencia-db.txt) · [resultado HU09 real](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/hu09/backend-real.xml) · [regresión HU06/HU08](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/hu09/regresion-hu06-hu08.xml).

- [Regresión integrada deHernán ·22nov](Regresión-Hernán-develop-22nov): developf915d34,168JVM ejecutadas sinfallos(7opt-inomitidas),22/22condobles y3/3HTTP realesHU06/HU08/HU09,con7capturas ySQL. No correspondealAPKpublicadov0.4.0-w8.
