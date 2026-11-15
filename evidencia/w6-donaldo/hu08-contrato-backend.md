# HU08 · Contrato verificado contra BackVynils · 15 de noviembre de 2026

Autor: Donaldo Gándara (#31, #33 y #53). Backend: BackVynils `7178f83` en Docker con Postgres 14, local y desechable.

## Solicitudes reales

| Caso | Solicitud | Respuesta |
|---|---|---|
| Guardado | `POST /albums/102/tracks` `{"name":"Decisiones","duration":"5:05"}` | **200** `{"name":"Decisiones","duration":"5:05","album":{"id":102,"name":"A Night at the Opera",…},"id":2}` |
| Álbum inexistente | `POST /albums/999999/tracks` `{"name":"x","duration":"1:00"}` | **404** `{"statusCode":404,"message":"The album with the given id was not found"}` |
| Campo faltante | `POST /albums/102/tracks` `{"name":"x"}` | **400** `{"statusCode":400,"message":"ValidationError: \"duration\" is required"}` |

## Pruebas automatizadas

| Prueba | Resultado | Qué verifica |
|---|---|---|
| `TrackServiceAdapterTest` (MockWebServer) | 12/12 | Ruta con `albumId`, cuerpo exacto `{name,duration}` con espacios recortados, respuesta, otro álbum, falta de `id`, JSON inesperado, 404→`ALBUM_NOT_FOUND`, 400→`REJECTED` sin reintento, 5xx→`SERVER`, conexión cortada→`NETWORK` sin reenvío, validación previa y `GET` de canciones |
| `FakeTrackAssociationRepositoryTest` | 4/4 | Doble compartido con #32, #34 y #35 |
| `TrackBackendRealTest` (backend real, local) | 3/3 | La canción queda en el álbum elegido y no en otro; aparece en `GET /albums/{id}`; 404 y 400 reales |
| `AlbumSelectionViewModelTest` | 7 casos | Preselección, cambio por ID con títulos repetidos, ID ajeno, recreación con el mismo `SavedStateHandle`, fallo y reintento, catálogo vacío y álbum inexistente |
| `AddTrackAlbumSelectionTest` (Espresso) | Aprobada en CI, API 21/29/34 | Desde el detalle: cambiar y cancelar el álbum, recreación de la actividad con el álbum y el borrador conservados, `albumId` correcto en el resultado y Atrás |

Ejecuciones de CI: [PR #100](https://github.com/Osaron/vinilos-android/pull/100) (incluye el job `tracks-real` contra BackVynils en el runner), [PR #101](https://github.com/Osaron/vinilos-android/pull/101) y la release [CI 43723011354](https://github.com/Osaron/vinilos-android/actions/runs/43723011354).

## Limitaciones
- Las pruebas reales usan un backend local y desechable, no una instancia compartida.
- La rotación se probó con recreación de la actividad (Espresso). La rotación física queda para la regresión de #54.
- Sin #34, la pantalla no envía la canción.
- No se hicieron mediciones en dispositivo físico.
