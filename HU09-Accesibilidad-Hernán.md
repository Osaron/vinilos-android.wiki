# Accesibilidad de HU09 · revisión de Hernán

19 de noviembre de 2026, AVD Vinilos_API_35, Android 15. Código del PR #119: `4f5f3f022e1d36602908d598a8197299149e445e`. Repositorios simulados y coleccionista Ana María; no es una prueba de backend. Se agregó temporalmente un diagnóstico instrumentado, retirado al finalizar.

## Recorrido y resultados

1. **Formulario inicial — correcto en las configuraciones observadas.** El álbum y coleccionista tienen contexto visible. El comentario tiene etiqueta permanente con labelFor; las calificaciones tienen descripciones «Calificación N de 5». Con fuente 1.0 y 1.5 no se observó superposición en las capturas iniciales.
2. **Errores de validación — correcto visualmente.** Publicar vacío muestra «Escribe tu comentario» y «Elige una calificación de 1 a 5», legibles al 100 % y 150 %. El estilo declara liveRegion polite; no se escuchó su anuncio con TalkBack.
3. **Horizontal y acciones — correcto en el caso probado.** Tras completar borrador y elegir 4, se giró a horizontal. Se conserva el texto; la prueba desplazó hasta Cancelar y comprobó su visibilidad. En las capturas de acciones se ven texto, calificación, Publicar y Cancelar sin superposición al 100 % y 150 %.
4. **Teclado y foco — comprobación parcial aprobada.** La captura confirma teclado abierto y formulario visible. Mediante Tab desde el comentario se recorrieron calificaciones 1→5, Publicar, Cancelar y de vuelta a Cambiar/campo de texto. Esto es foco de teclado, no orden de lectura de TalkBack. El teclado puede reabrirse al volver al campo; no se interpreta como error.

Resultados instrumentados: 1/1 con fuente 1.0, 1/1 con fuente 1.5 y 1/1 del diagnóstico de teclado/foco. Las dos primeras compilaciones del diagnóstico de teclado fallaron por referencias de prueba incompletas; después se corrigieron y la ejecución pasó. Se conservaron los logs y XML. Se restauró font_scale a 1.0.

## Tamaños y semántica inspeccionados

En este AVD, los cinco radios midieron aproximadamente 75.8–76.2 dp de ancho y 48 dp de alto. Publicar y Cancelar midieron aproximadamente 379.4 × 48.8 dp. Se registraron como focusable y con sus nombres/textos. No se generaliza a otros tamaños de pantalla. Los errores tienen texto y no dependen solo del color. No se midió contraste pixel a pixel ni se certifica conformidad WCAG.

## Evidencia visual inspeccionada

Para cada escala: `font-1.0/` y `font-1.5/` contienen capturas inicial, errores y acciones en horizontal inspeccionadas: `hu09-01-formulario.png`, `hu09-02-errores.png` y `hu09-05-acciones-horizontal.png`. `hu09-06-teclado.png` y `hu09-07-foco-acciones.png` muestran teclado y final del recorrido de foco. `nodos.txt`, XML y logs contienen las mediciones.

## Límites y pendientes

- TalkBack está instalado, pero en esta revisión no se activó ni se verificó su salida hablada. Sigue pendiente el recorrido hablado y el anuncio efectivo de errores, cambio de coleccionista y confirmación de publicación.
- No se realizaron pruebas con participantes de usabilidad ni una auditoría automatizada completa de accesibilidad.
- La letra al 150 % se comprobó en vertical y horizontal, pero la prueba de teclado abierto solo se hizo al 100 %. No se probaron nombres extremos ni otras APIs en este diagnóstico.
- Repetir humo en el APK final y contrastar la rúbrica de Coursera antes de marcar completada toda la accesibilidad del sprint.

No se encontró en estos pasos un defecto visual que justificara cambiar el código del formulario. La evidencia es de revisión acotada y no aprobación global de accesibilidad.

## Capturas de referencia

![Formulario al 150 %](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/accesibilidad-hu09/font-1.5/hu09-01-formulario.png)

![Errores al 150 %](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/accesibilidad-hu09/font-1.5/hu09-02-errores.png)

![Acciones en horizontal al 150 %](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/accesibilidad-hu09/font-1.5/hu09-05-acciones-horizontal.png)

![Teclado y formulario](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/accesibilidad-hu09/hu09-06-teclado.png)

## Actualización20nov

[Diagnóstico posterior con TalkBack activo](HU09-TalkBack-Hernán): ver nombres/roles/identidad y errores al enfocar. Sustituye el pendiente de activación de esta revisión histórica; anuncios automáticos, gestos y Scanner siguen delimitados en el nuevo informe.

- [ScannerHU09 · Hernán ·21nov](HU09-Accessibility-Scanner-Hernán): descripción duplicada corregida enPR#125; cinco escaneos posteriores sin sugerencias,5/5 regresiónHU09 aprobadas. Integración pendiente; cobertura acotada.
