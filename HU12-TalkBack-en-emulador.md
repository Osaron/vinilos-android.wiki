# HU12 — Recorrido con TalkBack en emulador

**Fecha:** 19 de noviembre de 2026, Colombia. **Responsable:** @Tibisaytarazona.

**Código:** `34494a80bc829e2f2b944e8eace40aaab41eb260`, [PR #120](https://github.com/Osaron/vinilos-android/pull/120), sobre develop con la integración del PR #119.

[Ejecución aprobada](https://github.com/Osaron/vinilos-android/actions/runs/44670569044). Emulador Android API 29 x86_64, TalkBack AOSP 5.0.7 (`com.android.talkback`), eSpeak 1.52.0. Servicio y exploración táctil habilitados, verificados en la ejecución.

| Fuente efectiva | Recorrido ejecutado | Resultado |
|---|---|---|
| 100 % · 1.0 | Exploración inicial, deslizamientos, selección, diálogo y regreso | 1/1 aprobado, una asociación |
| 130 % · 1.3 | Mismo recorrido con escala comprobada en la Activity | 1/1 aprobado, una asociación |

## Qué se comprobó

1. La exploración táctil enfoca «Agregar músico» en el detalle de la banda y el doble toque abre el selector.
2. Los deslizamientos permiten recorrer Atrás, el título, la banda e identificar al músico.
3. El doble toque selecciona al músico. El registro del sintetizador contiene los estados `not checked` y `checked` al recorrer la opción.
4. Se alcanza «Agregar músico» y se abre el diálogo; se registra el texto que advierte el cambio de asociación si pertenece a otra banda.
5. Al confirmar se regresa al detalle con el músico agregado y se registra una única asociación: músico 101, banda 200.
6. El sintetizador recibe el nombre del integrante al regresar. Las capturas conservan el foco de TalkBack y el resultado.

Los repositorios son controlados y en memoria. La prueba comprueba interacción con el servicio real de TalkBack y el estado de interfaz. No acredita una escritura contra el backend real, escucha humana del audio ni compatibilidad con otras versiones del lector.

## Observación de usabilidad: foco después de seleccionar

En ambas escalas, después de seleccionar el músico, el registro muestra foco nulo. El siguiente deslizamiento vuelve a Atrás y hay que recorrer de nuevo título, banda y opción hasta llegar a confirmar. El recorrido se pudo completar y el estado seleccionado se conserva; queda como mejora mantener el foco en la opción al actualizar el estado. Los archivos `recorrido.txt` conservan la secuencia, incluyendo la recuperación del foco y el estado `checked=true`.

## Evidencia por escala

### Fuente 1.0

![Foco en el músico, fuente 1.0](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.0/hu12-talkback-02-musico-foco.png)

![Confirmación con TalkBack, fuente 1.0](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.0/hu12-talkback-05-dialogo-foco.png)

![Regreso a la banda con integrante, fuente 1.0](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.0/hu12-talkback-06-regreso-banda.png)

[Instrumentación](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.0/instrumentation.txt) · [Foco y resultado](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.0/recorrido.txt) · [Textos enviados al sintetizador](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.0/sintetizador.log) · [Servicios activos](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.0/servicios.txt)

### Fuente 1.3

![Foco en el músico, fuente 1.3](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.3/hu12-talkback-02-musico-foco.png)

![Confirmación con TalkBack, fuente 1.3](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.3/hu12-talkback-05-dialogo-foco.png)

![Regreso a la banda con integrante, fuente 1.3](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.3/hu12-talkback-06-regreso-banda.png)

[Instrumentación](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.3/instrumentation.txt) · [Foco y resultado](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.3/recorrido.txt) · [Textos enviados al sintetizador](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.3/sintetizador.log) · [Servicios activos](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w7-tibisay/hu12-talkback/font-1.3/servicios.txt)

## Reproducción

El workflow `.github/workflows/hu12-talkback.yml` instala los APK auxiliares desde F-Droid, verifica sus SHA-256 y prepara los datos de voz y su versión. El script ejecuta el caso dedicado con servicio activo, fuente 1.0 y 1.3 y límite de duración. Los gestos se envían al dispositivo táctil virtual usando el formato nativo de sus eventos; la prueba falla si no obtiene el foco o no completa la asociación. Los primeros intentos del ejecutor no completaron el recorrido; esta página corresponde únicamente al corte aprobado indicado arriba.

La prueba se omite en la regresión ordinaria cuando no está configurado el entorno dedicado. La regresión Android del mismo commit pasó en API 21, 29 y 34.

[HU12](HU12-Agregar-músicos-a-una-banda) · [Artefactos del Sprint 3](Sprint-3-‐-Artefactos-de-prueba)

## Corrección posterior del foco · 20 de noviembre

La observación anterior tiene [corrección validada con TalkBack en ambas escalas](HU12-Conservar-foco-TalkBack), PR #122. Mantiene el músico seleccionado y enfocado y alcanza confirmar con un solo deslizamiento. Integrado en develop `5550e8b` mediante PR #122. Los registros originales de esta página se conservan como reproducción previa.
