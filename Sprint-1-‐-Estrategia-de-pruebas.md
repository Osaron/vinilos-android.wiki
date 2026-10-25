# Sprint 1 – Estrategia de pruebas

**Iteración 1 · 19 de octubre – 1 de noviembre de 2026** · Responsable de la estrategia: Óscar Rondón.

Esta estrategia sigue la plantilla de estrategia de pruebas del curso *Pruebas Automatizadas de Software* (MISO). Los escenarios concretos, su estado y los defectos se registran en [Sprint 1 ‐ Artefactos de prueba](Sprint-1-%E2%80%90-Artefactos-de-prueba).

---

## 1. Aplicación bajo pruebas (ABP)

### 1.1 Nombre
**Vinilos** – versión móvil para Android.

### 1.2 Versión
**0.1.0** (versionName en app/build.gradle.kts, rama develop). Soporta Android 5.0 Lollipop (API 21) en adelante: minSdk 21, targetSdk 34.

### 1.3 Descripción
Aplicación Android en Kotlin que replica, para The Software Design Company (TSDC), la funcionalidad de la versión web de Vinilos. Un **visitante** consulta álbumes, artistas y coleccionistas; un **coleccionista** además crea álbumes y les asocia tracks. Toda la información proviene de la API REST [BackVynils](https://github.com/TheSoftwareDesignLab/BackVynils).

### 1.4 Funcionalidades core

| Código | Funcionalidad | Descripción | Sprint | En alcance de este sprint |
|---|---|---|---|---|
| HU01 | Consultar catálogo de álbumes | Lista los álbumes del backend con información para identificarlos y permite seleccionar uno. | 1 | ✅ |
| HU02 | Consultar detalle de un álbum | Muestra la información completa del álbum seleccionado y permite volver al catálogo. | 1 | ✅ |
| HU03 | Consultar listado de artistas | Lista músicos y bandas. | 2 | — |
| HU04 | Consultar detalle de un artista | Muestra la información de un artista. | 2 | — |
| HU07 | Crear un álbum | El coleccionista registra un álbum nuevo (POST). | 2 | — |
| HU05 | Consultar listado de coleccionistas | Lista los coleccionistas. | 3 | — |
| HU06 | Consultar detalle de coleccionista | Muestra la información y gustos de un coleccionista. | 3 | — |
| HU08 | Asociar tracks a un álbum | El coleccionista agrega tracks a un álbum (POST). | 3 | — |

### 1.5 Diagrama de arquitectura
Ver [Sprint 1 ‐ Diseño arquitectónico](Sprint-1-%E2%80%90-Dise%C3%B1o-arquitect%C3%B3nico) (diagramas de componentes, paquetes y clases). La app usa **MVVM**, **Repository** y **Service Adapter**. Esto define cómo se prueba:

- El **Repository** es una interfaz, así que las pruebas de UI pueden usar un repositorio controlado (doble de prueba) sin depender del backend.
- El **Service Adapter** se prueba de forma aislada contra respuestas HTTP simuladas (MockWebServer).
- El **ViewModel** se prueba con pruebas unitarias, sin emulador.

### 1.6 Diagrama de contexto

```mermaid
flowchart LR
    V([Visitante]) --> APP[App Vinilos Android]
    C([Coleccionista]) --> APP
    APP -- "HTTP / JSON (Retrofit)" --> API[API REST BackVynils]
    API --> DB[(Base de datos del backend)]
    APP -- "Carga de carátulas (Coil)" --> IMG[Servidores de imágenes]
```

La URL de la API se configura con la propiedad VINILOS_API_BASE_URL (por defecto http://10.0.2.2:3000/, el backend local visto desde el emulador).

### 1.7 Modelo de datos
Entidades de BackVynils relevantes para las 8 HU:

```mermaid
erDiagram
    ALBUM ||--o{ TRACK : tiene
    ALBUM }o--o{ PERFORMER : interpretado_por
    PERFORMER ||--o{ MUSICIAN : "es (subtipo)"
    PERFORMER ||--o{ BAND : "es (subtipo)"
    BAND ||--o{ MUSICIAN : integra
    COLLECTOR }o--o{ PERFORMER : favoritos
    COLLECTOR ||--o{ COLLECTOR_ALBUM : posee
    ALBUM ||--o{ COLLECTOR_ALBUM : "en coleccion"
    ALBUM ||--o{ COMMENT : recibe
    ALBUM {
        int id
        string name
        string cover
        date releaseDate
        string description
        enum genre
        enum recordLabel
    }
    TRACK {
        int id
        string name
        string duration
    }
    PERFORMER {
        int id
        string name
        string image
        string description
    }
    COLLECTOR {
        int id
        string name
        string telephone
        string email
    }
```

En el Sprint 1, HU01 usa id, name, cover, genre y performers (GET /albums). HU02 usa además releaseDate, description, recordLabel y tracks (GET /albums/{id}).

### 1.8 Modelo de GUI

```mermaid
flowchart TD
    R[Selector de rol] -->|Visitante| CAT
    R -->|Coleccionista| CAT
    CAT["Catálogo de álbumes (HU01)"] -->|tocar álbum| DET["Detalle de álbum (HU02)"]
    DET -->|atrás| CAT
    CAT -.->|navegación inferior| ART["Artistas (HU03)"] --> DART["Detalle de artista (HU04)"]
    CAT -.->|navegación inferior| COL["Coleccionistas (HU05)"] --> DCOL["Detalle de coleccionista (HU06)"]
    CAT -->|solo coleccionista| NEW["Crear álbum (HU07)"]
    DET -->|solo coleccionista| TRK["Asociar tracks (HU08)"]
```

Basado en el prototipo de [Diseño UX/UI](Dise%C3%B1o-UX-UI). En este sprint se prueban los estados del catálogo (cargando, con datos, vacío, error con reintento, búsqueda sin resultados) y la transición catálogo → detalle → catálogo.

---

## 2. Contexto de la estrategia de pruebas

### 2.1 Objetivos

- **OBJ-01.** Validar que HU01 y HU02 cumplen sus criterios de aceptación, implementando con Espresso al menos 3 escenarios E2E automatizados por HU (flujo principal, estado vacío o de error y navegación) y logrando que el 100 % se ejecute en verde antes del 1 de noviembre de 2026.
- **OBJ-02.** Verificar la integración con la API REST (GET /albums y GET /albums/{id}) mediante pruebas del Service Adapter con respuestas simuladas que cubran respuesta exitosa, lista vacía, error HTTP y datos incompletos, con el 100 % aprobado en la integración continua antes del 1 de noviembre.
- **OBJ-03.** Detectar defectos funcionales y de usabilidad no cubiertos por la automatización, realizando una sesión E2E manual de al menos 30 minutos por HU contra el backend real y registrando cada hallazgo como issue con etiqueta bug antes del 31 de octubre.
- **OBJ-04.** Verificar la compatibilidad con las versiones de Android exigidas, ejecutando la suite instrumentada en emuladores con API 21, 29 y 34 antes del 1 de noviembre, sin cierres inesperados.
- **OBJ-05.** Evitar regresiones, haciendo que el 100 % de los pull requests del sprint hacia develop pasen la integración continua (pruebas unitarias, lint y compilación de la app y de las pruebas instrumentadas) antes del squash and merge.

### 2.2 Duración de la iteración de pruebas
Del **lunes 19 de octubre al domingo 1 de noviembre de 2026** (2 semanas), con cierre a las 11:59 p. m. (GMT-5). La jornada planeada es de **12 horas semanales por integrante**.

| Semana | Fechas | Foco de pruebas |
|---|---|---|
| 1 | 19 – 25 oct | Estrategia, diseño de escenarios, pruebas unitarias y Espresso iniciales de HU01. |
| 2 | 26 oct – 1 nov | Espresso de HU02, sesiones E2E manuales, compatibilidad, reporte de defectos y resultados; APK y release. |

### 2.3 Presupuesto de pruebas

#### Recursos humanos
El equipo tiene **96 horas** en el sprint (4 integrantes × 12 h × 2 semanas). Como las mismas personas desarrollan, prueban y documentan, se reparte así:

| Uso del tiempo | % | Horas del equipo | Horas por integrante |
|---|---|---|---|
| Desarrollo de las HU (código, revisión de PR, integración) | 50 % | 48 h | 12 h |
| **Pruebas (diseño, automatización, ejecución y reporte)** | **25 %** | **24 h** | **6 h** |
| Documentación, reportes, ceremonias y reunión semanal | 25 % | 24 h | 6 h |

Los cuatro integrantes cursaron *Pruebas Automatizadas de Software*, donde diseñaron y ejecutaron escenarios E2E con Kraken y Cypress usando Page Object y Given-When-Then. Ese enfoque se reutiliza aquí con Espresso.

| Integrante | Rol en las pruebas del sprint |
|---|---|
| Óscar Rondón | Líder de pruebas: estrategia, diseño de escenarios, consolidación de resultados y defectos. |
| Tibisay Tarazona | Pruebas unitarias, de integración y Espresso de HU01; ejecución en la matriz de versiones. |
| Hernán Gordillo | Pruebas unitarias, de integración y Espresso de HU02. |
| Donaldo Gándara | Testabilidad de la arquitectura, sesiones E2E manuales y apoyo en compatibilidad. |

#### Recursos computacionales

| Recurso | Uso | Restricción |
|---|---|---|
| Computadores personales de los integrantes con Android Studio | Desarrollo, emuladores y ejecución local de pruebas | Los emuladores consumen mucha memoria; se ejecuta un emulador a la vez. |
| Emulador API 21 (Android 5.0 Lollipop) | Versión mínima exigida | Más lento; solo para la corrida de compatibilidad. |
| Emulador API 29 (Android 10) | Versión intermedia | — |
| Emulador API 34 (Android 14) | Versión objetivo (targetSdk) y ejecución diaria | — |
| Backend BackVynils ejecutado localmente | Sesiones E2E manuales contra datos reales | Cada integrante lo levanta en su equipo. |
| GitHub Actions | Integración continua en cada PR | Ejecuta unitarias, lint y APK; desde el PR #40 también ejecuta la suite instrumentada en emuladores API 21, 29 y 34. |

#### Recursos económicos para la contratación de servicios o personal
No hay presupuesto para tercerizar pruebas. Todas las herramientas son gratuitas (Android Studio, AndroidX Test, Espresso, MockWebServer y GitHub Actions para repositorios públicos), así que el costo adicional es **0 COP**.

---

## 3. TNT (técnicas, niveles y tipos) de pruebas

El curso pide que la estrategia de esta iteración se enfoque en **pruebas E2E manuales y basadas en APIs de automatización**. Las E2E automatizadas usan la API de automatización de UI de Android (**Espresso**).

| Nivel | Tipo | Técnica | Herramienta | Objetivo |
|---|---|---|---|---|
| Sistema (E2E automatizada) | Funcional, positiva y negativa, caja negra | Escenarios Given-When-Then automatizados sobre la UI, con repositorio controlado para fijar los datos | Espresso + AndroidX Test | OBJ-01 |
| Sistema (E2E manual) | Funcional, caja negra | Casos E2E manuales y exploración por sesiones contra el backend real | APK en emulador + BackVynils | OBJ-03 |
| Integración | Funcional, caja negra | Validación request/response del Service Adapter con respuestas HTTP simuladas | JUnit4 + MockWebServer | OBJ-02 |
| Unidad | Funcional, caja blanca | Pruebas del ViewModel con repositorio falso (estados de carga, vacío, error y búsqueda) | JUnit4 + kotlinx-coroutines-test | OBJ-01, OBJ-05 |
| Sistema | No funcional, compatibilidad | Ejecución de la suite instrumentada en una matriz de versiones de Android | Emuladores API 21, 29 y 34 | OBJ-04 |
| Sistema | Regresión | Ejecución automática de pruebas y compilación en cada PR | GitHub Actions | OBJ-05 |

### 3.1 Convenciones
- Cada escenario tiene un identificador **ESC-xx** asociado a su HU y se describe con **Given-When-Then**.
- Las clases Espresso agrupan las interacciones por pantalla (enfoque Page Object), para que los pasos no repitan selectores.
- Cada defecto se registra como **issue con etiqueta bug**, indicando HU, escenario, pasos para reproducirlo, resultado esperado y obtenido, versión de Android y evidencia.

### 3.2 Criterios de entrada y salida

| | Criterio |
|---|---|
| **Entrada** | La HU está en un PR hacia develop, compila y su CI está en verde. Hay un emulador disponible y, para las pruebas manuales, el backend local responde. |
| **Salida** | Todos los escenarios automatizados de HU01 y HU02 pasan en API 34. La suite se ejecutó en API 21, 29 y 34 sin cierres. Las sesiones manuales están documentadas. No quedan defectos críticos abiertos y los resultados están en Artefactos de prueba. |

---

## 4. Distribución del esfuerzo

Se usa el patrón de **pirámide de pruebas** adaptado al foco E2E del curso. La base (pruebas unitarias y de integración) es rápida y corre en cada PR. Sobre ella, cada HU tiene sus escenarios E2E automatizados con Espresso, y en la cima van las sesiones manuales. Así se evita el antipatrón del *cono de helado*, que concentra el esfuerzo en pruebas manuales lentas.

### 4.1 Esfuerzo por TNT (24 h de pruebas del sprint)

| Actividad / TNT | Horas | Responsable |
|---|---|---|
| Estrategia y diseño de escenarios | 4 h | Óscar |
| Pruebas unitarias y de integración (ViewModel y Service Adapter) | 5 h | Tibisay (2 h), Hernán (3 h) |
| E2E automatizadas con Espresso | 6 h | Tibisay (3 h), Hernán (3 h) |
| Revisión de testabilidad (identificadores de vistas, inyección del repositorio) | 2 h | Donaldo |
| Sesiones E2E manuales contra el backend real | 3 h | Donaldo |
| Compatibilidad en API 21, 29 y 34 | 2 h | Tibisay (1 h), Donaldo (1 h) |
| Consolidación de resultados y reporte de defectos | 2 h | Óscar |
| **Total** | **24 h** | 6 h por integrante |

### 4.2 Cronograma

| Actividad | Responsable | 19–25 oct | 26–29 oct | 30 oct – 1 nov |
|---|---|---|---|---|
| Estrategia y escenarios iniciales | Óscar | ■ | | |
| Unitarias, integración y Espresso de HU01 | Tibisay | ■ | ■ | |
| Revisión de testabilidad | Donaldo | ■ | | |
| Unitarias, integración y Espresso de HU02 | Hernán | | ■ | |
| Sesiones E2E manuales (HU01 y HU02) | Donaldo | | ■ | |
| Compatibilidad API 21, 29 y 34 | Tibisay, Donaldo | | | ■ |
| Resultados, defectos y cierre | Óscar | | | ■ |

[[← Volver a Sprint 1|Sprint 1]]
