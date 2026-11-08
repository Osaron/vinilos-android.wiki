# Sprint 2 – Artefactos de prueba

*(Se completa durante el Sprint 2.)*

| Artefacto | Estado |
|---|---|
| Inventario de pruebas | En curso (ver abajo) |
| Scripts / casos de prueba en Espresso | En curso: regresión de Sprint 1 vigente; HU07 con 7 escenarios E2E ([PR #61](https://github.com/Osaron/vinilos-android/pull/61) y [PR #68](https://github.com/Osaron/vinilos-android/pull/68)) |
| Reportes de defectos | Pendiente |
| Análisis de desempeño | Pendiente |

## Inventario de pruebas (actualizado 5 nov 2026)

### HU07 – Pruebas unitarias (JVM)

Agregadas en el [PR #57](https://github.com/Osaron/vinilos-android/pull/57) para las validaciones del formulario ([#18](https://github.com/Osaron/vinilos-android/issues/18)) y los estados de envío ([#20](https://github.com/Osaron/vinilos-android/issues/20)). No necesitan emulador ni backend. Se ejecutan con `./gradlew testDebugUnitTest`.

| ID | Clase · prueba | Qué verifica | Estado |
|---|---|---|---|
| UT-HU07-01 | AlbumFormValidatorTest · formulario válido produce el álbum con fecha ISO y textos sin espacios | Un formulario correcto se convierte en la solicitud de POST /albums (fecha yyyy-MM-dd, textos recortados) | Ejecutado ✅ |
| UT-HU07-02 | AlbumFormValidatorTest · todos los campos son obligatorios | Cada campo vacío se marca como obligatorio | Ejecutado ✅ |
| UT-HU07-03 | AlbumFormValidatorTest · la portada debe ser una URL http o https | Rechaza portadas sin esquema http(s) o sin host | Ejecutado ✅ |
| UT-HU07-04 | AlbumFormValidatorTest · la fecha debe tener formato dd-mm-aaaa y existir | Rechaza formatos distintos y fechas inexistentes (31/02) | Ejecutado ✅ |
| UT-HU07-05 | AlbumFormValidatorTest · la fecha no puede ser posterior a hoy pero hoy es válido | Rechaza fechas futuras y acepta la de hoy | Ejecutado ✅ |
| UT-HU07-06 | AlbumFormValidatorTest · género y sello solo aceptan los valores del backend | Solo acepta los géneros y sellos que admite BackVynils | Ejecutado ✅ |
| UT-HU07-07 | CreateAlbumViewModelTest · con errores no envía la solicitud y muestra los errores | Un formulario inválido no llega al repositorio | Ejecutado ✅ |
| UT-HU07-08 | CreateAlbumViewModelTest · después del primer intento los errores se actualizan al corregir | Los mensajes desaparecen al corregir el campo | Ejecutado ✅ |
| UT-HU07-09 | CreateAlbumViewModelTest · envía el álbum válido y entrega el álbum creado | Estado de envío y álbum creado al responder el backend | Ejecutado ✅ |
| UT-HU07-10 | CreateAlbumViewModelTest · pulsaciones repetidas durante el envío crean un solo álbum | Sin álbumes duplicados por varios toques | Ejecutado ✅ |
| UT-HU07-11 | CreateAlbumViewModelTest · si falla conserva los datos y permite reintentar | Ante un error se conservan los datos y se puede reintentar | Ejecutado ✅ |
| UT-HU07-12 | CreateAlbumViewModelTest · mientras envía no se puede editar el formulario | El formulario queda bloqueado durante el envío | Ejecutado ✅ |

Resultado local: 22/22 pruebas unitarias del proyecto (12 de HU07 y 10 existentes).

### HU07 – E2E con Espresso

El formulario y el consumo de POST /albums ([#17](https://github.com/Osaron/vinilos-android/issues/17), [#19](https://github.com/Osaron/vinilos-android/issues/19)) se integraron en develop con el [PR #61](https://github.com/Osaron/vinilos-android/pull/61). Los escenarios usan dobles del repositorio (`DobleCreacionAlbum`), sin backend. Seguimiento en [#21](https://github.com/Osaron/vinilos-android/issues/21).

| ID | Given | When | Then | Prueba | Estado |
|---|---|---|---|---|---|
| – | El catálogo tiene álbumes | El coleccionista llena el formulario y guarda | Vuelve al catálogo y aparece el álbum nuevo | CreateAlbumNavigationTest.creaUnAlbumDesdeElCatalogoYVuelveConLaListaActualizada | Ejecutado ✅ API 21, 29 y 34 ([PR #61](https://github.com/Osaron/vinilos-android/pull/61)) |
| – | El formulario tiene datos | Pulsa Cancelar | Vuelve al catálogo sin enviar nada | CreateAlbumNavigationTest.cancelarVuelveAlCatalogoSinEnviar | Ejecutado ✅ API 21, 29 y 34 ([PR #61](https://github.com/Osaron/vinilos-android/pull/61)) |
| ESC-22 | El formulario está vacío | Pulsa Guardar | Los 6 campos muestran "Este campo es obligatorio." y no se envía nada | CreateAlbumValidacionesYErroresTest.esc22_formularioVacioMuestraCamposObligatoriosYNoEnvia | Ejecutado ✅ local API 34 · CI en [PR #68](https://github.com/Osaron/vinilos-android/pull/68) |
| ESC-23 | Portada sin http(s) y fecha inexistente o futura | Pulsa Guardar | Se muestra el mensaje de cada campo y no se envía nada | CreateAlbumValidacionesYErroresTest.esc23_datosConFormatoInvalidoMuestranSuMensajeYNoSeEnvian | Ejecutado ✅ local API 34 · CI en [PR #68](https://github.com/Osaron/vinilos-android/pull/68) |
| ESC-24 | El formulario muestra errores | Corrige los campos y guarda | Los mensajes desaparecen y se crea el álbum con los datos corregidos | CreateAlbumValidacionesYErroresTest.esc24_alCorregirLosErroresSeCreaElAlbum | Ejecutado ✅ local API 34 · CI en [PR #68](https://github.com/Osaron/vinilos-android/pull/68) |
| ESC-25 | El servicio falla (sin red o 400) | Pulsa Guardar y luego reintenta | Se informa el error, se conservan los datos y el reintento crea el álbum | CreateAlbumValidacionesYErroresTest.esc25_siElServicioFallaSeConservanLosDatosYSePuedeReintentar | Ejecutado ✅ local API 34 · CI en [PR #68](https://github.com/Osaron/vinilos-android/pull/68) |
| ESC-26 | La solicitud está en curso | Pulsa Guardar varias veces | El formulario queda bloqueado y se envía una sola solicitud | CreateAlbumValidacionesYErroresTest.esc26_variasPulsacionesMientrasGuardaCreanUnSoloAlbum | Ejecutado ✅ local API 34 · CI en [PR #68](https://github.com/Osaron/vinilos-android/pull/68) |

### Regresión de Sprint 1 (HU01 y HU02)

Las pruebas instrumentadas de Sprint 1 ([[Sprint 1 ‐ Artefactos de prueba]]) siguen corriendo en cada PR, en emuladores con API 21, 29 y 34.

| Clase | Escenarios | Pruebas | Datos |
|---|---|---|---|
| AlbumCatalogTest | HU01 | 3 | Repositorio de prueba |
| AlbumDetailTest | HU02 | 4 | Repositorio de prueba |
| AlbumEstadosYNavegacionTest | ESC-14 a ESC-21 | 8 | Repositorio controlado |
| BackVynilsRealE2ETest | ESC-07, ESC-13 | 2 | BackVynils real (solo con `backendReal=true`) |

**Incidencia de CI (API 21):** desde el 1 nov, la ejecución en API 21 se queda detenida de forma intermitente en ESC-19 (11/17) hasta agotar el tiempo del job. Pasó en 3 de los 5 últimos runs, incluidos PRs que solo cambiaban documentación. Causa probable: en Android 5, con las animaciones desactivadas, el indicador de carga indeterminado mantiene ocupado el hilo principal, y la espera de inactividad de `onActivity`/Espresso no termina. Corrección en curso en la rama `fix/ESC-19-api21`.

**Actualización 8 nov 2026:** incidencia corregida con el [PR #58](https://github.com/Osaron/vinilos-android/pull/58), fusionado en develop el 6 nov. Las consultas de la pantalla mientras gira un indicador de carga se hacen con `runOnMainSync`, sin esperar a que la app quede inactiva. Desde entonces el job de API 21 no se ha vuelto a detener.

[[← Volver a Sprint 2|Sprint 2]]
