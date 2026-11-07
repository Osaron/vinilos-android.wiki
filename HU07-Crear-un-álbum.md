[← Backlog de producto](Backlog-de-producto) · [Inception](Inception)

**Rol:** Coleccionista

**Historia de usuario:** Como coleccionista quiero agregar un álbum al listado.

**Criterios de aceptación definidos por el equipo:**
- El coleccionista debe disponer de una interfaz para ingresar la información requerida para crear un álbum.
- La aplicación debe validar los datos requeridos antes de realizar el registro.
- La aplicación debe enviar la información al backend.
- El usuario debe recibir confirmación cuando el álbum sea creado exitosamente.
- Ante un error, la aplicación debe informar al usuario.

**Estimación inicial:** 5 SP  
**Sprint:** Sprint 2

## Tareas

| Tarea | HU | Sprint | Responsable | Issue |
|---|---|---|---|---|
| Diseñar formulario de creación de álbum | HU07 | Sprint 2 | @gandaraco | [#17](https://github.com/Osaron/vinilos-android/issues/17) |
| Implementar validaciones del formulario de álbum | HU07 | Sprint 2 | @Osaron | [#18](https://github.com/Osaron/vinilos-android/issues/18) |
| Implementar consumo del servicio para crear álbum | HU07 | Sprint 2 | @gandaraco | [#19](https://github.com/Osaron/vinilos-android/issues/19) |
| Implementar manejo de éxito y error de creación | HU07 | Sprint 2 | @Osaron | [#20](https://github.com/Osaron/vinilos-android/issues/20) |
| Implementar pruebas de HU07 | HU07 | Sprint 2 | @Osaron | [#21](https://github.com/Osaron/vinilos-android/issues/21) |

## Diseño asociado

![Crear álbum](images/07-crear-album.jpg)

Consulta el [diseño UX/UI](Diseño-UX-UI) para el prototipo navegable y el flujo completo.

## Implementación (Sprint 2)

Responsables según la planeación del 2 al 8 de noviembre: Donaldo (#17, #19, #53) y Óscar (#18, #20, #21, #54).

### Contrato POST /albums acordado

| Campo | En pantalla | Se envía | Regla de BackVynils |
|---|---|---|---|
| `name` | Texto | Texto | Obligatorio |
| `cover` | URL de texto | URL | Obligatorio; no hay endpoint para subir archivos |
| `releaseDate` | `dd/MM/yyyy` | `yyyy-MM-dd` | Obligatorio; la app rechaza además fechas futuras |
| `description` | Texto multilínea | Texto | Obligatorio (se agregó al diseño) |
| `genre` | Lista | Texto | Classical, Salsa, Rock, Folk |
| `recordLabel` | Lista | Texto | Sony Music, EMI, Discos Fuentes, Elektra, Fania Records |

Respuesta: 200 con el álbum creado; 400 si algún campo no es válido.

### Evidencia

| Entregable | PR | Estado |
|---|---|---|
| Validaciones, `CreateAlbumViewModel`, estados y bloqueo de doble envío (#18, #20) | [#57](https://github.com/Osaron/vinilos-android/pull/57) | Integrado en `develop` |
| DTO, Service Adapter, Repository, formulario y navegación del flujo Coleccionista (#17, #19) | [#61](https://github.com/Osaron/vinilos-android/pull/61) | Integrado en `develop`; CI verde en API 21, 29 y 34 ([ejecución](https://github.com/Osaron/vinilos-android/actions/runs/42378211786)) |
| Revisión de Lint y versión 0.2.0 (#53) | [#64](https://github.com/Osaron/vinilos-android/pull/64) → `develop`, [#63](https://github.com/Osaron/vinilos-android/pull/63) → `main` | En revisión |

Pruebas de la capa de datos y la navegación:
- `AlbumCreationServiceAdapterTest` (MockWebServer): método, ruta y cuerpo JSON con la fecha ISO; respuesta 200; 400 sin reintento; 503; falta de red; respuesta sin `id`.
- `CreateAlbumNavigationTest` (Espresso): catálogo → formulario → crear → catálogo actualizado, y cancelar sin enviar. Incluye el doble `DobleCreacionAlbum` para los escenarios de #21.

Diagramas de componentes y de secuencia en [Sprint 2 – Diseño arquitectónico](Sprint-2-‐-Diseño-arquitectónico) y en [`docs/HU07-creacion.md`](https://github.com/Osaron/vinilos-android/blob/develop/docs/HU07-creacion.md).
