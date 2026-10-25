# Sprint 1 – Diseño arquitectónico

## Arquitectura y estructura base

La app sigue tres patrones:

| Patrón | Dónde se aplica | Clases actuales |
|---|---|---|
| MVVM | Paquete ui.albums: la vista dibuja el estado que expone el ViewModel | AlbumCatalogFragment y AlbumAdapter (vista), AlbumCatalogViewModel y AlbumCatalogState |
| Repository | Paquete data: la UI pide datos a una interfaz sin conocer su origen | AlbumRepository (interfaz) y RemoteAlbumRepository |
| Service Adapter | Paquete data: convierte y valida las respuestas del servicio REST en modelos de la app | AlbumServiceAdapter, AlbumService (Retrofit) y AlbumDto |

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

[[Volver a Sprint 1|Sprint 1]]
