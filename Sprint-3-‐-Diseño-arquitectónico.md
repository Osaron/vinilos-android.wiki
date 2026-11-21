# Sprint 3 – Diseño arquitectónico

## Arquitectura acumulativa del MVP y las ampliaciones

Referencia de este diseño: [release v0.4.0-w8](https://github.com/Osaron/vinilos-android/releases/tag/v0.4.0-w8) sobre `main` `6d64f34`. Las clases, paquetes y contratos se contrastaron con ese árbol de código. Alcance: las ocho historias del MVP (HU01–HU08) y las ampliaciones del Sprint 3 (HU09 comentar un álbum, HU10 artistas favoritos y HU12 agregar un músico a una banda). Amplía el [diseño del Sprint 2](Sprint-2-‐-Diseño-arquitectónico), que cubría HU01–HU04 y HU07.

La app sigue **MVVM + Repository + Service Adapter**: cada pantalla (Fragment) dibuja el estado de su ViewModel; el ViewModel depende de una interfaz Repository; la implementación remota usa un Service Adapter que traduce los DTO de Retrofit a modelos de la app y nunca los expone a la UI.

### Diagrama de componentes

```mermaid
flowchart TD
    UI["Presentación · Fragments por historia<br/>HU01–HU10 y HU12"] -->|acciones del usuario y estado de pantalla| VM["ViewModels · StateFlow, viewModelScope y SavedStateHandle"]
    VM -->|interfaces Repository| DATA["Acceso a datos · Repository y Service Adapter"]
    VM -->|coleccionista activo| ACT["ActiveCollectorStore · SharedPreferences"]
    DATA -->|interfaces de servicio Retrofit| HTTP["OkHttp + Retrofit + Gson"]
    HTTP -->|API REST| API["BackVynils"]
    IMG["Coil · portadas e imágenes"] -->|HTTPS| WEB["Servidores de imágenes"]
    UI --> IMG
    NAV["MainActivity · navegación por resultados de Fragment"] -->|abre pantallas| UI
    BOOT["VinilosApplication · composición"] -->|provee repositorios y almacén| DATA
    BOOT --> ACT
```

VinilosApplication compone las implementaciones remotas (y las pruebas las sustituyen por dobles). MainActivity atiende las solicitudes de navegación que publican las pantallas con `setFragmentResult`, de modo que ninguna pantalla conoce a otra. El coleccionista activo (#80) se guarda en `ActiveCollectorStore` y lo usan HU09 y HU10 para escribir siempre a nombre del coleccionista elegido.

### Diagrama de paquetes

```mermaid
flowchart TD
    ROOT["co.edu.uniandes.vinilos<br/>MainActivity · VinilosApplication"] --> ALB["ui.albums · HU01, HU02, HU07"]
    ROOT --> ART["ui.artists · HU03, HU04"]
    ROOT --> COL["ui.collectors · HU05, HU06, coleccionista activo"]
    ROOT --> TRK["ui.tracks · HU08"]
    ROOT --> COM["ui.comments · HU09"]
    ROOT --> FAV["ui.favorites · HU10"]
    ROOT --> BND["ui.bands · HU12"]
    ROOT -->|compone| DATA["data · Repository, Service Adapter, servicios Retrofit, ActiveCollectorStore"]
    ALB --> DATA
    ART --> DATA
    COL --> DATA
    TRK --> DATA
    COM --> DATA
    FAV --> DATA
    BND --> DATA
    ALB --> MODEL["model · Album, Artist, Collector, Comment, NewAlbum, NewTrack"]
    ART --> MODEL
    COL --> MODEL
    TRK --> MODEL
    COM --> MODEL
    FAV --> MODEL
    BND --> MODEL
    DATA --> MODEL
```

`AlbumDetailFragment` (HU02) aloja la sección de comentarios de HU09 y `ArtistDetailFragment` (HU04) aloja la acción de favoritos de HU10 y la de músicos de HU12; por eso `ui.albums` y `ui.artists` usan las clases de `ui.comments`, `ui.favorites` y `ui.bands`.

### Diagrama de clases · MVP (HU01–HU08)

```mermaid
classDiagram
    direction TB
    AlbumCatalogFragment --> AlbumCatalogViewModel
    AlbumDetailFragment --> AlbumDetailViewModel
    CreateAlbumFragment --> CreateAlbumViewModel
    AlbumCatalogViewModel --> AlbumRepository
    AlbumDetailViewModel --> AlbumRepository
    CreateAlbumViewModel --> AlbumCreationRepository
    RemoteAlbumRepository ..|> AlbumRepository
    RemoteAlbumRepository --> AlbumServiceAdapter
    AlbumServiceAdapter --> AlbumService
    RemoteAlbumCreationRepository ..|> AlbumCreationRepository
    RemoteAlbumCreationRepository --> AlbumCreationServiceAdapter
    AlbumCreationServiceAdapter --> AlbumCreationService
    ArtistCatalogFragment --> ArtistCatalogViewModel
    ArtistDetailFragment --> ArtistDetailViewModel
    ArtistCatalogViewModel --> ArtistRepository
    ArtistDetailViewModel --> ArtistDetailRepository
    RemoteArtistRepository ..|> ArtistRepository
    RemoteArtistRepository --> ArtistServiceAdapter
    ArtistServiceAdapter --> ArtistService
    RemoteArtistDetailRepository ..|> ArtistDetailRepository
    RemoteArtistDetailRepository --> ArtistDetailServiceAdapter
    ArtistDetailServiceAdapter --> ArtistDetailService
    CollectorCatalogFragment --> CollectorCatalogViewModel
    CollectorDetailFragment --> CollectorDetailViewModel
    CollectorCatalogViewModel --> CollectorRepository
    CollectorDetailViewModel --> CollectorDetailRepository
    RemoteCollectorRepository ..|> CollectorRepository
    RemoteCollectorRepository --> CollectorServiceAdapter
    RemoteCollectorDetailRepository ..|> CollectorDetailRepository
    RemoteCollectorDetailRepository --> CollectorDetailServiceAdapter
    CollectorServiceAdapter --> CollectorService
    CollectorDetailServiceAdapter --> CollectorService
    AddTrackFragment --> AlbumSelectionViewModel
    AddTrackFragment --> AddTrackViewModel
    AddTrackFragment --> TrackFormFragment
    TrackFormFragment --> TrackFormViewModel
    AlbumSelectionViewModel --> AlbumRepository
    AddTrackViewModel --> TrackAssociationRepository
    RemoteTrackAssociationRepository ..|> TrackAssociationRepository
    RemoteTrackAssociationRepository --> TrackServiceAdapter
    TrackServiceAdapter --> TrackService
```

### Diagrama de clases · ampliaciones del Sprint 3 (HU09, HU10 y HU12)

```mermaid
classDiagram
    direction TB
    class ActiveCollectorStore {
        <<interface>>
        +active StateFlow
        +choose(collector)
        +clear()
    }
    class CommentRepository {
        <<interface>>
        +getComments(albumId)
        +addComment(albumId, comment)
    }
    class FavoriteArtistRepository {
        <<interface>>
        +getFavorites(collectorId)
        +addFavorite(collectorId, artistId, type)
    }
    class BandMusicianRepository {
        <<interface>>
    }
    PreferencesActiveCollectorStore ..|> ActiveCollectorStore
    InMemoryActiveCollectorStore ..|> ActiveCollectorStore
    ActiveCollectorFragment --> CollectorCatalogViewModel
    ActiveCollectorFragment --> ActiveCollectorStore
    AlbumDetailFragment --> AlbumCommentsViewModel
    AlbumDetailFragment ..> CommentAlbumFragment : abre con resultado
    CommentAlbumFragment --> CommentAlbumViewModel
    AlbumCommentsViewModel --> CommentRepository
    CommentAlbumViewModel --> CommentRepository
    CommentAlbumViewModel --> ActiveCollectorStore
    RemoteCommentRepository ..|> CommentRepository
    RemoteCommentRepository --> CommentServiceAdapter
    CommentServiceAdapter --> CommentService
    ArtistDetailFragment --> FavoriteArtistViewModel
    FavoriteArtistViewModel --> FavoriteArtistRepository
    FavoriteArtistViewModel --> ActiveCollectorStore
    RemoteFavoriteArtistRepository ..|> FavoriteArtistRepository
    RemoteFavoriteArtistRepository --> FavoriteArtistServiceAdapter
    FavoriteArtistServiceAdapter --> FavoriteArtistService
    ArtistDetailFragment ..> MusicianSelectionFragment : abre para una banda
    ArtistDetailViewModel --> BandMusicianRepository
    MusicianSelectionFragment --> MusicianSelectionViewModel
    MusicianSelectionViewModel --> ArtistRepository
    MusicianSelectionViewModel --> BandMusicianRepository
    RemoteBandMusicianRepository ..|> BandMusicianRepository
    RemoteBandMusicianRepository --> BandMusicianServiceAdapter
    BandMusicianServiceAdapter --> BandMusicianService
```

### Trazabilidad de historias, pantallas y contratos

| HU | Pantalla y ViewModel | Repository | Contrato REST |
|---|---|---|---|
| HU01 | `AlbumCatalogFragment` · `AlbumCatalogViewModel` | `AlbumRepository` | GET /albums |
| HU02 | `AlbumDetailFragment` · `AlbumDetailViewModel` | `AlbumRepository` | GET /albums/{albumId} |
| HU03 | `ArtistCatalogFragment` · `ArtistCatalogViewModel` | `ArtistRepository` | GET /musicians y GET /bands |
| HU04 | `ArtistDetailFragment` · `ArtistDetailViewModel` | `ArtistDetailRepository` | GET /musicians/{id} o GET /bands/{id} |
| HU05 | `CollectorCatalogFragment` · `CollectorCatalogViewModel` | `CollectorRepository` | GET /collectors |
| HU06 | `CollectorDetailFragment` · `CollectorDetailViewModel` | `CollectorDetailRepository` | GET /collectors/{collectorId} |
| HU07 | `CreateAlbumFragment` · `CreateAlbumViewModel` | `AlbumCreationRepository` | POST /albums |
| HU08 | `AddTrackFragment` + `TrackFormFragment` · `AlbumSelectionViewModel`, `TrackFormViewModel`, `AddTrackViewModel` | `TrackAssociationRepository` | POST /albums/{albumId}/tracks y GET /albums/{albumId}/tracks |
| HU09 | Comentarios en `AlbumDetailFragment` y `CommentAlbumFragment` · `AlbumCommentsViewModel`, `CommentAlbumViewModel` | `CommentRepository` | GET y POST /albums/{albumId}/comments |
| HU10 | Favoritos en `ArtistDetailFragment` · `FavoriteArtistViewModel` | `FavoriteArtistRepository` | GET /collectors/{id}/performers, POST /collectors/{id}/musicians/{id} o /bands/{id} |
| HU12 | `MusicianSelectionFragment` · `MusicianSelectionViewModel` (desde el detalle de una banda) | `BandMusicianRepository`, `ArtistRepository` | POST /bands/{bandId}/musicians/{musicianId} y GET /bands/{bandId}/musicians |
| HU09 y HU10 | `ActiveCollectorFragment` (selector) | `CollectorRepository`, `ActiveCollectorStore` | GET /collectors |

### Decisiones

- **Coleccionista activo (#80).** No hay autenticación; HU09 y HU10 escriben a nombre del coleccionista que el usuario elige en "Selecciona tu coleccionista". La elección se guarda en `SharedPreferences` con `apply()` (escritura en segundo plano) y sobrevive a la rotación y a la muerte del proceso. Nunca se usa un ID fijo; si el coleccionista guardado ya no existe en el backend, se olvida y se pide otro.
- **Navegación sin acoplar pantallas.** Las pantallas publican resultados (`setFragmentResult`) y MainActivity abre la siguiente. Cuando una acción necesita coleccionista, la pantalla pide el selector y continúa la acción al volver.
- **Una sola escritura por acción.** HU07, HU08, HU09, HU10 y HU12 ignoran envíos repetidos mientras hay uno en curso y nunca reintentan un POST por su cuenta. En HU08, HU09 y HU10, si se pierde la respuesta, la app consulta el recurso (canciones, comentarios o favoritos) antes de ofrecer otro intento. BackVynils no impide favoritos duplicados, así que HU10 consulta los favoritos antes de ofrecer agregar.
- **Fuera del hilo principal.** Las llamadas de red son funciones `suspend` de Retrofit lanzadas en `viewModelScope`; el mapeo de los detalles de artista y coleccionista corre en `Dispatchers.Default` (#104). La UI observa `StateFlow` con `repeatOnLifecycle(STARTED)`.
- **Borradores y estado.** El borrador de HU09 y las selecciones de HU08 y HU12 se guardan en `SavedStateHandle` (sobreviven a la rotación y a la muerte del proceso); los formularios de HU07 y HU08 conservan lo escrito en su ViewModel al rotar.
- **Compatibilidad con Android 5 (API 21).** Sin `Toast` (su inflado falla con el tema de la app en API 21): las confirmaciones se anuncian con `announceForAccessibility` y la pantalla recargada es la confirmación visible. Los estados de envío de HU09 y HU10 se muestran en texto, sin indicador animado.

[[← Volver a Sprint 3|Sprint 3]]
