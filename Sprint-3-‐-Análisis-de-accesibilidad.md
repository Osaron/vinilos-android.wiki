# Sprint 3 – Análisis de accesibilidad

Revisión de accesibilidad de **todas las pantallas** de Vinilos: las 8 historias del MVP (HU01–HU08) y las ampliaciones HU09, HU10 y HU12. Responsable: Óscar ([@Osaron](https://github.com/Osaron)). Código y evidencia en el [PR #129](https://github.com/Osaron/vinilos-android/pull/129) (commit `1bc3382`), **integrado en `develop` el 22 de noviembre de 2026** (commit `f915d34`) después del [PR #128](https://github.com/Osaron/vinilos-android/pull/128). Los issues #131–#136 quedaron cerrados con la integración.

La revisión combina tres fuentes:

| Fuente | Qué cubre | Dónde |
|---|---|---|
| Prueba automática `AppAccessibilityTest` | 13 pantallas en 4 condiciones, en cada ejecución de la CI (API 21, 29 y 34) | [`AppAccessibilityTest.kt`](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/app/src/androidTest/java/co/edu/uniandes/vinilos/AppAccessibilityTest.kt) |
| Accessibility Scanner (manual) | 16 pantallas y estados sobre la app real con BackVynils | [Capturas en el repositorio](https://github.com/Osaron/vinilos-android/tree/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner) |
| Revisiones por historia del equipo | HU09 (Hernán) y HU12 (Tibisay) con Scanner y TalkBack | [Scanner HU09](HU09-Accessibility-Scanner-Hernán) · [TalkBack HU09](HU09-TalkBack-Hernán) · [TalkBack HU12](HU12-TalkBack-en-emulador) |

## 1. Prueba automática en todas las pantallas

`AppAccessibilityTest` recorre las pantallas con datos en memoria y revisa cada una completa con **Accessibility Test Framework**, el mismo motor de Accessibility Scanner: etiquetas para lectores de pantalla, tamaño de los objetivos táctiles, descripciones duplicadas, texto recortado y, cuando el dispositivo permite capturar pantalla, contraste.

| Prueba | Condición |
|---|---|
| `todasLasPantallasConFuenteNormal` | Fuente del sistema al 100 % |
| `todasLasPantallasConFuenteAmpliada` | Fuente al 130 % (se restaura al terminar) |
| `todasLasPantallasEnHorizontal` | Orientación horizontal |
| `estadosDeErrorVacioYValidacion` | Error de red en HU01–HU06, listas vacías en HU01, HU03 y HU05, y formularios con errores de validación en HU07, HU08 y HU09 |

**Pantallas:** HU01 catálogo de álbumes · HU02 detalle de álbum (con comentarios de HU09) · HU07 crear álbum · HU08 agregar canción · HU09 comentar · selector de coleccionista ([#80](https://github.com/Osaron/vinilos-android/issues/80)) · HU03 catálogo de artistas · HU04 detalle de músico y de banda (con favoritos de HU10 e integrantes de HU12) · HU12 seleccionar músico · HU05 catálogo de coleccionistas · HU06 detalle de coleccionista.

**Ampliación W8:** desde el [PR #142](https://github.com/Osaron/vinilos-android/pull/142) la prueba también revisa la pantalla de **HU15 agregar álbum a la discografía** (selector de álbumes con búsqueda), en las mismas cuatro condiciones, y `ArtistAlbumFlowTest` ESC-52 la valida por separado. Resultado local: sin ERROR. La etiqueta del buscador está enlazada con `labelFor` y sin texto de ayuda duplicado, por lo que lint ya no reporta `LabelFor`. Desde el [PR #143](https://github.com/Osaron/vinilos-android/pull/143) revisa además la pantalla de **HU14 asignar premio** (opciones de premio de 48 dp y botón de fecha), y `ArtistPrizeFlowTest` ESC-59 valida el formulario y la sección Premios del detalle. Resultado en CI (API 21, 29 y 34): sin ERROR.

La prueba falla si aparece un hallazgo de tipo **ERROR**. Para levantar el inventario sin cortar la corrida:

```powershell
.\gradlew connectedDebugAndroidTest "-Pandroid.testInstrumentationRunnerArguments.class=co.edu.uniandes.vinilos.AppAccessibilityTest" "-Pandroid.testInstrumentationRunnerArguments.a11yInforme=true"
adb logcat -d -s A11Y_APP
```

### Resultados

| Corrida | Entorno | Resultado |
|---|---|---|
| 1 · inventario | Pixel 6 API 34 | 0 ERROR. WARNING de texto duplicado en los formularios de HU07, HU08 y HU09 y en el botón **Cambiar álbum** |
| 2 · etiquetas ocultas | Pixel 6 API 34 | Ocultar las etiquetas de los campos los dejó **sin nombre** (ERROR): se revirtió |
| 3 · inventario final | Pixel 6 API 34 | 4/4 pruebas, 0 ERROR; solo quedan los WARNING aceptados de `labelFor` |
| 4 · pantalla de la CI | Pixel 6 API 34 en 320×640, densidad 160 | 4/4, 0 ERROR; nuevo WARNING: **Agregar álbum** recortado en horizontal → corregido |
| 5 · pantalla de la CI | Igual que la 4 | 4/4, 0 ERROR, 0 WARNING sin justificar |
| CI | API 21, 29 y 34 (emuladores de GitHub Actions, 320×640) | Aprobada en push y PR del commit `1bc3382`, junto con la suite completa |

El **contraste** no se puede medir en la prueba automática: el framework reporta *NOT_RUN* porque no logra capturar pantalla en la instrumentación. Por eso se calculó a mano con los colores de la app y se comprobó con Accessibility Scanner (sección 2).

## 2. Revisión con Accessibility Scanner

**Entorno:** BlueStacks Desktop (Android 16), Accessibility Scanner de Google, BackVynils en Docker local, APK compilado desde `feature/accesibilidad-app`. Cada captura muestra el resultado del Scanner sobre la pantalla.

| # | Pantalla | Historia | Resultado | Evidencia |
|---|---|---|---|---|
| 01 | Catálogo de álbumes | HU01 | ✅ Sin sugerencias | [captura](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/01-hu01-catalogo-albumes.png) |
| 02 | Detalle de álbum con comentarios | HU02 · HU09 | ✅ Sin sugerencias | [captura](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/02-hu02-detalle-album.png) |
| 03 | Comentar álbum | HU09 | ✅ Sin sugerencias | [captura](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/03-hu09-comentar.png) |
| 04 | Selector de coleccionista | HU09 · HU10 | ⚠️ 2 · texto no expuesto → corregido ([#131](https://github.com/Osaron/vinilos-android/issues/131)) | [antes](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/04-selector-coleccionista-antes.png) · [detalle](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/04-selector-coleccionista-antes-lista.png) |
| 05 | Comentar con errores | HU09 | ✅ Sin sugerencias | [captura](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/05-hu09-validacion.png) |
| 06 | Agregar canción | HU08 | ✅ Sin sugerencias | [captura](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/06-hu08-agregar-cancion.png) |
| 06b | Diálogo "Elige el álbum" | HU08 | Botón **CANCEL** en inglés → corregido ([#135](https://github.com/Osaron/vinilos-android/issues/135)) | [antes](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/06-hu08-elegir-album-antes.png) |
| 07 | Agregar canción con errores | HU08 | ✅ Sin sugerencias | [captura](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/07-hu08-validacion.png) |
| 08 | Crear álbum | HU07 | ✅ Sin sugerencias | [captura](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/08-hu07-crear-album.png) |
| 09 | Crear álbum con errores | HU07 | ⚠️ 1 · descripciones repetidas → corregido ([#134](https://github.com/Osaron/vinilos-android/issues/134)); ✅ sin sugerencias después | [antes](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/09-hu07-validacion-antes.png) · [detalle](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/09-hu07-validacion-antes-lista.png) · [después](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/09-hu07-validacion.png) |
| 10 | Catálogo de artistas | HU03 | ✅ Sin sugerencias | [captura](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/10-hu03-catalogo-artistas.png) |
| 11 | Detalle de músico con favoritos | HU04 · HU10 | ⚠️ 1 · descripciones repetidas → corregido ([#132](https://github.com/Osaron/vinilos-android/issues/132)) | [antes](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/11-hu04-hu10-detalle-musico-antes.png) · [detalle](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/11-hu04-hu10-detalle-musico-antes-lista.png) |
| 12 | Detalle de banda con integrantes | HU04 · HU10 · HU12 | ✅ Sin sugerencias | [captura](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/12-hu04-hu12-detalle-banda.png) |
| 13 | Seleccionar músico | HU12 | ✅ Sin sugerencias | [captura](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/13-hu12-seleccionar-musico.png) |
| 14 | Catálogo de coleccionistas | HU05 | ✅ Sin sugerencias (con la corrección de [#131](https://github.com/Osaron/vinilos-android/issues/131)) | [captura](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/14-hu05-catalogo-coleccionistas.png) |
| 15 | Detalle de coleccionista con favoritos | HU06 | ⚠️ 1 · texto no expuesto → corregido ([#133](https://github.com/Osaron/vinilos-android/issues/133)) | [antes](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/15-hu06-detalle-coleccionista-antes.png) · [detalle](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/15-hu06-detalle-coleccionista-antes-lista.png) |
| 16 | Error de red (backend detenido) | HU01 | ✅ Sin sugerencias | [captura](https://github.com/Osaron/vinilos-android/blob/1bc33826a42596b6d4f4a60f31555ed7dbd60e57/docs/accesibilidad/scanner/16-error-red.png) |

**Resumen:** 12 de 16 pantallas sin sugerencias al primer escaneo. Las 4 con hallazgos y el diálogo en inglés se corrigieron en el PR #129 (integrado en `develop`); la corrección de crear álbum se verificó con un nuevo escaneo sin sugerencias. Las correcciones de las demás se verifican en cada ejecución de la CI con `AppAccessibilityTest`.

## 3. Hallazgos y correcciones

| Issue | Historia | Hallazgo | Corrección |
|---|---|---|---|
| [#131](https://github.com/Osaron/vinilos-android/issues/131) | HU05 · HU09 · HU10 | La fila de coleccionista se describía solo con el nombre: TalkBack no leía el correo | La descripción incluye el correo (o "Miembro de la comunidad Vinilos") |
| [#132](https://github.com/Osaron/vinilos-android/issues/132) | HU04 | Los álbumes del artista se anunciaban como "1984-08-01 · Elektra" sin decir cuál | Cada álbum es una sola fila: "Buscando América, 1984-08-01 · Elektra" |
| [#133](https://github.com/Osaron/vinilos-android/issues/133) | HU06 | La fecha y la descripción del favorito no se exponían | La descripción de la fila las incluye |
| [#134](https://github.com/Osaron/vinilos-android/issues/134) | HU07 | Los seis errores decían "Este campo es obligatorio." sin indicar el campo | TalkBack anuncia "Nombre: Este campo es obligatorio.", etc.; el texto visible no cambia |
| [#135](https://github.com/Osaron/vinilos-android/issues/135) | HU08 | Botón **CANCEL** en inglés (texto del sistema) | `R.string.cancel` ("Cancelar") |
| [#136](https://github.com/Osaron/vinilos-android/issues/136) | HU01 · HU07 · HU08 · HU10 | Revisión automática: "Cambiar álbum" anunciado como "Álbum"; Género y Sello leídos dos veces; texto de ayuda con contraste 2,7:1; **Agregar álbum** recortado en horizontal; botones secundarios que parecían texto | `labelFor` corregido; etiquetas de los Spinner ocultas; `#666666` (5,5:1); `layout-land` del catálogo; estilo `Vinilos.SecondaryButton` con borde (7:1) y botones de favoritos apilados |

### Decisiones

- **Etiquetas con `labelFor`.** Es el patrón de Android para nombrar un `EditText`. El framework lo reporta como texto duplicado (WARNING), pero ocultar la etiqueta deja el campo sin nombre (ERROR, corrida 2). Se mantiene y la prueba lo registra como `ACEPTADO (labelFor)`. Quitar el WARNING exigiría migrar a `TextInputLayout` de Material, que la app no usa.
- **Texto de ayuda en Android 5.0.** `textColorHint` (en el tema o en el campo) hace fallar la creación de campos de texto en API 21. El color de 5,5:1 se aplica desde API 22 con `values-v22/themes.xml`; en API 21 queda el gris de AppCompat (2,7:1).

## 4. Buenas prácticas de accesibilidad aplicadas

| Práctica | Cómo se aplica en Vinilos |
|---|---|
| Nombres para lectores de pantalla | Portadas e imágenes con `contentDescription` ("Portada de …"); filas de listas con una descripción que incluye todo su texto visible; imágenes decorativas con `importantForAccessibility="no"` |
| Campos de formulario etiquetados | Etiqueta visible enlazada con `labelFor`; Spinner con `contentDescription`; errores con el nombre del campo |
| Anuncios de estado | Mensajes de carga, error y éxito con `accessibilityLiveRegion="polite"`; confirmaciones con `announceForAccessibility` en lugar de `Toast` (que además falla en API 21) |
| Encabezados | Títulos de pantalla y de sección con `accessibilityHeading` para navegar por encabezados |
| Objetivos táctiles | Botones y filas con alto mínimo de 48 dp |
| Contraste | Texto entre 5,5:1 y 15:1 sobre el fondo; errores `#B00020` (7:1); borde de los botones secundarios 7:1; texto de ayuda 5,5:1 desde API 22 |
| Botones reconocibles | Botones secundarios con borde y fondo al presionar, en lugar de texto sin forma |
| Texto escalable | Tamaños en `sp`; revisado con la fuente al 130 % |
| Orientación y pantallas pequeñas | Revisado en horizontal y en 320×640; variante horizontal del catálogo y botones apilados donde no caben |
| Idioma consistente | Textos desde los recursos de la app, también en diálogos |
| Información que no depende solo del color | Los errores y estados siempre tienen texto |

## 5. Lector de pantalla (TalkBack)

Lo que TalkBack anuncia depende de las propiedades de accesibilidad de cada vista (nombre, rol, descripción, regiones que se anuncian solas). Esas propiedades están cubiertas así:

| Cobertura | Cómo | Alcance |
|---|---|---|
| Automática | `AppAccessibilityTest` comprueba en cada CI (API 21, 29 y 34) que ningún elemento quede sin nombre para el lector de pantalla, que no haya descripciones repetidas y que los objetivos táctiles midan al menos 48 dp | 13 pantallas, 4 condiciones |
| Automática | Pruebas Espresso de cada historia que verifican descripciones concretas (por ejemplo `FavoriteArtistAccessibilityTest` y ESC-45) y que los estados se anuncian en regiones `polite` | HU09, HU10 |
| Accessibility Scanner | Detecta texto visible que TalkBack no leería (*Unexposed Text*) y descripciones repetidas; los 4 hallazgos se corrigieron ([#131](https://github.com/Osaron/vinilos-android/issues/131)–[#134](https://github.com/Osaron/vinilos-android/issues/134)) | 16 pantallas y estados |
| Recorridos manuales del equipo | TalkBack sobre la app en emulador | [HU09](HU09-TalkBack-Hernán) (Hernán) · [HU12](HU12-TalkBack-en-emulador) y [corrección de foco](HU12-Conservar-foco-TalkBack) (Tibisay) |

El recorrido manual de punta a punta del resto de historias no se completó: en BlueStacks TalkBack no reconoce de forma confiable los gestos del mouse, y el emulador disponible no tenía la voz en español configurada. Queda como mejora para una siguiente iteración; las propiedades que TalkBack lee sí están verificadas por las pruebas automáticas y el Scanner.

## 6. Pendiente

- **Recorrido TalkBack de punta a punta** en HU01–HU08, HU10 y HU12 sobre un emulador con imagen Google Play y voz en español.
- **Contraste en API 21:** texto de ayuda con 2,7:1 (ver Decisiones).

[← Volver a Sprint 3](Sprint-3)


## Aporte HU13 · 26 de noviembre

HU13 integrada en develop6f52aa4 mediante PR144. [Validación postmerge y perfilamiento medido](HU13-Validacion-y-perfilamiento-Hernan) · [Matriz de accesibilidad, evidencias y límites](Matriz-de-accesibilidad-W8-Hernan). El APK oficial y la regresión del candidato final siguen por confirmar; los cortes anteriores se conservan como antecedentes.
