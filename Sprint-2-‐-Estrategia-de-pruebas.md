# Sprint 2 – Estrategia de pruebas

> **Aclaración posterior:** Hernán informó que el profesor indicó hacer las pruebas en emuladores y que no hay mediciones físicas. Las menciones históricas a teléfonos físicos y al tipo de entorno de Firebase de esta página están pendientes de conciliación con el equipo; no deben interpretarse como requisito vigente ni evidencia física confirmada.

*(Se completa durante el Sprint 2.)*

## Contenido esperado

- Objetivos y alcance de las pruebas del sprint.
- Tipos de prueba y herramientas.
- Dispositivos y versiones de API de Android utilizados.
- Criterios de entrada y salida.

---

**Iteración 2 · 2 – 15 de noviembre de 2026** · Responsable de la estrategia: Óscar Rondón.

Sigue la misma plantilla del curso *Pruebas Automatizadas de Software* usada en la [Sprint 1 ‐ Estrategia de pruebas](Sprint-1-%E2%80%90-Estrategia-de-pruebas). Este sprint agrega tres frentes: **pruebas de las nuevas historias**, **regresión** para no introducir daños colaterales en HU01 y HU02, y **análisis de desempeño** en dispositivos físicos. Los escenarios, resultados y defectos se registran en [Sprint 2 ‐ Artefactos de prueba](Sprint-2-%E2%80%90-Artefactos-de-prueba).

---

## 1. Aplicación bajo pruebas (ABP)

### 1.1 Nombre
**Vinilos** – versión móvil para Android.

### 1.2 Versión
Línea base: **v0.1.0** (release del Sprint 1, HU01 y HU02). Se prueba la release candidata del Sprint 2 que se publique sobre `main`. Soporta Android 5.0 Lollipop (API 21) en adelante: minSdk 21, targetSdk 34.

