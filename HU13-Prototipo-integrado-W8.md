# HU13 · Prototipo integrado al recorrido principal

Actualizado el 26 de noviembre de 2026, Colombia. Se completó la conexión del prototipo de HU13 al inicio compartido que indicó Hernán. Es una actualización de Figma y documentación; el código Android, APK y release no se modificaron.

## Abrir el entregable

- [Prototipo principal, desde Seleccionar rol](https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=42-1272&starting-point-node-id=42-1272&show-proto-sidebar=1&scaling=scale-down&content-scaling=fixed).
- [Acceso directo a Flow 12 · HU13 Crear premio](https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2445&starting-point-node-id=154-2445&show-proto-sidebar=1&scaling=scale-down&content-scaling=fixed).
- [Diseño de los nuevos accesos en Álbumes](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=193-774).

Desde el principal: **Seleccionar rol → Continuar como Coleccionista o Visitante → Álbumes → Ver premios → Crear premio → seleccionar coleccionista → formulario → validación → ejemplo completo → guardado → confirmación.** El flujo independiente de HU13 ya existía; el faltante resuelto fue su acceso desde los catálogos del recorrido principal. No se presenta como creación nueva de todas las pantallas.

## Cambios realizados

| Nodo | Cambio |
|---|---|
| Álbumes,2:5381 | Se agregó la instancia193:774 «Ver premios», copiada de 154:2462. Primer control del contenido, antes de buscar;328×48 y 48 px de alto como el original |
| Álbumes–Visitante,42:1186 | Se agregó la instancia193:781 «Ver premios», con el mismo componente y ubicación |
| Ambos accesos | Conservan la interacción Click → HU13-01 Catálogo cargando,154:2470, seguida del catálogo154:2474 |
| Botón flotante «+»,2:5425 | Y relativa536→472 para que no tape el nombre del último álbum tras incorporar el acceso. Se mantuvieron tamaño56×56 y enlace de creación |

Se reutilizó la instancia Material3 existente con su etiqueta, variables y propiedades; no se crearon pantallas aplanadas ni se sustituyeron los flujos del equipo. Flow 6 conserva su inicio42:1272 y Flow 12 aparece seleccionable en la lista del prototipo. Los estados alternativos de HU13 continúan disponibles como flujos propios.

El conector permitió inspeccionar los marcos, pero después informó límite de llamadas del plan Starter. La edición y la comprobación se completaron mediante el editor normal en Chrome. No se afirma una auditoría nueva de todo el grafo por API; la evidencia actual son las interacciones visibles, destinos de navegación y capturas del navegador. La sesión de trabajo se identifica en el JSON de soporte.

## Recorridos comprobados en el navegador

| Recorrido | Resultado observado |
|---|---|
| Principal como visitante |42:1272 →42:1186 →154:2470 →154:2474; acceso «Ver premios» visible y operativo |
| Principal como coleccionista |42:1272 →2:5381 →154:2470 →154:2474; sin necesidad de cambiar manualmente a Flow 12 |
| Crear y validar | Catálogo → selector154:2899 → formulario154:2500 → guardar vacío → errores154:2567 |
| Completar y guardar | Tocar campo carga ejemplo154:2636 → guardar154:2699 → confirmación y premio154:2819 |
| Volver a Álbumes | Navegación inferior desde el resultado vuelve a 2:5381, donde sigue el nuevo acceso |
| Regresión del botón «+» | Abre Crear álbum2:5771 después del ajuste de posición; no se guardó un álbum |
| Acceso independiente | Se seleccionó Flow 12 en la lista; abrió154:2445 y se dejó disponible como pestaña de entrega |

Capturas guardadas e inspeccionadas:01 catálogo de coleccionista,02 errores de campos,03 confirmación,04 catálogo de visitante y 05 Flow 12 seleccionable. La presentación se ajustó con «Fit width and height» para ver los marcos completos, sin cambiar sus dimensiones 360×800.

## Alcance y límites

- Es un prototipo interactivo de Figma con **datos de ejemplo predeterminados**: al tocar un campo se pasa al ejemplo completo. No es un formulario de entrada libre ni realiza HTTP o guarda en una base de datos.
- La elección de coleccionista es ilustrativa. No se acredita una sesión o autorización persistente entre todos los flujos por cambiar el rol inicial.
- Los estados de error de red y resultado incierto ya existentes no se provocaron otra vez en esta comprobación; se conservan sus enlaces y la evidencia anterior.
- No se ejecutaron nuevas pruebas Android, Scanner, TalkBack, CI ni perfilamiento por este ajuste de Figma. Los resultados Android vigentes siguen en el informe postmerge cc75082.

## Checklist

- [x] Acceso a premios desde los dos catálogos del flujo principal.
- [x] Enlace directo a HU13 y disponibilidad de Flow 12 comprobados.
- [x] Creación, validación, ejemplo completo y confirmación recorridos desde el principal.
- [x] Navegación de regreso y acceso a crear álbum conservados.
- [x] Capturas y destinos observados guardados en CAMBIOS_Y_RECORRIDOS.json.
- [x] Actualizar enlaces de diseño, plan y contexto de continuidad.

La confirmación del APK oficial y los otros pendientes de entrega se mantienen en el plan; no se consideran cerrados por completar el prototipo.

## Capturas del resultado

![Acceso desde Álbumes](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-prototipo-integrado-26nov/01-catalogo-coleccionista.jpg)

![Validación del formulario](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-prototipo-integrado-26nov/02-validacion-campos.jpg)

![Confirmación de creación](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-prototipo-integrado-26nov/03-premio-creado.jpg)

[Registro de cambios y recorridos](https://raw.githubusercontent.com/wiki/Osaron/vinilos-android/evidencia/w8-hernan/hu13-prototipo-integrado-26nov/CAMBIOS_Y_RECORRIDOS.json).
