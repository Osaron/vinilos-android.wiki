# Corte de Vinilos 0.4.0 · W8

**21 de noviembre de 2026.** CI aprobada. El candidato está en el [PR #127 hacia main](https://github.com/Osaron/vinilos-android/pull/127), pendiente de revisión.

## Código y APK

- La ejecución compiló el merge de prueba `4dfc70223bb8d4e7a15323e4c36fe89fff92b4d3`. Su árbol Git coincide con el de la rama del PR. Verificar nuevamente el árbol al integrar a main.
- APK debug 0.4.0, código de versión 5, paquete `co.edu.uniandes.vinilos`, Android 5.0 (API 21) como mínimo. Firma del APK verificada.
- SHA-256 del artefacto `vinilos-debug`: `2b26ad07a2ba0bfb520904ce2242aaee86c6afa2ffd83f62caaa5ace4e9e85e8`.

## Resultados de CI

[Compilación, Lint y pruebas instrumentadas](https://github.com/Osaron/vinilos-android/actions/runs/44919003898). Cifras extraídas del resumen HTML de cada emulador.

| Android API | Pruebas informadas | Fallos | Omitidas |
|---|---:|---:|---:|
| 21 | 81 | 0 | 5 |
| 29 | 82 | 0 | 6 |
| 34 | 82 | 0 | 6 |

## Verificación de entrega

- [ ] Integrar el PR aprobado a main y cotejar el árbol del commit con el árbol probado en CI.
- [ ] Crear el tag `v0.4.0-w8` y publicar el APK de CI con su SHA-256.
- [ ] Descargar el APK publicado, comprobar el SHA-256, instalarlo en API 21 y probar el arranque con BackVynils. El emulador local no arrancó durante la verificación del candidato.
- [ ] Registrar los enlaces de la release y la descarga en esta página.
