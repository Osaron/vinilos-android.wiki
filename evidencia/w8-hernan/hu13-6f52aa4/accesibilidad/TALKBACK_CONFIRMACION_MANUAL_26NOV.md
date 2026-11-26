# HU13 · Confirmación manual de TalkBack · 26 de noviembre de 2026

## Resultado reportado por Hernán

Hernán confirmó que escucha TalkBack después de la indicación de enfocar VER PREMIOS: «si si lo esvuvho». Después informó: «Si ya probe y funciona los TalkBack».

Se registra **funcionamiento de TalkBack confirmado por el usuario** y lectura audible del botón indicado. Es evidencia manual reportada por Hernán; no es un resultado de los prototipos de gestos automáticos, que no completaron su recorrido.

## Alcance de la confirmación

No se recibió un desglose de los mensajes de error/confirmación ni una confirmación específica de TalkBack con fuente150% y orientación horizontal. Tampoco se tomó una grabación de audio ni una captura final durante esta confirmación. Esos puntos no se declaran aprobados por inferencia. Las pruebas automáticas de fuente150% y horizontal sí están aprobadas en CI, con su alcance propio.

La captura previa de pantalla abierta está en `fase3/manual-talkback/01-pantalla-abierta.png`; acredita la pantalla y el foco observado, no audio ni el recorrido completo.

## Restauración

Tras terminar la prueba, se comprobó que el único servicio habilitado era Google TalkBack. Se retiró el servicio activado para esta validación y se verificó `enabled_accessibility_services=null` y `accessibility_enabled=0` en emulator-5554. El emulador queda disponible para uso normal. No se cambiaron otros ajustes en este cierre.

## Continuidad

La confirmación manual funcional deja de ser un bloqueo por ausencia de respuesta. PRZ09 se mantiene parcial respecto de su cobertura detallada150%/horizontal con TalkBack y PRZ13 respecto de capturas finales. Se puede avanzar con el PR como borrador, declarando esos límites. No se publicó PR ni se hizo merge/release en esta actualización.