### 1.3 Descripción
Aplicación Android en Kotlin para The Software Design Company (TSDC). Un **visitante** consulta álbumes y artistas; un **coleccionista** además crea álbumes. Toda la información proviene de la API REST [BackVynils](https://github.com/TheSoftwareDesignLab/BackVynils). Arquitectura MVVM con Repository y Service Adapter.

### 1.4 Funcionalidades core

| Código | Funcionalidad | Sprint | Alcance de pruebas en el Sprint 2 |
|---|---|---|---|
| HU01 | Consultar catálogo de álbumes | 1 | Regresión y desempeño |
| HU02 | Consultar detalle de un álbum | 1 | Regresión y desempeño |
| HU03 | Consultar listado de artistas | 2 | Pruebas nuevas, regresión y desempeño |
| HU04 | Consultar detalle de un artista | 2 | Pruebas nuevas, regresión y desempeño |
| HU07 | Crear un álbum (coleccionista) | 2 | Pruebas nuevas, regresión y desempeño |
| HU05 / HU06 | Listado y detalle de coleccionistas | 3 (se adelantan en el Sprint 2) | Pruebas solo si se integran en este sprint |
| HU08 | Asociar tracks a un álbum | 3 | Fuera de alcance |

### 1.5 Diagrama de arquitectura
Ver [Sprint 2 ‐ Diseño arquitectónico](Sprint-2-%E2%80%90-Dise%C3%B1o-arquitect%C3%B3nico) y [Sprint 1 ‐ Diseño arquitectónico](Sprint-1-%E2%80%90-Dise%C3%B1o-arquitect%C3%B3nico). Cómo condiciona las pruebas:
- **Repository** como interfaz: las pruebas de UI usan repositorios controlados para fijar datos y tiempos de respuesta (por ejemplo, `AlbumCreationRepository` en HU07).
- **Service Adapter**: se prueba aislado contra respuestas HTTP simuladas (MockWebServer), incluido el `POST /albums`.
- **ViewModel**: pruebas unitarias sin emulador (validaciones, estados, prevención de envíos duplicados).

### 1.6 Diagrama de contexto

```mermaid
flowchart LR
    V([Visitante]) --> APP[App Vinilos Android]
    C([Coleccionista]) --> APP
    APP -- "GET /albums, /albums/{id}" --> API[API REST BackVynils]
    APP -- "GET artistas y su detalle" --> API
    APP -- "POST /albums" --> API
    API --> DB[(Base de datos del backend)]
    APP -- "Carga de imágenes (Coil)" --> IMG[Servidores de imágenes]
```

### 1.7 Modelo de datos
Se conserva el modelo de la [Sprint 1 ‐ Estrategia de pruebas](Sprint-1-%E2%80%90-Estrategia-de-pruebas#17-modelo-de-datos). Restricciones nuevas que las pruebas de HU07 deben cubrir, según la validación de `POST /albums` en BackVynils:

| Campo | Restricción del backend |
|---|---|
| name, cover, description | Texto obligatorio |
| releaseDate | Fecha obligatoria (la app la envía como `yyyy-MM-dd`) |
| genre | Solo `Classical`, `Salsa`, `Rock` o `Folk` |
| recordLabel | Solo `Sony Music`, `EMI`, `Discos Fuentes`, `Elektra` o `Fania Records` |

Respuestas: **200** con el álbum creado; **400** si algún campo no es válido.

### 1.8 Modelo de GUI

```mermaid
flowchart TD
    CAT["Catálogo de álbumes (HU01)"] -->|tocar álbum| DET["Detalle de álbum (HU02)"]
    DET -->|atrás| CAT
    CAT -.->|navegación inferior| ART["Listado de artistas (HU03)"]
    ART -->|tocar artista| DART["Detalle de artista (HU04)"]
    DART -->|atrás| ART
    CAT -->|solo coleccionista| NEW["Crear álbum (HU07)"]
    NEW -->|guardar con éxito| CAT
    NEW -->|error o datos inválidos| NEW
```

Estados a probar en cada pantalla nueva: cargando, con datos, vacío, error con reintento. En HU07: errores por campo, enviando, éxito y error de red con los datos conservados.

---

## 2. Contexto de la estrategia de pruebas

### 2.1 Objetivos

- **OBJ-01 · Nuevas HU.** Validar que HU03, HU04 y HU07 cumplen sus criterios de aceptación, con al menos 3 escenarios E2E automatizados en Espresso por HU (flujo principal, negativo o de estado, y navegación), todos en verde en API 21, 29 y 34 antes del 15 de noviembre de 2026.
- **OBJ-02 · Regresión.** Evitar daños colaterales: el 100 % de las pruebas existentes de HU01 y HU02 (unitarias, integración y Espresso) sigue en verde en cada PR hacia `develop` durante el sprint.
- **OBJ-03 · Integración con la API.** Verificar los nuevos servicios (listado y detalle de artistas, `POST /albums`) con pruebas del Service Adapter sobre respuestas simuladas (éxito, error HTTP y datos inválidos), y ampliar la suite contra BackVynils real a las nuevas HU antes del 15 de noviembre.
- **OBJ-04 · Desempeño.** Perfilar las cinco HU en al menos **3 dispositivos físicos distintos**, midiendo memoria, CPU, tiempo de respuesta y fluidez antes y después de las optimizaciones del sprint, y registrar los resultados antes del 15 de noviembre.
- **OBJ-05 · Robustez.** Cero ANR y cero cierres inesperados durante la regresión y el perfilamiento en emuladores y dispositivos físicos.

### 2.2 Duración de la iteración de pruebas

| Semana | Fechas | Foco de pruebas |
|---|---|---|
| 5 | 2 – 8 nov | Estrategia, protocolo de perfilamiento, pruebas unitarias de HU03, HU04 y HU07, regresión en cada PR, línea base de desempeño (v0.1.0) |
| 6 | 9 – 15 nov | Espresso de las nuevas HU, suite contra backend real, perfilamiento en 3 dispositivos físicos, defectos y resultados, release y APK |

Cierre: **15 de noviembre de 2026, 11:59 p. m. (GMT-5)**. Jornada planeada: 12 horas semanales por integrante.

### 2.3 Presupuesto de pruebas

#### Recursos humanos
96 horas de equipo en el sprint (4 integrantes × 12 h × 2 semanas): 50 % desarrollo (48 h), **25 % pruebas y perfilamiento (24 h, 6 h por integrante)** y 25 % documentación, reportes y reuniones (24 h).

| Integrante | Rol en las pruebas del sprint |
|---|---|
| Óscar Rondón | Líder de pruebas: estrategia, pruebas de validaciones y ViewModel de HU07, Espresso de HU07, regresión, protocolo de perfilamiento y consolidación de resultados y defectos |
| Tibisay Tarazona | Pruebas de HU03 (y HU05 si se integra); perfilamiento de listados |
| Hernán Gordillo | Pruebas de HU04 (y HU06 si se integra); revisión de corrutinas y memoria; perfilamiento de detalles |
| Donaldo Gándara | Pruebas del servicio `POST /albums`; Lint y micro-optimizaciones; CI; perfilamiento de creación; release y APK |

#### Recursos computacionales

| Recurso | Uso |
|---|---|
| Emuladores API 21, 29 y 34 (GitHub Actions y locales) | Regresión y compatibilidad en cada PR |
| **3 dispositivos físicos distintos** | Perfilamiento y validación del APK (ver 4.3) |
| Android Studio Profiler (Memory y CPU) y `adb` | Mediciones de desempeño |
| BackVynils local en Docker con los datos de `sql/data.sql` | Suite contra backend real y perfilamiento con datos comparables |
| GitHub Actions | Integración continua en cada PR y push a `feature/` |

#### Recursos económicos
Sin presupuesto para tercerizar pruebas. Herramientas gratuitas y dispositivos propios de los integrantes: costo adicional **0 COP**.

---

## 3. TNT (técnicas, niveles y tipos) de pruebas

| Nivel | Tipo | Técnica | Herramienta | Objetivo |
|---|---|---|---|---|
| Sistema (E2E) | Funcional, positiva y negativa | Escenarios Given-When-Then automatizados con repositorio controlado | Espresso + AndroidX Test | OBJ-01 |
| Sistema (E2E) | Funcional, integración real | Comparación de la app contra la API como oráculo | Espresso (`BackVynilsRealE2ETest`) + BackVynils local | OBJ-03 |
| Sistema | Regresión | Ejecución de toda la suite en cada PR | GitHub Actions, emuladores API 21, 29 y 34 | OBJ-02 |
| Integración | Funcional, caja negra | Request/response de los Service Adapters | JUnit4 + MockWebServer | OBJ-03 |
| Unidad | Funcional, caja blanca | Validaciones, estados y prevención de duplicados en ViewModels | JUnit4 + kotlinx-coroutines-test | OBJ-01 |
| Sistema | No funcional · **desempeño** | Perfilamiento con protocolo reproducible (sección 4) | Android Studio Profiler, `adb dumpsys` | OBJ-04 |
| Código | No funcional · estático | Análisis estático y micro-optimizaciones | Android Lint | OBJ-04 |
| Sistema | No funcional · compatibilidad | Ejecución en la matriz de versiones y en dispositivos físicos | Emuladores y dispositivos físicos | OBJ-05 |

**Convenciones:** cada escenario lleva un ID **ESC-xx** (se continúa la numeración del Sprint 1 desde ESC-22) y se describe con Given-When-Then; las clases Espresso agrupan las interacciones por pantalla (Page Object). Los defectos se registran como **issues con la etiqueta `bug`** y un identificador **BUG-xx**, con HU, escenario, pasos, resultado esperado y obtenido, versión de Android y evidencia.

---

## 4. Análisis de desempeño

### 4.1 Qué se mide

| Métrica | Herramienta | Indicador |
|---|---|---|
| Memoria | Memory Profiler y `adb shell dumpsys meminfo co.edu.uniandes.vinilos` | PSS total, heap de Java y nativo; crecimiento tras repetir un recorrido (posibles fugas) |
| CPU | CPU Profiler | Uso de CPU durante carga, scroll y envío del formulario |
| Tiempo de respuesta | Logcat (`Displayed`) y cronometraje del recorrido | Tiempo de arranque en frío y tiempo hasta ver el contenido de cada pantalla |
| Fluidez | `adb shell dumpsys gfxinfo co.edu.uniandes.vinilos` | Porcentaje de frames lentos (janky frames) |
| Robustez | Logcat y diálogos del sistema | Número de ANR y cierres inesperados (meta: 0) |

### 4.2 Escenarios de perfilamiento

| ID | Recorrido | HU | Responsable de medir |
|---|---|---|---|
| PERF-01 | Arranque en frío hasta ver el catálogo | HU01 | Tibisay |
| PERF-02 | Scroll del catálogo y búsqueda | HU01 | Tibisay |
| PERF-03 | Abrir el detalle de un álbum y volver, 5 veces | HU02 | Hernán |
| PERF-04 | Listado de artistas y scroll | HU03 | Tibisay |
| PERF-05 | Abrir el detalle de un artista y volver, 5 veces | HU04 | Hernán |
| PERF-06 | Completar y enviar el formulario de creación | HU07 | Donaldo / Óscar |

### 4.3 Protocolo
1. **Mismo APK** para todas las mediciones: la release candidata del sprint, registrando su versión y SHA. La línea base se toma con v0.1.0.
2. **Mismos datos:** BackVynils local con `sql/data.sql`, accesible desde el dispositivo por la IP del computador.
3. **Condiciones:** dispositivo con batería > 50 %, sin otras apps en primer plano, animaciones activas (uso real), app cerrada antes de cada arranque en frío.
4. **Repeticiones:** 3 por escenario; se registra la **mediana**.
5. **Antes y después:** cada optimización (Lint, corrutinas, memoria) se mide contra la línea base en el mismo dispositivo.
6. **Registro por dispositivo:** modelo, versión de Android (API), RAM y quién midió.

| Dispositivo | Modelo | Android (API) | RAM | Responsable |
|---|---|---|---|---|
| Físico 1 (gama baja) | Samsung Galaxy A10 | Android 10 (API 29) | 2 GB | Óscar Rondón |
| Físico 2 (gama media) | Motorola moto g54 5G | Android 14 (API 34) | 4–12 GB según la variante (Test Lab no informa la RAM del equipo asignado) | Óscar Rondón |
| Físico 3 (gama alta) | Google Pixel 8 Pro | Android 15 (API 35) | 12 GB | Óscar Rondón |

Los emuladores complementan la compatibilidad, pero **no reemplazan** los tres dispositivos físicos.

> **Actualización 8 nov 2026:** para no depender de los teléfonos personales del equipo, las mediciones se hacen en **teléfonos físicos de Firebase Test Lab** (proyecto `vinilos-android`, plan gratuito). Se eligieron tres gamas y tres fabricantes distintos para cubrir la fragmentación: gama baja (Android 10, 2 GB), gama media (Android 14, igual al `targetSdk 34`) y gama alta (Android 15). Ajustes al protocolo: en Test Lab no hay acceso a BackVynils local, así que las pruebas Espresso usan los dobles de los repositorios (mismos datos en cada corrida); Test Lab registra CPU, memoria, red y FPS por dispositivo. Los tiempos de red contra BackVynils se miden aparte en el emulador. Línea base: `develop` en `3a53e61` (versión 0.2.0, HU01 a HU05 y HU07).

---

## 5. Criterios de entrada y salida

| | Criterio |
|---|---|
| **Entrada** | La HU está en un PR hacia `develop`, compila, su CI está en verde y no rompe la regresión. Para perfilar: APK candidata publicada y BackVynils accesible desde el dispositivo. |
| **Salida** | Escenarios E2E de HU03, HU04 y HU07 en verde en API 21, 29 y 34; regresión de HU01 y HU02 en verde; perfilamiento de los 6 escenarios en 3 dispositivos físicos registrado; 0 ANR; sin defectos críticos abiertos; resultados en Artefactos de prueba. |

---

## 6. Distribución del esfuerzo

Se mantiene la **pirámide de pruebas**: base amplia de pruebas unitarias y de integración que corren en cada PR, escenarios E2E por HU y, en la cima, perfilamiento y validación en dispositivos físicos.

| Actividad | Horas | Responsable |
|---|---|---|
| Estrategia y protocolo de perfilamiento | 3 h | Óscar |
| Unitarias e integración de HU03, HU04 y HU07 | 6 h | Tibisay, Hernán, Donaldo, Óscar |
| E2E con Espresso de HU03, HU04 y HU07 | 6 h | Tibisay, Hernán, Óscar |
| Regresión y suite contra backend real | 2 h | Óscar |
| Perfilamiento en 3 dispositivos físicos | 5 h | Los cuatro (cada autor sus escenarios) |
| Consolidación de resultados y defectos | 2 h | Óscar |
| **Total** | **24 h** | 6 h por integrante |

| Actividad | Responsable | 2 – 8 nov | 9 – 12 nov | 13 – 15 nov |
|---|---|---|---|---|
| Estrategia y protocolo | Óscar | ■ | | |
| Unitarias de las nuevas HU | Todos | ■ | ■ | |
| Línea base de desempeño (v0.1.0) | Todos | ■ | | |
| Espresso de las nuevas HU y regresión | Tibisay, Hernán, Óscar | | ■ | |
| Perfilamiento en dispositivos físicos | Todos | | ■ | ■ |
| Resultados, defectos y cierre | Óscar | | | ■ |

### Cronograma de pruebas

El Gantt representa los periodos planificados del 2 al 15 de noviembre de 2026 según la tabla anterior.

```mermaid
gantt
    title Cronograma de pruebas del Sprint 2
    dateFormat YYYY-MM-DD
    axisFormat %d/%m
    section Semana 5
    Estrategia y protocolo                   :2026-11-02, 7d
    Pruebas unitarias de las nuevas HU       :2026-11-02, 11d
    Línea base de desempeño                 :2026-11-02, 7d
    section Semana 6
    Pruebas Espresso y regresión             :2026-11-09, 4d
    Perfilamiento en dispositivos físicos    :2026-11-09, 7d
    Consolidación de resultados y cierre     :2026-11-13, 3d
```

### Evidencia de desempeño

- La [sección 4](#4-análisis-de-desempeño) describe los escenarios, las métricas y el protocolo para repetir las mediciones.
- La [línea base del 8 de noviembre](Sprint-2-%E2%80%90-Artefactos-de-prueba#análisis-de-desempeño--línea-base-8-nov-2026) está registrada en los artefactos del sprint. La medición final del 15 de noviembre también está publicada en esa página, con sus resultados y limitaciones.

[[← Volver a Sprint 2|Sprint 2]]
