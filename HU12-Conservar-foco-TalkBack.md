# HU12 — Conservar el foco de TalkBack al seleccionar

20 de noviembre de 2026, Colombia. Responsable: @Tibisaytarazona.

**Código probado:** `8467a1696d885b911dde2bb0a65818b4c13f93a7`, [PR #122](https://github.com/Osaron/vinilos-android/pull/122), sobre develop con PR #120 integrado. Corrección integrada en develop mediante PR #122, commit `5550e8bfcfb2fbce679bcf921f3ccbae3f9d04cf`, el 21 de noviembre de 2026. Los archivos de HU12 coinciden con el corte probado; el merge incluye además el ajuste independiente de HU09 del PR #125, con su propia CI aprobada.

## Problema y cambio

En el [recorrido anterior](HU12-TalkBack-en-emulador), al seleccionar un músico se recreaban las opciones y se perdía el foco. El siguiente deslizamiento volvía a Atrás. El selector ahora conserva las vistas cuando los IDs y el orden de los músicos no cambian y actualiza sus textos, selección y disponibilidad. Cuando cambia la lista sí reconstruye sus opciones.

## Validación con TalkBack

[Ejecución dedicada](https://github.com/Osaron/vinilos-android/actions/runs/44850870801). Emulador API 29 x86_64, TalkBack AOSP 5.0.7 y eSpeak 1.52.0. Datos controlados y fuente efectiva verificada en la Activity.

| Fuente | Resultado | Comprobaciones nuevas |
|---|---|---|
| 100 % | 1/1 aprobado | El músico sigue enfocado y seleccionado; un deslizamiento alcanza confirmar. |
| 130 % | 1/1 aprobado | El músico sigue enfocado y seleccionado; un deslizamiento alcanza confirmar. |

El recorrido también confirma una única asociación del músico 101 con la banda 200 y el regreso con el integrante visible. Los registros incluyen `focus_retained=true`, `one_swipe_reaches_confirm=true` y el resultado de la asociación.

La [regresión ordinaria](https://github.com/Osaron/vinilos-android/actions/runs/44850873043) verifica build y API 21/29/34. El caso con TalkBack se omite fuera de su entorno dedicado. Estos recorridos usan repositorios en memoria; no acreditan persistencia HTTP ni escucha humana de audio.

## Comparación del paso posterior a la selección

| Código | Foco tras seleccionar | Deslizamientos hasta confirmar |
|---|---|---:|
| 34494a8 · antes | Nulo; vuelve a Atrás | 5 |
| 8467a16 · corrección | Conservado en la opción seleccionada | 1 |

Los valores corresponden al paso observado en los registros, no a una medición de todo el esfuerzo del recorrido.

### Fuente 1.0

![Opción seleccionada y enfocada](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-foco/font-1.0/hu12-talkback-03-seleccionado.png)

[Foco y resultado](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-foco/font-1.0/recorrido.txt) · [Instrumentación](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-foco/font-1.0/instrumentation.txt) · [Textos enviados al sintetizador](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-foco/font-1.0/sintetizador.log)

### Fuente 1.3

![Opción seleccionada y enfocada](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-foco/font-1.3/hu12-talkback-03-seleccionado.png)

[Foco y resultado](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-foco/font-1.3/recorrido.txt) · [Instrumentación](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-foco/font-1.3/instrumentation.txt) · [Textos enviados al sintetizador](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-foco/font-1.3/sintetizador.log)

[HU12](HU12-Agregar-músicos-a-una-banda) · [Artefactos del Sprint 3](Sprint-3-‐-Artefactos-de-prueba)
