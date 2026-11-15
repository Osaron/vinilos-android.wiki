# Validación integrada de HU08

Fecha: 15 de noviembre de 2026. `develop` probado: `a15f83222fb78b2a37009be01a6b68c7b4a3d2b9`. Emulador `Vinilos_API_35`, Android 15/API 35. APK debug SHA-256 `8599857c6ebf22f095e2bdbc404b5b31b43a99a2114931043e60106927b75e6b`; no es el APK de la release `v0.3.0-w6`.

## Pruebas integradas con dobles

Se ejecutaron `AddTrackAlbumSelectionTest`, `AddTrackEnvioTest` y `TrackFormTest`: **9/9 pruebas aprobadas**. Cubren selección y cambio de álbum, cancelación, recreación, validaciones, éxito, error y reintento, toques duplicados, álbum eliminado y respuesta perdida. El almacenamiento es simulado en estas pruebas. Ver `gradle-integrada-api35.log`; las capturas `BORRADOR.png`, `ERROR.png` y `GUARDADO.png` corresponden a ese escenario simulado. Se añadieron pausas temporales para las capturas, luego retiradas.

## Aplicación con BackVynils real y base aislada

Se construyó BackVynils en el commit `7178f83662022904dc9e88b8a2292568954b56cf` y se usó una base PostgreSQL temporal aislada, con datos de semilla del proyecto. Desde el catálogo se abrió el álbum 100, se cambió al álbum 101, se escribió nombre y duración, y se comprobó conservación del álbum y ambos campos tras recreación y tras un giro real horizontal/vertical. La app guardó las canciones de prueba, regresó al álbum 101 y las mostró en el detalle. Dos ejecuciones de la prueba real final terminaron aprobadas (1/1 cada una).

La consulta posterior `GET /albums/101` devolvió `Prueba HU08 Hernan W6` (ID 1, 3:45) y `Prueba HU08 rotacion W6` (ID 2, 3:45); `GET /albums/100` no devolvió esas canciones. Las capturas `ROTACION_OK.png` y `GUARDADO_BACKEND_REAL.png` muestran el formulario girado y la primera canción guardada. Ver `gradle-backend-real-espera-api35.log`, `gradle-backend-real-rotacion-api35.log` y los XML de resultados. La primera prueba falló inicialmente porque se intentó tocar el catálogo antes de completar la carga; se ajustó la espera y se repitió. Un intento anterior también falló por archivos de compilación duplicados y se resolvió limpiando los archivos generados; ambos logs originales se conservan.

La base y los contenedores de prueba son independientes de datos compartidos. Los casos de fallo, respuesta perdida y toques duplicados se verificaron con dobles; no se simularon fallos de red contra el servidor real. El formato de duración implementado sigue la propuesta del diseño; el acuerdo de equipo debe constar por separado. El corte de entrega `main` y su release deben verificarse por separado.
