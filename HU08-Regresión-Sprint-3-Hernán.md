# HU08 real y regresión del Sprint 3 · Hernán

19 de noviembre de 2026, hora Colombia. Emulador Vinilos_API_35, Android 15/API 35.

## HU08 con BackVynils real

Corte `develop` `e6f3c0e`. APK debug SHA-256 `362ed4b89b13bfb9bdc025196674e6ca1c8453b8625569271c1729b3a0362728`, URL `http://10.0.2.2:3001/`. Servidor y PostgreSQL temporales aislados, datos de semilla del proyecto. Se reutilizó el test de W6 sin cambiar su texto de canción; el nombre `Prueba HU08 rotacion W6` no indica que se haya reutilizado el resultado anterior.

Resultado: 1/1 prueba instrumentada aprobada. Desde el álbum 100 se abrió el formulario y se cambió al álbum 101, Poeta del pueblo; se escribió nombre y duración, se giró a horizontal y de vuelta a vertical. El álbum y ambos campos se conservaron. Al guardar, la app regresó al álbum elegido y mostró la canción. GET posterior confirmó canción ID 1, duración 3:45 en álbum 101 y su ausencia en álbum 100.

Capturas: `borrador-rotacion.png` y `guardado-real.png`. Respuestas: `album-100.json`, `album-101.json`. Registro aprobado: `backend-real-limpio.log` y `backend-real.xml`. El primer intento no compiló por clases generadas duplicadas; después de `clean`, la ejecución pasó. El log original se conserva; no se declara que ese primer intento ejecutara pruebas.

## Integración del equipo

La corrección PR #118 fue fusionada en la rama intermedia del selector, después de que #111 se integrara en develop. El corte e6f3c0e probado arriba aún no contiene dicha corrección ni las pantallas HU09. El PR #119 (`4f5f3f0`) reúne HU09/HU10 y sí contiene la corrección; al consultarlo estaba abierto con CI en curso. No se atribuyen los resultados de una rama a la otra.

## Regresión conjunta sobre PR #119

En `4f5f3f022e1d36602908d598a8197299149e445e`, pasaron **22/22 pruebas instrumentadas**, sin omitidas: ActiveCollectorSelectionTest (incluye lista vacía y error de red), CommentAlbumTest, CollectorDetailNavigationTest, AddTrackAlbumSelectionTest, AddTrackEnvioTest y TrackFormTest. Las seis clases usan repositorios controlados; esta ejecución no acredita escrituras reales de HU09 en la rama integrada. XML y log: `regresion-pr119.xml` y `regresion-pr119.log`.

Pendiente: revisión y merge del PR #119, repetir humo del corte que se publique y completar accesibilidad y requisitos del módulo. HU09 real ya se validó sobre la rama previa 9d78ebf; no sustituye la comprobación del APK final.

![Borrador al girar el emulador](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/hu08/borrador-rotacion.png)

![Canción guardada en el álbum elegido](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/hu08/guardado-real.png)

[Resultado real HU08](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/hu08/backend-real.xml) · [Regresión PR #119](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/hu08/regresion-pr119.xml).

- [Regresión integrada deHernán ·22nov](Regresión-Hernán-develop-22nov): developf915d34,168JVM ejecutadas sinfallos(7opt-inomitidas),22/22condobles y3/3HTTP realesHU06/HU08/HU09,con7capturas ySQL. No correspondealAPKpublicadov0.4.0-w8.
