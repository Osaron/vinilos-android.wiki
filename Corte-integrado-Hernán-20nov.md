# Validación del corte integrado · Hernán

20 nov 2026, Colombia. Código `4575bd29e791f1feb86f640eb78115d7b16f302c`, merge PR #119 en develop. Emulador Vinilos_API_35, Android 15/API35, Java17. No es validación del APK de una release final.

- [x] Unitarias y Lint: BUILD SUCCESSFUL, véase regresion.log.
- [x] 22/22 instrumentadas con dobles: selector de coleccionista, comentarios, detalle de coleccionistas, selección/envío/formulario de canciones. Cero fallos/errores/omitidas (regresion.xml).
- [x] 2/2 recorridos con BackVynils y PostgreSQL locales aislados, puerto3001 (backend-real.xml y log).
- [x] HU09: selección real de Manolo Bellon, comentario y calificación4 conservados al recrear Activity; publicación en álbum101. SQL confirma collectorId100 y albumId101. No se probó muerte del proceso; el almacén de selección fue InMemoryActiveCollectorStore, repositorios HTTP reales.
- [x] HU08: cambiar álbum100→101, conservar álbum/nombre/duración tras girar horizontal y vertical, guardar y ver detalle. SQL confirma canción en albumId101, duración3:45.

Datos de prueba históricos reutilizados: texto de comentario termina en «19nov» y canción contiene «W6». Son cadenas de la prueba; esta ejecución corresponde al corte y fecha arriba indicados. No se escribieron datos del backend compartido. Código de pruebas temporales conservado en las carpetas de evidencia de HU09/HU08; retirado del checkout al finalizar.

Los XML usan fecha UTC; puede figurar21nov cuando la ejecución en Colombia sigue siendo20nov. No se afirma cobertura total de HU12, todas las APIs ni todo el MVP a partir de estas suites.

[XML regresión](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/corte-integrado-4575bd2/regresion.xml) · [XML backend real](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/corte-integrado-4575bd2/backend-real.xml)
