# HU13 · Diseño de crear premios y contrato

## Acceso integrado actualizado · 26 nov

[Principal desde selección de rol](https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=42-1272&starting-point-node-id=42-1272&show-proto-sidebar=1&scaling=scale-down&content-scaling=fixed) · [Directo a HU13](https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2445&starting-point-node-id=154-2445&show-proto-sidebar=1&scaling=scale-down&content-scaling=fixed) · [Recorridos y capturas](HU13-Prototipo-integrado-W8).

Ya se llega a HU13 desde «Ver premios» en Álbumes para coleccionista y visitante. El prototipo utiliza un ejemplo fijo para completar el formulario; la validación HTTP pertenece a los informes Android separados.

Actualizado el **26 de noviembre de 2026**, Colombia. Responsable: Hernán. Issue [#138](https://github.com/Osaron/vinilos-android/issues/138). Estado: **Android integrado en develop6f52aa4 mediante PR144; pruebas y perfilamiento publicados**.

[Resultados Android, CI, integración HU14 y mediciones](HU13-Validacion-y-perfilamiento-Hernan) · [Accesibilidad y límites](Matriz-de-accesibilidad-W8-Hernan). Los apartados de diseño/contrato siguientes documentan el avance original; las referencias a Android pendiente se corrigen abajo con su alcance.

## Enlaces del entregable

- [Flow 12 · HU13 en modo presentación](https://www.figma.com/proto/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2445&starting-point-node-id=154-2445&scaling=scale-down).
- [Sección de diseño, 17 pantallas editables](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2444).
- [Catálogo](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2474), [formulario vacío](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2500), [validación](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2567), [formulario completo](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2636) y [creación confirmada](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2819).
- [Resultado incierto](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2827), [catálogo con regreso al borrador](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=155-809) y [error al refrescar tras éxito](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2968).
- [Componentes reutilizables](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2995) y [anotaciones](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2987).

## Diseño y alcance

Se mantuvieron los tonos grises y **Roboto**, verificado en los nodos originales y en el resultado. Pantallas de 360 × 800, campos y botones Material editables, tarjetas/mensajes/barra superior y navegación como instancias reutilizables. La captura de composición se inspeccionó; se corrigieron los botones para ocupar el ancho del formulario y se adaptó el texto del selector al contexto de premios.

**Entrada propuesta para Android:** Álbumes → Ver premios. La consulta no agrega autenticación; Crear premio reutiliza el coleccionista activo de HU12/HU15. El prototipo demuestra la selección cuando no hay uno activo. No se agrega una cuarta pestaña ni se reescriben pantallas originales. El marco de acceso es una variante de diseño para HU13, no una captura de la implementación actual.

El rol «coleccionista» y la confirmación de descarte provienen de la propuesta del equipo. La lectura oficial de cierre exige las 8 historias del MVP; no se atribuye a esa rúbrica un criterio específico de HU13. Falta ratificar entrada/rol y retorno contextual con el equipo, además del acuerdo técnico con Donaldo.

## Estados publicados

| Marco | Enlace |
|---|---|
| HU13-00 Acceso a premios | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2445) |
| HU13-01 Catalogo · cargando | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2470) |
| HU13-02 Catalogo · lista | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2474) |
| HU13-03 Catalogo · vacio | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2483) |
| HU13-04 Catalogo · error | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2492) |
| HU13-05 Crear premio · vacio | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2500) |
| HU13-06 Crear premio · validacion | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2567) |
| HU13-06b Crear premio · completo | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2636) |
| HU13-07 Crear premio · guardando | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2699) |
| HU13-08 Crear premio · error recuperable | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2756) |
| HU13-09 Catalogo · premio creado | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2819) |
| HU13-10 Crear premio · resultado incierto | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2827) |
| HU13-11 Confirmar salida | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2884) |
| HU13-12 Seleccionar coleccionista | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2899) |
| HU13-13 Creado · error al actualizar | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2968) |
| HU13-14 Referencia visual · selector HU14 | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=154-2977) |
| HU13-10b Catalogo · conserva borrador | [Abrir](https://www.figma.com/design/MkdUukCRycnXvpfRPQj8Tp/Vinilos---Wireframes-UX-UI?node-id=155-809) |

El caso de resultado incierto tiene catálogo contextual propio y regreso al borrador, sin botón de reenviar. Un éxito confirmado con fallo de refresco ofrece repetir la lectura, nunca la creación. Los estados alternativos de vacío y error tienen puntos de inicio propios.

## Verificación del prototipo

- **Recorrido manual en Chrome:** Ver premios → carga → catálogo → Crear premio → seleccionar coleccionista → formulario vacío → Guardar → errores por campo → tocar un campo para completar el ejemplo → Guardar → Guardando → catálogo con «Premio creado».
- **Resultado incierto:** Ver catálogo → catálogo contextual → Volver al borrador; se observó el regreso al marco con los mismos valores de ejemplo.
- **Grafo:** 10 conexiones críticas comprobadas; 104 nodos con reacción activa, 104 acciones finales. Se conservaron los 11 puntos de inicio previos, incluido HU14.
- **Estructura:** 984 descendientes, 209 textos, 145 instancias, 18 instancias de campo Material, 24 botones Material y 259 nodos con variables vinculadas. No hay imágenes aplanadas usadas como pantallas.
- **Tipografía:** todos los textos del nuevo flujo pertenecen a Roboto. Son recuentos estructurales del diseño, no métricas de rendimiento de Android.

**Límites:** Figma simula la escritura con datos fijos al tocar un campo; no es un formulario con entrada libre ni realiza HTTP. Las pantallas alternas muestran el tratamiento previsto de los errores, sin provocar una caída real de la API. Al publicar el diseño todavía faltaban esas pruebas Android. Posteriormente se probaron borrador, rotación, doble toque, Scanner y CI API21/29/34; TalkBack tiene confirmación funcional manual y límites de cobertura detallada. Ver el informe Android enlazado arriba. La referencia del prototipo al selector HU14 es visual. La integración HTTP posterior queda documentada por separado en el informe Android.

## Contrato HTTP previo, comprobado el 24 de noviembre

BackVynils aislado en localhost:3001, PostgreSQL 13 independiente del backend existente. Imagen ejecutada `sha256:518d86b7334fc963808093ac2696ac4678809094bef0ea8b081f69540fc5c29b`; no se afirma igualdad exacta con el checkout local de fuentes.

| Operación/caso | Resultado observado |
|---|---|
| GET /prizes | 200, arreglo con id/name/description/organization y performerPrizes |
| POST /prizes con name, description, organization | 200 y objeto con ID numérico generado |
| GET /prizes/{id} después de crear | 200; catálogo y SQL confirman persistencia |
| Campo omitido o string vacío, para cada uno de los 3 campos | 400 |
| Solo espacios en los campos | 200: validar trim y contenido en Android |
| Repetir exactamente la misma creación | 200 y otro ID: no hay idempotencia ni unicidad acreditadas |
| Tipo inválido o collectorId adicional | 400 |
| ID inexistente | 404 |

Se ejecutaron 16 consultas. El formulario debe conservar borrador ante fallo confirmado, bloquear envíos concurrentes y no repetir automáticamente el POST ante timeout incierto. El JSON de creación solo contiene `name`, `description` y `organization`; no enviar `collectorId`, `id` ni `performerPrizes`. No se inventan máximos de longitud ni reglas de unicidad.

## Accesibilidad prevista

Etiquetas permanentes, errores por campo además del color, foco en primer inválido, objetivos táctiles de 48 dp y anuncios de carga/guardado/éxito una vez. Contenido desplazable para fuente ampliada y horizontal. Se conservarán campos/errores/estado al rotar y no se relanzará un POST desde la recreación del Fragment. La verificación de este apartado corresponde al diseño. Los resultados Android posteriores están separados en la matriz de accesibilidad enlazada arriba.

## Siguiente paso

La implementación y el merge ya terminaron. Confirmar el SHA/hash del APK oficial, cruzar las evidencias con ese corte y cerrar los pendientes declarados de calidad/revisión. No hace falta abrir otro PR de HU13.

## Captura revisada

![Composición HU13](images/hu13-w8/HU13_COMPOSICION_VERIFICADA.png)
