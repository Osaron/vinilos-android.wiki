# Sprint 3 – Estrategia de pruebas

**Iteración 3 · 16 – 28 de noviembre de 2026** · Responsable de la estrategia: Óscar Rondón.

Esta estrategia sigue la plantilla del curso *Pruebas Automatizadas de Software* (secciones 1 a 6) y es **acumulativa**: cubre las 15 historias de la app (las del [Sprint 1](Sprint-1-%E2%80%90-Estrategia-de-pruebas), las del [Sprint 2](Sprint-2-%E2%80%90-Estrategia-de-pruebas), las del Sprint 3 y las ampliaciones de W8). Los resultados están en [Sprint 3 ‐ Artefactos de prueba](Sprint-3-%E2%80%90-Artefactos-de-prueba), en el [reporte de resultados del repositorio](https://github.com/Osaron/vinilos-android/blob/develop/docs/resultados-pruebas-w8.md) y en las páginas enlazadas en cada sección.

---

## 1. Aplicación bajo pruebas (ABP)

### 1.1 Nombre
**Vinilos** (Android). Paquete `co.edu.uniandes.vinilos`.

### 1.2 Versión
**0.4.2** (`versionCode` 7), release [v0.4.2-w8](https://github.com/Osaron/vinilos-android/releases) publicada desde `main` (PR #148). Android 5.0 (API 21) a Android 14 (API 34).

### 1.3 Descripción
App nativa en Kotlin para consultar y gestionar una colección de discos de vinilo contra la API REST **BackVynils**. Un **visitante** consulta álbumes, artistas y coleccionistas. Un **coleccionista** (elegido como coleccionista activo) crea álbumes, agrega canciones, comenta álbumes, marca artistas favoritos, arma bandas, gestiona premios y asocia álbumes a colecciones y discografías.

### 1.4 Funcionalidades core

| Código | Funcionalidad | Rol | Sprint | Alcance de pruebas en el Sprint 3 |
|---|---|---|---|---|
| HU01 | Consultar catálogo de álbumes | Visitante | 1 | Regresión, E2E con backend real, accesibilidad, desempeño |
| HU02 | Consultar detalle de un álbum | Visitante | 1 | Regresión, E2E con backend real, accesibilidad, desempeño |
| HU03 | Consultar listado de artistas | Visitante | 2 | Regresión, backend real, accesibilidad, desempeño |
| HU04 | Consultar detalle de un artista | Visitante | 2 | Regresión, accesibilidad, desempeño (memoria) |
| HU07 | Crear un álbum | Coleccionista | 2 | Regresión, accesibilidad, exploración |
| HU05 | Consultar listado de coleccionistas | Visitante | 3 | **Nuevas** + backend real, accesibilidad, desempeño |
| HU06 | Consultar detalle de un coleccionista | Visitante | 3 | **Nuevas**, accesibilidad, desempeño |
| HU08 | Asociar canciones a un álbum | Coleccionista | 3 | **Nuevas** + backend real, accesibilidad, exploración |
| HU09 | Comentar un álbum | Coleccionista | 3 | **Nuevas**, accesibilidad (Scanner y TalkBack), desempeño |
| HU10 | Agregar artistas favoritos | Coleccionista | 3 | **Nuevas**, accesibilidad, desempeño |
| HU12 | Agregar músicos a una banda | Coleccionista | 3 | **Nuevas** + backend real, TalkBack, desempeño |
| HU11 | Agregar un álbum a una colección | Coleccionista | 3 · W8 | **Nuevas** + backend real, accesibilidad |
| HU13 | Crear un premio | Coleccionista | 3 · W8 | **Nuevas** + backend real, accesibilidad, desempeño |
| HU14 | Asignar un premio a un artista | Coleccionista | 3 · W8 | **Nuevas** + backend real, accesibilidad |
| HU15 | Agregar un álbum a la discografía de un artista | Coleccionista | 3 · W8 | **Nuevas** + backend real, accesibilidad |

### 1.5 Diagrama de arquitectura
Arquitectura **MVVM + Repository + Service Adapter** en una sola actividad con fragmentos. Detalle y diagramas de componentes, paquetes y clases en [Sprint 3 ‐ Diseño arquitectónico](Sprint-3-%E2%80%90-Dise%C3%B1o-arquitect%C3%B3nico).

![Diagrama de componentes](images/arquitectura-componentes.png)

Cómo condiciona las pruebas:
- **Fragment → ViewModel → Repository → Service Adapter → Retrofit.** Cada capa se prueba por separado: ViewModel con repositorios falsos (unitarias), Service Adapter con MockWebServer (integración), Fragment con Espresso y repositorios sustituibles en `VinilosApplication` (E2E controlado).
- **Un solo cliente HTTP** compartido y llamadas de red en `Dispatchers.IO` ([PR #149](https://github.com/Osaron/vinilos-android/pull/149)): las pruebas de desempeño verifican que la red no ocupa el hilo principal.
- **Coleccionista activo** en `SharedPreferences`: las pruebas de escritura lo fijan con un almacén en memoria.

### 1.6 Diagrama de contexto

```mermaid
flowchart LR
    V([Visitante]) --> APP[App Vinilos Android]
    C([Coleccionista]) --> APP
    APP -- "GET álbumes, artistas, coleccionistas, premios" --> API[API REST BackVynils]
    APP -- "POST álbumes, canciones, comentarios, favoritos, premios" --> API
    APP -- "POST asociaciones: banda-músico, colección-álbum, artista-álbum, artista-premio" --> API
    API --> DB[(PostgreSQL de BackVynils)]
    APP -- "Portadas (Coil, TLS heredado en API 21-24)" --> IMG[Servidores de imágenes]
    CI[GitHub Actions] -- "Emuladores API 21, 29 y 34 + BackVynils aislado en Docker" --> APP
```

### 1.7 Modelo de datos

```mermaid
erDiagram
    ALBUM ||--o{ TRACK : tiene
    ALBUM ||--o{ COMMENT : recibe
    ALBUM }o--o{ PERFORMER : "interpretado por"
    PERFORMER ||--|| MUSICIAN : "es un"
    PERFORMER ||--|| BAND : "es un"
    BAND ||--o{ MUSICIAN : integra
    COLLECTOR ||--o{ COLLECTOR_ALBUM : posee
    COLLECTOR_ALBUM }o--|| ALBUM : referencia
    COLLECTOR ||--o{ COMMENT : escribe
    COLLECTOR }o--o{ PERFORMER : "favoritos"
    PERFORMER ||--o{ PERFORMER_PRIZE : gana
    PERFORMER_PRIZE }o--|| PRIZE : referencia
```

Restricciones que cubren las pruebas: géneros y sellos cerrados en `POST /albums` (HU07), duración `mm:ss` (HU08), calificación 1–5 (HU09), precio entero y estado `Active`/`Inactive` (HU11), nombre, descripción y organización obligatorios (HU13), fecha de premiación no futura y confirmada por el backend (HU14). Las rutas de asociación del lado del álbum agregan intérpretes sin borrar los existentes (HU15). Contrato completo en [`docs/contrato.md`](https://github.com/Osaron/vinilos-android/blob/develop/docs/contrato.md).

### 1.8 Modelo de GUI
Prototipo navegable en [Figma](https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=42-1272&starting-point-node-id=42-1272&show-proto-sidebar=1) (Flows 1 a 11, uno por recorrido) y capturas en [Diseño UX/UI](Dise%C3%B1o-UX-UI).

```mermaid
flowchart TD
    ROL["Seleccionar rol"] --> CAT
    CAT["Álbumes (HU01)"] -->|álbum| DAL["Detalle de álbum (HU02)"]
    DAL -->|coleccionista| COM["Comentar (HU09)"]
    CAT -->|coleccionista| NEW["Crear álbum (HU07)"]
    CAT -->|coleccionista| TRK["Agregar canción (HU08)"]
    CAT -.->|navegación inferior| ART["Artistas (HU03)"]
    ART -->|artista| DAR["Detalle de artista (HU04)"]
    DAR -->|coleccionista| FAV["Favorito (HU10)"]
    DAR -->|banda + coleccionista| MUS["Agregar músico (HU12)"]
    DAR -->|coleccionista| AAL["Agregar álbum a discografía (HU15)"]
    DAR -->|coleccionista| APR["Asignar premio (HU14)"]
    APR --> PRZ["Premios · crear premio (HU13)"]
    CAT -.->|navegación inferior| COL["Coleccionistas (HU05)"]
    COL -->|coleccionista| DCO["Detalle de coleccionista (HU06)"]
    DCO -->|coleccionista activo| CAL["Agregar álbum a colección (HU11)"]
```

Estados probados en cada pantalla: cargando, con datos, vacío, error con reintento. En los formularios: error por campo, enviando (sin doble envío), éxito, error de red con los datos conservados, rotación y regreso.

---

## 2. Contexto de la estrategia de pruebas

### 2.1 Objetivos

- **OBJ-01 · Funcionalidad nueva.** Validar que HU05, HU06, HU08, HU09, HU10, HU11, HU12, HU13, HU14 y HU15 cumplen sus criterios de aceptación con al menos 3 escenarios Espresso por historia (flujo principal, negativo o de error y navegación o rotación), todos en verde en API 21, 29 y 34 antes del 28 de noviembre de 2026.
- **OBJ-02 · Regresión.** Mantener en verde el 100 % de las pruebas unitarias, de integración y Espresso de HU01–HU04 y HU07 en cada PR hacia `develop` y en el PR de release a `main`.
- **OBJ-03 · Integración E2E con el backend real.** Verificar cada ruta de escritura y las consultas principales contra una instancia aislada de BackVynils (un workflow de CI por grupo de historias), comprobando que la app muestra lo que el backend persiste y que no cambian otros registros, antes del 28 de noviembre.
- **OBJ-04 · Desempeño.** Medir tiempo de respuesta, memoria (PSS y heap) y fluidez de los recorridos principales en emuladores API 21 y 34, con 10 repeticiones y mediana, y verificar que ninguna llamada de red o mapeo se ejecute en el hilo principal; publicar el reporte con gráficas antes del 28 de noviembre.
- **OBJ-05 · Reconocimiento.** Encontrar fallos no previstos con 2 ejecuciones de Android Monkey (semillas 20261122 y 20261123, 500 eventos) y una exploración sistemática por historia (HU01–HU15), registrando cierres, ANR y hallazgos como issues, antes del 28 de noviembre.
- **OBJ-06 · Accesibilidad.** Revisar el 100 % de las pantallas con Accessibility Test Framework en cada CI (fuente 100 % y 130 %, horizontal, estados de error) y con Accessibility Scanner, con 0 hallazgos de tipo ERROR abiertos al cierre, y recorrer con TalkBack las historias HU09 y HU12.
- **OBJ-07 · Compatibilidad y entrega.** Instalar el APK publicado en API 21 y 34, verificar su SHA-256 y recorrer arranque, catálogo y detalle antes del 28 de noviembre.

### 2.2 Duración de la iteración de pruebas

| Semana | Fechas | Foco de pruebas |
|---|---|---|
| 7 | 16 – 22 nov | Pruebas de HU05, HU06, HU08, HU09, HU10 y HU12; regresión en cada PR; revisión de accesibilidad de todas las pantallas; perfilamiento de HU04, HU06, HU09, HU10 y HU12 |
| 8 | 23 – 28 nov | Pruebas de HU11, HU13, HU14 y HU15; backend real por historia; Monkey y exploración sistemática; perfilamiento del candidato; release, APK y cierre |

Cierre: **28 de noviembre de 2026, 11:59 p. m. (Colombia)**. Jornada planeada: 12 horas semanales por integrante.

### 2.3 Presupuesto de pruebas

#### Recursos humanos
96 horas de equipo en la iteración (4 integrantes × 12 h × 2 semanas). Se reservan **36 h (37,5 %) para pruebas, perfilamiento y accesibilidad**, 9 h por integrante; el resto se reparte entre desarrollo (40 h) y documentación y reuniones (20 h). Los cuatro integrantes conocen JUnit, Espresso, MockWebServer y Android Studio Profiler de los sprints anteriores y del curso de *Pruebas Automatizadas*.

| Integrante | Rol en las pruebas del Sprint 3 |
|---|---|
| Óscar Rondón | Líder de pruebas: estrategia, HU09, HU10 y HU15, revisión de accesibilidad de todas las pantallas, reconocimiento (Monkey y exploración sistemática), perfilamiento del candidato y consolidación de resultados |
| Tibisay Tarazona | HU05, HU11 y HU12 (incluido TalkBack de HU12), integración del corte y release |
| Hernán Gordillo | HU06, HU08 y HU13, perfilamiento de HU04/HU06/HU13, matriz de accesibilidad W8 y regresión de `develop` |
| Donaldo Gándara | HU14, CI de los workflows de backend real, APK y SHA-256 |

#### Recursos computacionales

| Recurso | Capacidad y restricciones | Uso |
|---|---|---|
| GitHub Actions (ubuntu, KVM) | Emuladores API 21 (default), 29 y 34 (google_apis) a 320×640; BackVynils en Docker por workflow | Regresión, E2E y accesibilidad en cada PR |
| Equipos de los integrantes con Android Studio | Emuladores Pixel 6 API 34 y API 21; 16 GB de RAM | Perfilamiento, Monkey, exploración y TalkBack |
| BackVynils local en Docker | Datos iniciales de `sql/data.sql`, base aislada por ejecución | Backend real y perfilamiento con datos comparables |
| Android Studio Profiler, `adb dumpsys`, Accessibility Scanner | Gratuitos | Desempeño y accesibilidad |

No hay dispositivos físicos: todas las mediciones son en emulador y así se reportan.

#### Recursos económicos
Sin presupuesto para tercerizar. Herramientas gratuitas y equipos propios: costo adicional **0 COP**.

---

## 3. TNT (técnicas, niveles y tipos) de pruebas

| Nivel | Tipo | Técnica | Herramienta | Objetivo |
|---|---|---|---|---|
| Unidad | Funcional, caja blanca | Estados del ViewModel, validaciones, un solo envío, recuperación tras respuesta perdida | JUnit4 + kotlinx-coroutines-test | OBJ-01, OBJ-02 |
| Integración | Funcional, caja negra | Request/response de cada Service Adapter: rutas, IDs, errores HTTP, datos inválidos | JUnit4 + MockWebServer | OBJ-01, OBJ-03 |
| Sistema (E2E) | Funcional, positiva y negativa | Escenarios Given-When-Then automatizados con repositorios controlados (ESC-01 a ESC-59) | Espresso + AndroidX Test | OBJ-01 |
| Sistema (E2E) | Funcional, integración real | La API como oráculo: lo que la app muestra o envía se compara con lo que BackVynils persiste | Espresso (`BackVynilsRealE2ETest`, `CollectorAlbumBackendRealTest`, `PrizeBackendIntegrationTest`) y pruebas `*BackendRealTest` + 8 workflows | OBJ-03 |
| Sistema | Regresión | Suite completa en cada PR y en el PR de release | GitHub Actions, emuladores API 21, 29 y 34 | OBJ-02, OBJ-07 |
| Sistema | No funcional · desempeño | Perfilamiento con protocolo reproducible (sección 4); pruebas instrumentadas de desempeño (`ArtistDetailPerformanceTest`, `CommentsFavoritesPerformanceTest`) y de dispatcher (`DetailMappingDispatcherTest`, `DataDispatchersTest`) | Android Studio Profiler, `adb dumpsys meminfo/gfxinfo`, `am start -W` | OBJ-04 |
| Sistema | Reconocimiento aleatorio | Monkey con semilla fija limitado al paquete | `adb shell monkey` | OBJ-05 |
| Sistema | Reconocimiento sistemático | Exploración guiada por una tabla de recorridos por historia (sección 5) | Manual, emulador + BackVynils | OBJ-05 |
| Sistema | No funcional · accesibilidad | Revisión automática con el motor de Accessibility Scanner; Scanner manual; recorrido con TalkBack | `AppAccessibilityTest` (ATF), Accessibility Scanner, TalkBack | OBJ-06 |
| Código | No funcional · estático | Análisis estático y micro-optimizaciones | Android Lint | OBJ-04 |
| Sistema | No funcional · compatibilidad | Matriz de versiones e instalación del APK publicado | Emuladores API 21, 29 y 34 | OBJ-07 |

**Convenciones:** escenarios **ESC-xx** con Given-When-Then (ESC-01 a ESC-59 al cierre); defectos como issues con etiqueta `bug` o `accessibility`, con pasos, esperado, obtenido, API y evidencia.

---

## 4. Análisis de desempeño

### 4.1 Qué se mide

| Métrica | Herramienta | Indicador |
|---|---|---|
| Tiempo de arranque | `adb shell am start -W` (10 arranques en frío) | `TotalTime`, mediana y máximo |
| Tiempo de respuesta por pantalla | Pruebas instrumentadas con cronómetro y repositorio controlado | Mediana y máximo de 10 aperturas |
| Memoria | `adb shell dumpsys meminfo co.edu.uniandes.vinilos`, Memory Profiler | PSS total, heap Java y nativo; PSS tras ciclos repetidos y tras GC (fugas) |
| Fluidez | `adb shell dumpsys gfxinfo co.edu.uniandes.vinilos` | % de fotogramas lentos, percentiles 50/90/95/99 |
| Hilo principal | Pruebas de dispatcher, StrictMode en depuración | Red y mapeo fuera del hilo principal |
| Robustez | Logcat, Monkey | ANR y cierres (meta: 0) |

### 4.2 Escenarios de perfilamiento

| ID | Recorrido | HU |
|---|---|---|
| PERF-01 | Arranque en frío hasta ver el catálogo | HU01 |
| PERF-02 | Abrir y cerrar el detalle de un artista 20 a 100 veces (memoria) | HU04 |
| PERF-03 | Abrir el detalle de un coleccionista desde una lista filtrada | HU06 |
| PERF-04 | Comentarios y favoritos: apertura y envío | HU09, HU10 |
| PERF-05 | Seleccionar músico y agregarlo a la banda, fuente 100 % y 130 % | HU12 |
| PERF-06 | Crear un premio 10 veces (latencia y PSS) | HU13 |
| PERF-07 | 500 eventos de Monkey: memoria y fluidez al final | Toda la app |

### 4.3 Protocolo
1. APK del corte identificado por commit o SHA-256.
2. BackVynils local con los mismos datos iniciales; las escrituras contra una base aislada.
3. Emulador estable, sin otras apps abiertas; la app se cierra (`am force-stop`) antes de cada arranque en frío.
4. 10 repeticiones por escenario: se informa mediana y máximo, separando la primera carga.
5. Memoria: PSS inicial, final y después de una espera fija con GC, con el número de ciclos.
6. Los resultados se publican con datos originales y gráficas en el [reporte de perfilamiento W8](Sprint-3-%E2%80%90-Reporte-de-perfilamiento).

---

## 5. Pruebas de reconocimiento

### 5.1 Aleatorias (Monkey)

```
adb shell monkey -p co.edu.uniandes.vinilos -s <semilla> --throttle 200 --pct-syskeys 0 -v -v 500
```

Semillas fijas 20261122 y 20261123 para poder repetir un fallo. Se registran eventos inyectados, cierres, ANR y la última actividad, y se guarda el logcat de cada corrida. Cada fallo se reproduce con la misma semilla y se registra como issue.

### 5.2 Exploración sistemática
Una sesión por historia con la tabla de [Perfilamiento y exploración del MVP W8](Perfilamiento-y-exploraci%C3%B3n-del-MVP-W8): recorrido feliz, entradas inválidas, rotación, regreso, fallo de red, doble toque y verificación posterior en el backend. Cada hallazgo se registra con pasos, esperado, obtenido y evidencia.

---

## 6. Análisis de accesibilidad
Tres niveles, detallados con resultados en [Sprint 3 ‐ Análisis de accesibilidad](Sprint-3-%E2%80%90-An%C3%A1lisis-de-accesibilidad):

| Nivel | Cómo | Cuándo |
|---|---|---|
| Automático | `AppAccessibilityTest` (Accessibility Test Framework) sobre todas las pantallas con fuente 100 % y 130 %, horizontal y estados de error, vacío y validación; falla con un ERROR | En cada PR, API 21, 29 y 34 |
| Manual | Accessibility Scanner pantalla por pantalla con BackVynils | Antes de integrar cambios de interfaz y al cierre |
| Lector de pantalla | TalkBack sobre HU09 y HU12; foco conservado tras seleccionar | Al cierre, sobre el candidato |

---

## 7. Criterios de entrada y salida

| | Criterio |
|---|---|
| **Entrada** | La HU está en un PR hacia `develop`, compila, su CI está en verde y no rompe la regresión. Para perfilar y explorar: APK candidato identificado y BackVynils accesible. |
| **Salida** | Escenarios de las HU nuevas en verde en API 21, 29 y 34; regresión de HU01–HU04 y HU07 en verde; workflows de backend real aprobados; reporte de perfilamiento con gráficas; Monkey y exploración ejecutados y registrados; 0 ANR y 0 cierres abiertos; 0 ERROR de accesibilidad; APK publicado instalado en API 21. |

---

## 8. Distribución del esfuerzo

Se mantiene la **pirámide de pruebas**: la base son 262 pruebas unitarias y de integración que corren en segundos en cada PR; en el medio, 120 pruebas instrumentadas (Espresso, accesibilidad, backend real); en la cima, pocas actividades manuales y costosas (perfilamiento, Monkey, exploración y TalkBack).

| Actividad | Horas | Responsable |
|---|---:|---|
| Estrategia y protocolos | 3 | Óscar |
| Unitarias e integración de las HU nuevas | 9 | Los cuatro (cada autor su HU) |
| Espresso y backend real de las HU nuevas | 10 | Los cuatro |
| Accesibilidad (ATF, Scanner, TalkBack) | 5 | Óscar, Tibisay, Hernán |
| Perfilamiento | 4 | Hernán, Óscar |
| Monkey y exploración sistemática | 3 | Óscar |
| Consolidación, defectos y verificación del APK | 2 | Óscar, Donaldo |
| **Total** | **36** | 9 h por integrante |

```mermaid
gantt
    title Cronograma de pruebas del Sprint 3
    dateFormat YYYY-MM-DD
    axisFormat %d/%m
    section Semana 7
    Pruebas HU05 HU06 HU08 HU09 HU10 HU12   :2026-11-16, 7d
    Revisión de accesibilidad (todas)       :2026-11-19, 4d
    Perfilamiento HU04 HU06 HU09 HU10 HU12  :2026-11-18, 5d
    section Semana 8
    Pruebas HU11 HU13 HU14 HU15             :2026-11-23, 4d
    Backend real por historia               :2026-11-24, 3d
    Monkey y exploración sistemática        :2026-11-26, 2d
    Perfilamiento del candidato             :2026-11-26, 2d
    Release, APK y cierre                   :2026-11-27, 2d
```

---

## 9. Registro del Sprint 3 antes de la revisión de W8

Se conserva el registro original de la estrategia, su tabla acumulativa y el seguimiento del 19 y 21 de noviembre.

### Objetivo y alcance

Validar el MVP HU05, HU06 y HU08 y las historias adicionales HU09, HU10 y HU12, junto con la regresión de los recorridos ya entregados. Los adelantos de W6 se vuelven a comprobar sobre el APK final del Sprint 3. El [estado por historia](Sprint-3-‐-Historias-de-usuario) distingue ramas intermedias, develop y release.

### Estrategia acumulativa de las tres iteraciones

| Iteración | Qué se incorpora a la regresión de cierre | Fuentes |
|---|---|---|
| Sprint 1 | Catálogo y detalle de álbumes (HU01 y HU02). | [Estrategia Sprint 1](Sprint-1-‐-Estrategia-de-pruebas) · [Artefactos Sprint 1](Sprint-1-‐-Artefactos-de-prueba) |
| Sprint 2 | Listado y detalle de artistas y creación de álbumes (HU03, HU04 y HU07), además de los recorridos del Sprint 1. | [Estrategia Sprint 2](Sprint-2-‐-Estrategia-de-pruebas) · [Artefactos Sprint 2](Sprint-2-‐-Artefactos-de-prueba) |
| Sprint 3 | Regresión de HU01 a HU08 y ampliaciones de la iteración, con evidencia por historia, entorno y tipo de prueba. | [Matriz MVP W8](Matriz-de-evidencias-del-MVP-W8) · [Artefactos Sprint 3](Sprint-3-‐-Artefactos-de-prueba) · [Ampliaciones W8](Historias-adicionales-W8) |

La estrategia conserva los escenarios de las iteraciones anteriores. La matriz y los artefactos identifican qué recorridos se ejecutaron con Espresso, BackVynils, exploración y herramientas de accesibilidad, y qué evidencia corresponde a cada corte.

### Niveles de prueba

| Nivel | Alcance | Herramientas y evidencia |
|---|---|---|
| Unitarias | Estados del ViewModel, validaciones, selección, éxito y error | JUnit y pruebas de corrutinas. |
| Contrato controlado | Rutas, IDs, respuestas HTTP, errores y red | Retrofit y MockWebServer. |
| Interfaz | Navegación, guardado, cancelación, reintento y visibilidad según coleccionista activo | Espresso con repositorios controlados. |
| Backend real | Correspondencia de IDs y datos persistidos | Backend aislado con datos nuevos; registrar URL, versión y resultados. |
| Exploración y accesibilidad | Recorridos completos, foco, TalkBack, fuente ampliada y regreso | Registrar dispositivo/API, APK y resultado por caso. |
| Desempeño | Tiempo de respuesta de interfaz, memoria y operaciones fuera del hilo principal | Perfilamiento en emulador con versión, escenario y repeticiones comparables. |

### Entornos

Se utilizan emuladores porque el equipo no dispone de dispositivos físicos. La matriz de regresión Android comprende API 21, 29 y 34 cuando la ejecución de CI lo acredita. Cualquier otra API se identifica en su reporte. Los resultados de emuladores se documentan con ese alcance.

Para cada ejecución registrar commit, APK o SHA-256 cuando corresponda, API, backend utilizado, resultado y enlace al reporte. Mantener las credenciales fuera de la wiki.

### Entrada

- Cambio integrado en la rama que se va a probar, con dependencias identificadas.
- Datos de prueba disponibles y backend operativo para los casos reales.
- Casos asociados a los criterios de aceptación de cada historia.

### Salida del cierre

- Pruebas de los recorridos del MVP y de las adicionales incluidas en la entrega aprobadas sobre el corte final.
- Compatibilidad comprobada en la matriz de emuladores registrada.
- Defectos identificados con resultado de corrección o impacto pendiente explícito.
- APK de la release descargado e instalado y recorrido básico registrado.
- Artefactos, fuentes de las gráficas de velocidad y estado de cada historia coherentes con la release.

### Seguimiento al 19 de noviembre de 2026

HU12 cuenta con cinco escenarios Espresso aprobados en cada API 21, 29 y 34, pruebas unitarias y de contrato y cuatro pruebas del servicio contra BackVynils real. Los [artefactos](Sprint-3-‐-Artefactos-de-prueba) conservan los reportes. La [evidencia específica de HU12](HU12-Calidad-en-emulador) registra comprobaciones automáticas de accesibilidad, casos de exploración y mediciones de tiempo y PSS en API 21/34 con fuente 100 %/130 %. El [recorrido automatizado con TalkBack](HU12-TalkBack-en-emulador) pasó en API 29 con fuente 100 %/130 %, conservando foco, gestos y textos enviados al sintetizador. Se documenta una mejora pendiente de conservación del foco; no se realizó escucha humana de audio. La publicación en la release final se verifica al cierre.

### Revisión de accesibilidad de todas las historias (21 de noviembre de 2026)

La revisión de accesibilidad cubre las 8 historias del MVP y las ampliaciones HU09, HU10 y HU12 en tres niveles:

| Nivel | Cómo | Cuándo |
|---|---|---|
| Automático | `AppAccessibilityTest` revisa 13 pantallas con Accessibility Test Framework (el motor de Accessibility Scanner) con fuente 100 %, fuente 130 %, horizontal y estados de error, vacío y validación. Falla si aparece un hallazgo de tipo ERROR | En cada PR, en la CI de API 21, 29 y 34 |
| Manual | Accessibility Scanner pantalla por pantalla sobre la app con BackVynils, con captura de cada resultado en `docs/accesibilidad/scanner/` | Antes de integrar cambios de interfaz y al cierre del sprint |
| Lector de pantalla | Recorrido con TalkBack de una tarea por historia | Al cierre del sprint, sobre la versión final |

Cada hallazgo se registra como issue con la etiqueta `accessibility` y se corrige antes de integrar; la prueba automática evita que vuelva a aparecer. Resultados, capturas, issues (#131–#136) y decisiones en el [análisis de accesibilidad](Sprint-3-‐-Análisis-de-accesibilidad) ([PR #129](https://github.com/Osaron/vinilos-android/pull/129)).

[← Volver a Sprint 3](Sprint-3)
