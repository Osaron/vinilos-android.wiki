# Matriz de accesibilidad W8 · Aporte de Hernán

Actualizado26nov2026. Consolidación de evidencias, no una nueva ejecución global ni certificado de conformidad. Solo emuladores, conforme al acuerdo del curso. [Informe HU13 y corte](HU13-Validacion-y-perfilamiento-Hernan).

| Pantalla HU13 | Scanner nativo API35,100% vertical | ATF100% vertical | ATF150% vertical/horizontal | TalkBack |
|---|---|---|---|---|
| Catálogo | Sin sugerencias | 0 ERROR reportado | 0 ERROR reportado | Confirmación funcional general del usuario; sin desglose de estados |
| Formulario | Sin sugerencias | 0 ERROR;3 WARNING | 0 ERROR;3 WARNING en cada configuración | Sin inventar anuncios específicos de campos |
| Validación de requeridos | Sin sugerencias | 0 ERROR;3 WARNING | 0 ERROR;3 WARNING en cada configuración | Mensajes hablados/gestos no desglosados |
| Creación confirmada | Sin sugerencias | 0 ERROR reportado | 0 ERROR reportado | Anuncio de éxito no desglosado |

Scanner2.5.1.896851528/código331: umbrales texto4.5, imagen3 y48dp. Las3 advertencias por formulario/validación corresponden a texto hablado idéntico en etiquetas/campos Nombre, Descripción y Organización; no se suprimieron. ATF conserva entre132 y166 resultados NOT_RUN por estado: **no son comprobaciones aprobadas**, y0 ERROR por sí solo no acredita cobertura completa. Los JSON contienen el detalle.

Los estados se analizaron sobre controles reales con repositorios de prueba. Su código de producción coincide con el integrado; no se repitió Scanner tras el merge. Las pruebas funcionales de texto150%/horizontal sí pasaron de nuevo en API35 y en CI API21/29/34, con restauración de configuración. Esa ejecución no acredita por sí misma voz o gestos.

Hernán confirmó escucha de VER PREMIOS y después informó que probó TalkBack y funciona. Versión15.0.0.639625893. Se conserva como evidencia manual reportada, sin audio grabado. Los intentos automáticos anteriores no completaron el desplazamiento del foco y no se cuentan como aprobados. TalkBack se desactivó al terminar; no hay una validación humana pendiente de respuesta. Sigue sin desglose específico de errores/éxito,150%/horizontal y capturas finales.

## Antecedentes de otras historias

| Historia/fuente | Evidencia existente | Alcance pendiente |
|---|---|---|
| HU09 · aporte Hernán, PR125 | Scanner posterior a correcciones:5 estados sin sugerencias; nombres/errores enfocados observados con salida textual del sintetizador | No equivale a escucha de anuncios automáticos ni recorrido completo por gestos. Vincular al candidato si cambia el flujo |
| HU09/HU10 · PR128, Óscar | Pruebas de calidad/perfilamiento publicadas en su PR | Conservar corte y valores del informe original; no asumir repetición en6f52aa4 |
| HU12 · Tibisay | [Calidad en emulador](HU12-Calidad-en-emulador), API21/34, fuente100/130% | Confirmación humana de anuncios según evidencia propia;130% no equivale a150% |
| HU04/HU06 · #52, Hernán | [Perfilamiento histórico](Perfilamiento-HU04-y-HU06-issue-52), navegación/corrutinas y diagnóstico HU04 | No acredita automáticamente accesibilidad de todas las pantallas ni latencia/PSS HU06 |
| Resto del MVP | [Análisis grupal](Sprint-3-‐-Análisis-de-accesibilidad) y [matriz W8](Matriz-de-evidencias-del-MVP-W8) | Cruzar con SHA/hash del candidato oficial, evitando mezclar versiones |

## Fuentes de HU13

- [JSON ATF100%](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/accesibilidad/a11y-100-vertical.json), [150% vertical](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/accesibilidad/a11y-150-vertical.json), [150% horizontal](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/accesibilidad/a11y-150-horizontal.json).
- [Confirmación manual y límites](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/accesibilidad/TALKBACK_CONFIRMACION_MANUAL_26NOV.md).
- [Scanner catálogo](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/accesibilidad/scanner-catalogo-resultado.png), [formulario](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/accesibilidad/scanner-formulario-resultado.png), [validación](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/accesibilidad/scanner-validacion-resultado.png), [éxito](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-6f52aa4/accesibilidad/scanner-creado-resultado.png).
