# Accessibility Scanner · HU09

Corte previsto: 4575bd29e791f1feb86f640eb78115d7b16f302c. No equivale al APK final de la entrega. Preparación iniciada20nov2026 Colombia.

## Preparación

- [x] Revisar instalación: AVD API35 actual no tiene Scanner; paquete vending es un stub sin actividad de tienda. No se sustituyen resultados Scanner por TalkBack/Lint.
- [x] Preparar AVD separado `Vinilos_Scanner_API_35`, API35/Android15 Google Play arm64, puerto5556. Original conservado en5554. Imagen oficial `system-images;android-35;google_apis_playstore;arm64-v8a` revisión9.
- [x] Usuario autenticado. Scanner instalado desde Google Play: 2.5.1.896851528 (331), servicio activado.
- [ ] Preparar backend local y datos demo; no publicar comentarios en backend compartido.
- [x] Vinilos debug instalado en el AVD nuevo. APK SHA256 `3dea5174445772283946a9204a8b4f9ec4d0b2dff00b5ba19149ccbe5bcb4e9c`; código4575bd2; resolución1080×2400, densidad420dpi. Falta registrar versión/configuración de Scanner tras instalarlo.

## Escaneos

- [x] Formulario inicial con álbum/coleccionista elegidos, fuente100%, vertical.
- [x] Validación vacía: errores de comentario/calificación visibles.
- [x] Formulario con borrador y calificación4, fuente150%, vertical.
- [x] Horizontal/fuente150%: desplazar hasta acciones y escanear zonas visibles.
- [x] Guardar resultados/capturas originales y registrar cada sugerencia (tipo, elemento, medida y recomendación).
- [x] Reproducir sugerencias; distinguir problema propio de configuración, estado deshabilitado o contenido de prueba.
- [x] Si procede, corregir en rama propia y verificar con Scanner nuevamente, guardando antes/después.
- [x] Publicar informe y actualizar plan; no certificar toda la app con la revisión de HU09.
- [x] Restaurar fuente/orientación/servicios de accesibilidad al finalizar.

## Referencias oficiales

- https://support.google.com/accessibility/android/answer/6376570
- https://developer.android.com/codelabs/starting-android-accessibility
- https://play.google.com/store/apps/details?id=com.google.android.apps.accessibility.auditor

Scanner revisa etiquetas, tamaño de objetivos, elementos interactivos y contraste. Sus sugerencias complementan la revisión manual y no garantizan accesibilidad por sí solas.

No hay resultados de Scanner aún. La tienda del AVD original es un stub sin actividad; en el AVD nuevo el usuario ya se autenticó y se instaló Scanner. Una descarga alternativa devolvió403; no se descargó ni ejecutó un APK alternativo.

Captura inicial `01-formulario.png` inspeccionada: álbum101, coleccionista100, formulario vacío envertical/fuente1.0. Introducción degrabación cancelada, sinanálisisverificado. Paquete decontexto preparado por solicituddelusuario.

**Resultado vigente21nov:** ver RESULTADO.md. Scanner completado paraHU09, hallazgo corregido en d70a75d; PR#125 pendiente de revisión/CI/integración. Los párrafos anteriores de preparación son históricos.
