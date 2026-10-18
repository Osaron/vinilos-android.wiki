[← Inception](Inception) · [Backlog de producto](Backlog-de-producto)



Wireframe de media fidelidad en escala de grises (Material Design 3), con las 8 pantallas del MVP y navegación conectada (bottom navigation con las secciones Álbumes / Artistas / Coleccionistas, y transiciones listado → detalle y formularios).

- **Prototipo navegable (Figma, modo presentación):** https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=2-5381&scaling=min-zoom&content-scaling=fixed&page-id=0%3A1&starting-point-node-id=2%3A5381
- **Archivo de diseño (Figma):** https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI

### Pantallas, componentes gráficos y transiciones que soportan las 8 HU

| HU | Pantalla | Captura |
|---|---|---|
| HU01 | Álbumes (catálogo) | ![Álbumes](images/01-albumes.jpg) |
| HU02 | Detalle de álbum | ![Detalle de álbum](images/02-detalle-album.jpg) |
| HU03 | Artistas (listado) | ![Artistas](images/03-artistas.jpg) |
| HU04 | Detalle de artista | ![Detalle de artista](images/04-detalle-artista.jpg) |
| HU05 | Coleccionistas (listado) | ![Coleccionistas](images/05-coleccionistas.jpg) |
| HU06 | Detalle de coleccionista | ![Detalle de coleccionista](images/06-detalle-coleccionista.jpg) |
| HU07 | Crear álbum (formulario) | ![Crear álbum](images/07-crear-album.jpg) |
| HU08 | Agregar canción (formulario) | ![Agregar canción](images/08-agregar-cancion.jpg) |

### Navegación

- Menú inferior (bottom navigation) con 3 pestañas — Álbumes, Artistas, Coleccionistas — presente en las pantallas de listado, con transiciones conectadas entre sí.
- Cada listado navega a su pantalla de detalle (tarjeta/fila → detalle) y el detalle regresa al listado con el botón "atrás".
- Desde Álbumes, el botón flotante (+) abre el formulario **Crear álbum**; al guardar, regresa al catálogo.
- Desde Detalle de álbum, "+ Agregar canción" abre el formulario **Agregar canción**; al guardar, regresa al detalle del álbum.

