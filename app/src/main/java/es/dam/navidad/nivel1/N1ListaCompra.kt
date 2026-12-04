@file:OptIn(ExperimentalMaterial3Api::class)

package es.dam.navidad.nivel1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.dam.navidad.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  🟢 NIVEL 1 · La lista de la compra de Nochebuena   (temas 1 y 2)
 *  Antes: Calentamientos 1, 2 y 3.
 *
 *  Qué tiene que hacer la pantalla:
 *   - Un campo para escribir un producto y un botón "Añadir" que solo funciona
 *     si se ha escrito algo.
 *   - Al añadir, el producto aparece en la lista y el campo se vacía.
 *   - Debajo, cuántos productos hay y un botón para vaciar la lista.
 *
 *  👉 Haz los TODO EN ORDEN y haz UN COMMIT AL TERMINAR CADA UNO
 *     (mensaje: "N1.1 ...", "N1.2 ..."). El profesor revisa los commits.
 * ═══════════════════════════════════════════════════════════════════════ */

@Composable
fun PantallaNivel1() {

    // ─────────────────────────────────────────────────────────────────────
    //  📘 TEORÍA (examen T3-4-5, pregunta 5)
    //  P: ¿Para qué sirven remember y mutableStateOf?
    //  R: mutableStateOf crea un estado observable (si cambia, Compose redibuja)
    //     y remember lo conserva entre redibujados.
    //
    //  ✏️ TODO N1.1 · Los dos estados de la pantalla
    //  Crea:
    //    - `producto`: String, empieza vacío ("")       → lo que se está escribiendo
    //    - `lista`: List<String>, empieza vacía (listOf()) → los productos añadidos
    //  👉 Commit: "N1.1 estados de la pantalla"
    // ─────────────────────────────────────────────────────────────────────
    // escribe aquí los dos estados

    // ─────────────────────────────────────────────────────────────────────
    //  📘 TEORÍA (examen UF1-UF2, pregunta 30)
    //  P: ¿Qué son los contenedores? ¿Qué trae Scaffold?
    //  R: Composables que no pintan nada pero organizan a otros. Scaffold es un
    //     contenedor de pantalla completa con huecos (slots) para las piezas
    //     típicas de una app: barra superior, contenido, botón flotante…
    //  (Ya está hecho: fíjate en que el contenido usa el `padding` del Scaffold.)
    // ─────────────────────────────────────────────────────────────────────
    Scaffold(
        topBar = { TopAppBar(title = { Text("🛒 Compra de Nochebuena") }) },
    ) { padding ->
        Column(
            Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {

            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen UF1-UF2, pregunta 34)
            //  P: ¿Qué hacen value y onValueChange en un campo de texto?
            //  R: value MUESTRA el estado y onValueChange lo ACTUALIZA.
            //
            //  ✏️ TODO N1.2 · El campo de texto
            //  Un OutlinedTextField conectado al estado `producto`,
            //  con label "Producto" y Modifier.fillMaxWidth().
            //  👉 Commit: "N1.2 campo de texto"
            // ─────────────────────────────────────────────────────────────
            Pendiente("N1.2")

            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen UF1-UF2, pregunta 40)
            //  P: Cuando el usuario hace una acción, ¿qué ocurre hasta que cambia la interfaz?
            //  R: El evento actualiza el estado, y el estado redibuja la interfaz.
            //  📘 TEORÍA (examen T3-4-5, pregunta 34)
            //  R: detectar → interpretar → VALIDAR → cambiar el estado → recomponer.
            //
            //  ✏️ TODO N1.3 · El botón Añadir
            //  Un Button "Añadir":
            //    - enabled solo si producto no está en blanco (isNotBlank)   ← VALIDAR
            //    - al pulsar: lista = lista + producto.trim()   y   producto = ""
            //  👉 Commit: "N1.3 botón añadir"
            // ─────────────────────────────────────────────────────────────
            Pendiente("N1.3")

            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen UF1-UF2, pregunta 38)
            //  P: ¿Qué hace Column?
            //  R: Apila los elementos uno debajo de otro, en vertical.
            //
            //  ✏️ TODO N1.4 · Pintar la lista
            //  Dentro de una Column, recorre `lista` con forEachIndexed y pinta
            //  un Text por producto con el formato:  "1. Turrón", "2. Cava"...
            //  Si la lista está vacía, pinta en su lugar "La lista está vacía".
            //  👉 Commit: "N1.4 pintar la lista"
            // ─────────────────────────────────────────────────────────────
            Pendiente("N1.4")

            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen UF1-UF2, preguntas 38 y 33)
            //  R: Row coloca los elementos en horizontal. Hay tres jerarquías de botón:
            //     una sola acción principal por pantalla (Button); las secundarias,
            //     OutlinedButton o TextButton.
            //
            //  ✏️ TODO N1.5 · El resumen
            //  Una Row con:
            //    - un Text "Total: X productos"   (lista.size)
            //    - un OutlinedButton "Vaciar" que deja la lista vacía (listOf()),
            //      activo solo si la lista no está vacía.
            //  👉 Commit: "N1.5 resumen y vaciar"
            // ─────────────────────────────────────────────────────────────
            Pendiente("N1.5")
        }
    }
}
