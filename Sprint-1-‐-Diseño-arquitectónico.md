# Sprint 1 – Diseño arquitectónico

**Responsable:** Donaldo Gándara ([@gandaraco](https://github.com/gandaraco)) · Elaborado sobre el código de la rama `feature/HU01-catalogo-albumes` (PR [#36](https://github.com/Osaron/vinilos-android/pull/36)) el 25 de octubre de 2026.

## Arquitectura y estructura base

La app sigue tres patrones:

| Patrón | Dónde se aplica | Clases actuales |
|---|---|---|
| **MVVM** | Paquete `ui.albums`: la vista dibuja el estado que expone el ViewModel | `AlbumCatalogFragment`, `AlbumAdapter` (vista) · `AlbumCatalogViewModel` · `AlbumCatalogState` |
| **Repository** | Paquete `data`: la UI pide datos a una interfaz sin conocer su origen | `AlbumRepository` (interfaz) · `RemoteAlbumRepository` |
| **Service Adapter** | Paquete `data`: convierte y valida las respuestas del servicio REST en modelos de la app | `AlbumServiceAdapter` · `AlbumService` (Retrofit) · `AlbumDto` |

Las dependencias van en un solo sentido: `ui` → `data` → `model`. La UI no usa DTO ni Retrofit, y `VinilosApplication` crea las dependencias.

## Diagrama de componentes

```mermaid
flowchart LR
    subgraph APP["App Android · co.edu.uniandes.vinilos"]
        direction LR
        subgraph UI["Presentación · MVVM"]
            ACT["MainActivity"]
            VIEW["Vista<br/>Fragment + Adapter"]
            VM["ViewModel<br/>StateFlow de estado"]
        end
        subgraph DATA["Datos"]
            REPO["Repository"]
            SA["Service Adapter"]
            SVC["Servicio Retrofit"]
        end
        MODEL["Modelo"]
        APPL["VinilosApplication<br/>composición de dependencias"]
    end
    BACK[("BackVynils<br/>API REST")]

    ACT --> VIEW
    VIEW --> VM
    VM --> REPO
    REPO --> SA
    SA --> SVC
    SVC -- "HTTP JSON" --> BACK
    VM --> MODEL
    SA --> MODEL
    APPL -. crea .-> REPO
```

## Diagrama de paquetes

```mermaid
flowchart TB
    subgraph ROOT["co.edu.uniandes.vinilos"]
        MA["MainActivity<br/>VinilosApplication"]
        subgraph UIP["ui.albums"]
            U["AlbumCatalogFragment<br/>AlbumAdapter<br/>AlbumCatalogViewModel<br/>AlbumCatalogState"]
        end
        subgraph DP["data"]
            D["AlbumService · AlbumDto · PerformerDto<br/>AlbumServiceAdapter<br/>AlbumRepository · RemoteAlbumRepository"]
        end
        subgraph MP["model"]
            M["Album"]
        end
    end
    MA --> UIP
    MA --> DP
    UIP --> DP
    UIP --> MP
    DP --> MP
```

| Paquete | Responsabilidad |
|---|---|
| raíz | `MainActivity` (contenedor de fragments) y `VinilosApplication` (composición de dependencias) |
| `ui.albums` | Vista, ViewModel y estado del catálogo de álbumes |
| `data` | Contrato Retrofit, DTO, Service Adapter y repositorio |
| `model` | Modelo de dominio inmutable |

## Diagrama de clases

```mermaid
classDiagram
    direction LR
    class MainActivity {
        +onCreate(savedInstanceState)
    }
    class VinilosApplication {
        +albumRepository: AlbumRepository
    }
    class AlbumCatalogFragment {
        -viewModel: AlbumCatalogViewModel
        +ALBUM_SELECTED: String$
        +onViewCreated(view, savedInstanceState)
    }
    class AlbumAdapter {
        -selected: Album → Unit
        +onCreateViewHolder(parent, viewType)
        +onBindViewHolder(holder, position)
    }
    class AlbumCatalogViewModel {
        +state: StateFlow~AlbumCatalogState~
        +search(query: String)
        +refresh()
    }
    class Factory["AlbumCatalogViewModel.Factory"] {
        -repository: AlbumRepository
        +create(modelClass) T
    }
    class AlbumCatalogState {
        +loading: Boolean
        +albums: List~Album~
        +query: String
        +failed: Boolean
        +visibleAlbums: List~Album~
    }
    class AlbumRepository {
        <<interface>>
        +getAlbums() List~Album~
    }
    class RemoteAlbumRepository {
        -adapter: AlbumServiceAdapter
        +getAlbums() List~Album~
    }
    class AlbumServiceAdapter {
        -service: AlbumService
        +getAlbums() List~Album~
    }
    class AlbumService {
        <<interface>>
        +getAlbums() List~AlbumDto~
    }
    class AlbumDto {
        +id: Int?
        +name: String?
        +cover: String?
        +genre: String?
        +performers: List~PerformerDto~?
    }
    class PerformerDto {
        +name: String?
    }
    class Album {
        +id: Int
        +name: String
        +cover: String
        +performers: List~String~
        +genre: String
    }

    MainActivity --> AlbumCatalogFragment : contiene
    AlbumCatalogFragment --> AlbumAdapter
    AlbumCatalogFragment --> AlbumCatalogViewModel
    Factory ..> AlbumCatalogViewModel : crea
    AlbumCatalogViewModel --> AlbumCatalogState : emite
    AlbumCatalogViewModel --> AlbumRepository
    RemoteAlbumRepository ..|> AlbumRepository
    RemoteAlbumRepository --> AlbumServiceAdapter
    AlbumServiceAdapter --> AlbumService
    AlbumService ..> AlbumDto
    AlbumDto --> PerformerDto
    AlbumServiceAdapter ..> Album : crea
    AlbumCatalogState --> Album
    VinilosApplication ..> RemoteAlbumRepository : crea
```

[[← Volver a Sprint 1|Sprint 1]]
