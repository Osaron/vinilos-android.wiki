# Sprint 1 – Diseño arquitectónico

## Arquitectura y estructura base

La app sigue tres patrones:

| Patrón | Dónde se aplica | Clases actuales |
|---|---|---|
| MVVM | Paquete ui.albums: la vista dibuja el estado que expone el ViewModel | AlbumCatalogFragment y AlbumAdapter (vista), AlbumCatalogViewModel y AlbumCatalogState; AlbumDetailFragment (vista), AlbumDetailViewModel y AlbumDetailState (HU02) |
| Repository | Paquete data: la UI pide datos a una interfaz sin conocer su origen | AlbumRepository (interfaz, con getAlbums y getAlbum(albumId)) y RemoteAlbumRepository |
| Service Adapter | Paquete data: convierte y valida las respuestas del servicio REST en modelos de la app | AlbumServiceAdapter, AlbumService (Retrofit), AlbumDto, AlbumDetailDto y TrackDto |

Las dependencias van en un solo sentido: ui usa data, y data usa model. La UI no usa DTO ni Retrofit, y VinilosApplication crea las dependencias.

## Diagrama de componentes

![Diagrama de componentes](images/arquitectura-componentes.png)

## Diagrama de paquetes

![Diagrama de paquetes](images/arquitectura-paquetes.png)

| Paquete | Responsabilidad |
|---|---|
| raíz | MainActivity (contenedor de fragments) y VinilosApplication (composición de dependencias) |
| ui.albums | Vista, ViewModel y estado del catálogo de álbumes |
| data | Contrato Retrofit, DTO, Service Adapter y repositorio |
| model | Modelo de dominio inmutable |

## Diagrama de clases

![Diagrama de clases](images/arquitectura-clases.png)

## HU02 · Detalle de álbum

HU02 extiende las mismas capas sin agregar dependencias nuevas. El catálogo publica el id del álbum tocado con un *FragmentResult*; MainActivity abre AlbumDetailFragment con ese id y lo agrega al back stack, de modo que Atrás regresa al catálogo conservando su estado.

| Capa | Elemento | Responsabilidad |
|---|---|---|
| Vista | MainActivity | Escucha la selección del catálogo, ignora ids inválidos y toques repetidos, cierra el teclado y abre el detalle en el back stack. |
| Vista | AlbumDetailFragment | Recibe albumId como argumento obligatorio y dibuja portada, nombre, artistas, fecha, género, sello, descripción y tracks, además de los estados de carga y error con reintento. |
| ViewModel | AlbumDetailViewModel | Expone StateFlow&lt;AlbumDetailState&gt; (loading, album, failed), evita solicitudes duplicadas y conserva el estado al rotar. |
| Repository | AlbumRepository.getAlbum(albumId) | Punto único de acceso al detalle; las pruebas lo sustituyen desde VinilosApplication. |
| Service Adapter | AlbumServiceAdapter.getAlbum(albumId) | Valida el id, consulta el servicio y convierte AlbumDetailDto en AlbumDetail. Rechaza respuestas cuyo id no coincide con el solicitado y descarta tracks sin nombre. |
| Servicio REST | AlbumService | GET /albums/{albumId} contra BackVynils. |
| Modelo | AlbumDetail y Track | Modelo de dominio inmutable que consume la vista. |

### Diagrama de clases de HU02

```mermaid
classDiagram
    class MainActivity
    class AlbumDetailFragment {
        -albumId: Int
        +newInstance(albumId) AlbumDetailFragment
    }
    class AlbumDetailViewModel {
        +state: StateFlow~AlbumDetailState~
        +refresh()
    }
    class AlbumDetailState {
        loading: Boolean
        album: AlbumDetail?
        failed: Boolean
    }
    class AlbumRepository {
        <<interface>>
        +getAlbums() List~Album~
        +getAlbum(albumId) AlbumDetail
    }
    class RemoteAlbumRepository
    class AlbumServiceAdapter {
        +getAlbum(albumId) AlbumDetail
    }
    class AlbumService {
        <<Retrofit>>
        +getAlbum(albumId) AlbumDetailDto
    }
    class AlbumDetailDto
    class TrackDto
    class AlbumDetail {
        id, name, cover, releaseDate
        description, genre, recordLabel
        performers: List~String~
        tracks: List~Track~
    }
    class Track {
        id: Int?
        name: String
        duration: String
    }
    MainActivity --> AlbumDetailFragment : abre con albumId
    AlbumDetailFragment --> AlbumDetailViewModel
    AlbumDetailViewModel --> AlbumDetailState
    AlbumDetailViewModel --> AlbumRepository
    RemoteAlbumRepository ..|> AlbumRepository
    RemoteAlbumRepository --> AlbumServiceAdapter
    AlbumServiceAdapter --> AlbumService
    AlbumService ..> AlbumDetailDto
    AlbumDetailDto --> TrackDto
    AlbumServiceAdapter ..> AlbumDetail : convierte
    AlbumDetail --> Track
```

### Flujo catálogo → detalle → catálogo

```mermaid
sequenceDiagram
    actor V as Visitante
    participant C as AlbumCatalogFragment
    participant A as MainActivity
    participant F as AlbumDetailFragment
    participant VM as AlbumDetailViewModel
    participant R as AlbumRepository
    participant SA as AlbumServiceAdapter
    participant API as BackVynils
    V->>C: toca un álbum
    C->>A: FragmentResult(albumId)
    A->>F: replace + addToBackStack
    F->>VM: crea con albumId
    VM->>R: getAlbum(albumId)
    R->>SA: getAlbum(albumId)
    SA->>API: GET /albums/{albumId}
    API-->>SA: AlbumDetailDto
    SA-->>VM: AlbumDetail validado
    VM-->>F: estado con el álbum
    V->>F: Atrás
    F-->>C: se retira del back stack
```

### Decisiones de diseño de HU02

- **FragmentResult y back stack** en lugar de Navigation Component: el catálogo no conoce al detalle y conserva su estado al regresar.
- **Validación en el Service Adapter:** si el backend responde con un id distinto al solicitado se trata como error, para no mostrar un álbum equivocado.
- **Estado único inmutable con StateFlow** y control de solicitud en curso: no se recarga al rotar ni se duplican consultas al reintentar.
- **Teclado oculto al navegar:** en Android 5 el teclado del buscador quedaba abierto en el detalle y consumía el primer Atrás; MainActivity usa stateHidden y cierra el teclado antes de abrir el detalle.
- **Vista de visitante** sin acciones del coleccionista (crear álbum o agregar tracks).

[[Volver a Sprint 1|Sprint 1]]
