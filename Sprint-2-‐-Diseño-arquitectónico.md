# Sprint 2 – Diseño arquitectónico

*(Se completa durante el Sprint 2.)*

## Contenido esperado

- Vista general de la arquitectura de la aplicación (capas y componentes).
- Diagramas que soportan las historias de usuario del sprint.
- Decisiones de diseño y su justificación.

## HU07 – Crear un álbum

Se mantiene MVVM + Repository + Service Adapter del Sprint 1. La creación usa su propio contrato (`AlbumCreationRepository`), para que el ViewModel (Óscar) y la capa de datos (Donaldo) se desarrollaran en paralelo sin editar los mismos archivos.

### Componentes

```mermaid
classDiagram
    direction LR
    class CreateAlbumFragment {
      +onViewCreated()
      -render(CreateAlbumState)
    }
    class CreateAlbumViewModel {
      +state: StateFlow~CreateAlbumState~
      +updateForm(AlbumForm)
      +submit()
    }
    class AlbumFormValidator
    class AlbumCreationRepository {
      <<interface>>
      +createAlbum(NewAlbum) Album
    }
    class RemoteAlbumCreationRepository
    class AlbumCreationServiceAdapter {
      +createAlbum(NewAlbum) Album
    }
    class AlbumCreationService {
      <<Retrofit>>
      +createAlbum(CreateAlbumRequestDto) AlbumDetailDto
    }
    CreateAlbumFragment --> CreateAlbumViewModel : observa / updateForm / submit
    CreateAlbumViewModel --> AlbumFormValidator
    CreateAlbumViewModel --> AlbumCreationRepository
    RemoteAlbumCreationRepository ..|> AlbumCreationRepository
    RemoteAlbumCreationRepository --> AlbumCreationServiceAdapter
    AlbumCreationServiceAdapter --> AlbumCreationService : DTO de transporte
```

Los DTO (`CreateAlbumRequestDto`, `AlbumDetailDto`) no salen de la capa de datos: la UI solo ve
`AlbumForm`, `NewAlbum` y `Album`. En `VinilosApplication.albumCreationRepository` se compone la
implementación real; los tests UI la sustituyen por `DobleCreacionAlbum`.

### Flujo de creación

```mermaid
sequenceDiagram
    actor C as Coleccionista
    participant Cat as AlbumCatalogFragment
    participant Main as MainActivity
    participant F as CreateAlbumFragment
    participant VM as CreateAlbumViewModel
    participant R as RemoteAlbumCreationRepository
    participant SA as AlbumCreationServiceAdapter
    participant API as BackVynils

    C->>Cat: Toca "Agregar álbum"
    Cat->>Main: FragmentResult OPEN_CREATE_ALBUM
    Main->>F: replace + addToBackStack("create_album")
    C->>F: Escribe y elige valores
    F->>VM: updateForm(AlbumForm)
    C->>F: Toca "Guardar álbum"
    F->>VM: submit()
    alt Formulario inválido
        VM-->>F: errors por campo (sin solicitud)
    else Formulario válido
        VM-->>F: submitting = true (campos y botones deshabilitados)
        VM->>R: createAlbum(NewAlbum)
        R->>SA: createAlbum(NewAlbum)
        SA->>API: POST /albums (fecha yyyy-MM-dd)
        alt 200
            API-->>SA: álbum creado
            SA-->>VM: Album
            VM-->>F: createdAlbum
            F->>Cat: FragmentResult ALBUM_CREATED + popBackStack
            Cat->>Cat: refresh() del catálogo
        else 400 / 5xx / sin red
            API-->>SA: error
            SA-->>VM: HttpException / IOException
            VM-->>F: failed = true (se conservan los datos)
        end
    end
```

### Decisiones

- Los DTO de transporte no salen de la capa de datos; la UI solo conoce `AlbumForm`, `NewAlbum` y `Album`.
- El formulario no valida ni envía por su cuenta: dibuja `CreateAlbumState` y deshabilita los controles durante el envío.
- La portada es una URL porque BackVynils no recibe archivos; género y sello son listas cerradas iguales a la validación del backend.
- Mientras no exista el selector de rol, la entrada al flujo Coleccionista es el botón "Agregar álbum" del catálogo.

[[← Volver a Sprint 2|Sprint 2]]
