# Sprint 1 – Diseño arquitectónico

**Responsable:** Donaldo Gándara ([@gandaraco](https://github.com/gandaraco)) · Elaborado sobre el código de la rama `feature/HU01-catalogo-albumes` (PR [#36](https://github.com/Osaron/vinilos-android/pull/36)).

## Arquitectura y estructura base

La app sigue tres patrones:

| Patrón | Dónde se aplica | Clases actuales |
|---|---|---|
| **MVVM** | Paquete `ui.albums`: la vista dibuja el estado que expone el ViewModel | `AlbumCatalogFragment`, `AlbumAdapter` (vista) · `AlbumCatalogViewModel` · `AlbumCatalogState` |
| **Repository** | Paquete `data`: la UI pide datos a una interfaz sin conocer su origen | `AlbumRepository` (interfaz) · `RemoteAlbumRepository` |
| **Service Adapter** | Paquete `data`: convierte y valida las respuestas del servicio REST en modelos de la app | `AlbumServiceAdapter` · `AlbumService` (Retrofit) · `AlbumDto` |

Las dependencias van en un solo sentido: `ui` → `data` → `model`. La UI no usa DTO ni Retrofit, y `VinilosApplication` crea las dependencias.

## Diagrama de componentes

![Diagrama de componentes](images/arquitectura-componentes.png)

## Diagrama de paquetes

![Diagrama de paquetes](images/arquitectura-paquetes.png)

| Paquete | Responsabilidad |
|---|---|
| raíz | `MainActivity` (contenedor de fragments) y `VinilosApplication` (composición de dependencias) |
| `ui.albums` | Vista, ViewModel y estado del catálogo de álbumes |
| `data` | Contrato Retrofit, DTO, Service Adapter y repositorio |
| `model` | Modelo de dominio inmutable |

## Diagrama de clases

![Diagrama de clases](images/arquitectura-clases.png)

[[← Volver a Sprint 1|Sprint 1]]
