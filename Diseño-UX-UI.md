[← Inception](Inception) · [Backlog de producto](Backlog-de-producto)



Wireframe de media fidelidad en escala de grises (Material Design 3), con las 8 pantallas del MVP y navegación conectada (bottom navigation con las secciones Álbumes / Artistas / Coleccionistas, y transiciones listado → detalle y formularios).

- **Prototipo navegable (Figma, modo presentación):** https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=42-1272&starting-point-node-id=42-1272&show-proto-sidebar=1
- **Archivo de diseño (Figma):** https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI

### Separación de roles: Coleccionista vs. Visitante

Coleccionista y Visitante no tienen las mismas historias de usuario: el Visitante solo consulta (HU01–HU06) y no puede crear álbumes ni agregar canciones (HU07–HU08). Para separar esto en el diseño, el flujo arranca con una pantalla de **selección de rol (chooser)**: desde ahí el usuario elige "Continuar como Coleccionista" o "Continuar como Visitante", y cada botón navega a su propio flujo de pantallas.

| Pantalla | Captura |
|---|---|
| Seleccionar rol (chooser inicial) | ![Seleccionar rol](images/selector-rol.png) |

- **Coleccionista** → accede a las 8 HU completas (HU01–HU08), incluyendo el botón **+** para crear álbum y "**+ Agregar canción**" en el detalle de álbum. Ver tabla de capturas más abajo.
- **Visitante** → accede solo a HU01–HU06 (catálogo y consulta de detalle de álbumes, artistas y coleccionistas); las pantallas de listado/detalle NO muestran el botón **+** de crear álbum ni la opción "Agregar canción".

#### Flujo Visitante (HU01–HU06, sin crear álbum ni agregar canción)

| HU | Pantalla | Captura |
|---|---|---|
| HU01 | Álbumes (catálogo) | ![Álbumes - Visitante](images/09-albumes-visitante.png) |
| HU02 | Detalle de álbum | ![Detalle de álbum - Visitante](images/10-detalle-album-visitante.png) |
| HU03 | Artistas (listado) | ![Artistas - Visitante](images/11-artistas-visitante.png) |
| HU04 | Detalle de artista | ![Detalle de artista - Visitante](images/12-detalle-artista-visitante.png) |
| HU05 | Coleccionistas (listado) | ![Coleccionistas - Visitante](images/13-coleccionistas-visitante.png) |
| HU06 | Detalle de coleccionista | ![Detalle de coleccionista - Visitante](images/14-detalle-coleccionista-visitante.png) |

### Pantallas, componentes gráficos y transiciones que soportan las 8 HU (flujo Coleccionista)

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

- La app arranca en **Seleccionar rol**: "Continuar como Coleccionista" navega al flujo Coleccionista (Álbumes, con +); "Continuar como Visitante" navega al flujo Visitante (Álbumes - Visitante, sin +).
- Menú inferior (bottom navigation) con 3 pestañas — Álbumes, Artistas, Coleccionistas — presente en las pantallas de listado, con transiciones conectadas entre sí.
- Cada listado navega a su pantalla de detalle (tarjeta/fila → detalle) y el detalle regresa al listado con el botón "atrás".
- Desde Álbumes, el botón flotante (+) abre el formulario **Crear álbum**; al guardar, regresa al catálogo.
- Desde Detalle de álbum, "+ Agregar canción" abre el formulario **Agregar canción**; al guardar, regresa al detalle del álbum.



## HU13 conectada al prototipo principal · 26 nov2026

Desde el enlace principal existente: Seleccionar rol → Álbumes → Ver premios. El acceso funciona en los catálogos de coleccionista y visitante; el flujo de creación ofrece selección de coleccionista y datos de ejemplo. [Informe, enlaces y capturas](HU13-Prototipo-integrado-W8).
