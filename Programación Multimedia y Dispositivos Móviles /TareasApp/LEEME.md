# TareasApp: proyecto para probar la respuesta del modelo

## Qué es del modelo y qué se añadió
Copiado TAL CUAL de la respuesta del modelo:
- res/values/colors.xml (solo se envolvieron los colores en `<resources>`)
- res/layout/item_tarea.xml
- TareaAdapter.kt
- Cuerpo de MainActivity.kt

Añadido porque faltaba (esto va al apartado "¿Compilaría sin modificaciones?"):
1. res/layout/activity_main.xml: el RecyclerView `rvTareas`.
2. Imports y package de MainActivity.kt: el "fragmento" venía sin ellos.
3. Package: el proyecto usa `com.example.tareas`, el mismo que inventó el modelo,
   así que aquí no hay que cambiarlo. En un proyecto propio con otro package sí.
4. Gradle con version catalog (gradle/libs.versions.toml).
5. Plantilla estándar: Tarea.kt, Manifest, themes.xml (Material3 DayNight), strings.xml.

## Pruebas que tienes que hacer TÚ (apunta el resultado real)
- [ ] Abrir en Android Studio (File > Open > carpeta TareasApp) y esperar al Gradle Sync.
      ¿Hay errores? Apúntalos.
- [ ] Run en el emulador. Pulsar una tarea: ¿cambia el fondo? ¿solo se anima esa fila?
- [ ] Pulsar dos veces muy rápido la misma tarea: ¿vuelve a su estado original?
- [ ] Emulador > Ajustes > Pantalla > Tema oscuro, volver a la app: ¿se lee el texto
      en las tarjetas blancas?
- [ ] Girar la pantalla tras marcar tareas: ¿se pierde el estado?
- [ ] (Opcional) Lanzar el prompt SIN el bloque [RESTRICCIONES] al mismo modelo y comparar.
