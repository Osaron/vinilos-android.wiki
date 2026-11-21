# HU09 · Diagnóstico con TalkBack activo

20 nov2026 Colombia. Código `4575bd2`, API35/Android15, TalkBack15.0.0.639625893, fuente1.0. Servicio y exploración táctil activos, comprobados por AccessibilityManager (estado-servicio.log). Dos ejecuciones del diagnóstico pasaron1/1 cada una; la segunda añadió capturas de los errores enfocados. Los repositorios son dobles: no prueba persistencia real.

## Evidencia observada

La salida visual de voz de TalkBack muestra:
- Campo: «Edit box for Comentario».
- Calificación: «not selected. Calificación 1 de5. Radio button…», con grupo/lista de5 opciones.
- Coleccionista cambiado: «Comentarás como: José Pérez».
- Error de texto al enfocarlo: «Escribe tu comentario».
- Error de calificación al enfocarlo: «Elige una calificación de1 a5».

Las capturas `hu09-talkback-*.png` muestran foco verde y salida del servicio. Los mensajes de rol están en inglés por la configuración del lector del AVD; los textos propios de la app permanecen en español. No se evaluó la calidad de pronunciación ni se grabó audio.

El envío con dobles regresó al detalle y mostró el comentario con4/5. La captura final **no contiene el anuncio hablado de éxito**, por lo que ese anuncio no queda acreditado. La captura anterior a enfocar errores conserva el anuncio previo de calificación: tampoco demuestra que ambos errores se anunciaran automáticamente al publicar vacío.

## Alcance y siguientes checks

- [x] Activación real de TalkBack y lectura de nombres/rol/estado observados.
- [x] Errores disponibles y leídos al enfocar cada uno.
- [x] Cambio de identidad legible y publicación funcional con dobles.
- [ ] Anuncio automático de errores y confirmación de éxito, sin forzar foco.
- [ ] Recorrido completo mediante gestos de deslizamiento/doble toque; aquí las acciones y el foco se solicitaron desde instrumentación.
- [ ] Accessibility Scanner y auditoría del MVP exigidos en rúbrica.

No equivale a aprobación global de accesibilidad. El orden Tab se había comprobado en revisión visual previa; no se presenta como orden de gestos TalkBack. Se retiró el test temporal y se desactivó TalkBack al terminar. Fuente de prueba conservada junto al informe. Primer intento de compilación falló por dex generado duplicado; ejecución limpia posterior aprobada, sin cambios de producción.

![Error enfocado con salida TalkBack](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-hernan/talkback-hu09/hu09-talkback-error-calificacion.png)
