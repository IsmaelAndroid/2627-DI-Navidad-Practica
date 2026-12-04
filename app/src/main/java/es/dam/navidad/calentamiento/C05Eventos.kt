package es.dam.navidad.calentamiento

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.dam.navidad.comun.Bloque
import es.dam.navidad.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 5 · Eventos y lambdas
 *  Palabras que vas a usar: lambda { }, () -> Unit, (String) -> Unit, it, onClick
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen UF1-UF2, pregunta 32)
 *  P: ¿Cómo se pasa un evento a un componente? ¿Realizan los eventos la misma
 *     acción en todos los elementos?
 *  R: El evento es un parámetro más de la función: una LAMBDA entre llaves que
 *     se ejecuta cuando ocurre la acción. No realizan la misma acción en todos.
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 33)
 *  P: Explica las tres piezas de la programación basada en eventos.
 *  R: FUENTE: el componente donde se produce (el botón).
 *     OBJETO DE EVENTO: la información de lo que ha pasado.
 *     OYENTE: quien lo recibe y ejecuta la acción. En Compose es la lambda
 *     (onClick = { … }), así que no hay que registrarlo aparte.
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 4)
 *  P: ¿Qué inconveniente tiene asociar el evento en XML (android:onClick="enviar")?
 *  R: El enlace es solo por nombre: si lo escribes mal, el compilador no lo
 *     detecta y falla al ejecutar. En Compose el evento es una lambda.
 */

// ── Ejemplo A (resuelto) · una lambda es "código guardado en una variable" ──
@Composable
private fun EjemploA() {
    var mensaje by remember { mutableStateOf("—") }

    // () -> Unit  significa: "función que no recibe nada y no devuelve nada"
    val saludar: () -> Unit = { mensaje = "¡Feliz Navidad!" }
    // (String) -> Unit  significa: "función que RECIBE un String"
    val saludarA: (String) -> Unit = { nombre -> mensaje = "¡Feliz Navidad, $nombre!" }

    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = saludar) { Text("Saludar") }                 // pasamos la lambda guardada
        Button(onClick = { saludarA("Ana") }) { Text("Saludar a Ana") } // lambda que llama a otra
    }
    Text(mensaje)
}

// ── Ejemplo B (resuelto) · un componente que RECIBE un evento ─────────────
// El parámetro onPulsar es el evento. Quien use el componente decide qué hace.
@Composable
private fun BotonNavidad(texto: String, onPulsar: () -> Unit) {
    OutlinedButton(onClick = onPulsar) { Text("🎄 $texto") }
}

@Composable
private fun EjemploB() {
    var villancicos by remember { mutableStateOf(0) }
    var copos by remember { mutableStateOf(0) }
    // MISMO componente, acciones DISTINTAS: el evento no hace lo mismo en todos
    BotonNavidad("Cantar") { villancicos++ }
    BotonNavidad("Nevar") { copos += 10 }
    Text("Villancicos: $villancicos · Copos: $copos")
}

// ── Ejemplo C (resuelto) · un evento que ENTREGA un dato ─────────────────
@Composable
private fun BotonRegalo(nombre: String, onElegir: (String) -> Unit) {
    // Al pulsar, el componente entrega SU nombre a quien lo escuche
    Button(onClick = { onElegir(nombre) }) { Text(nombre) }
}

@Composable
private fun EjemploC() {
    var elegido by remember { mutableStateOf("ninguno") }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        BotonRegalo("Bici") { elegido = it }     // it = el String que entrega el componente
        BotonRegalo("Libro") { elegido = it }
    }
    Text("Has elegido: $elegido")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen UF1-UF2, pregunta 32)
//  R: El evento es un parámetro más: una lambda que se ejecuta cuando ocurre la acción.
//
//  ✏️ TODO C5.1 · Usa el componente BotonNavidad
//  Usa BotonNavidad (Ejemplo B) TRES veces con textos "Uno", "Dos" y "Tres".
//  Cada uno debe sumar a un mismo estado `total` una cantidad distinta: 1, 2 y 3.
//  Debajo, un Text: "Total: X".
//  👉 Commit: "C5.1 tres botones navideños"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC5_1() {
    Pendiente("C5.1")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 33)
//  R: Fuente = componente donde ocurre; objeto de evento = información de lo
//     ocurrido; oyente = la lambda que ejecuta la acción.
//
//  ✏️ TODO C5.2 · Señala las tres piezas (contesta en el comentario, no hay código)
//  En el Ejemplo C, en la línea  BotonRegalo("Bici") { elegido = it }
//    - ¿Cuál es la FUENTE?            → (escribe aquí)
//    - ¿Cuál es el OBJETO DE EVENTO?   → (escribe aquí)
//    - ¿Cuál es el OYENTE?             → (escribe aquí)
//  👉 Commit: "C5.2 piezas del evento"
// ─────────────────────────────────────────────────────────────────────────

@Composable
fun PantallaC5() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 5 · Eventos y lambdas", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo A · lambdas guardadas") { EjemploA() }
        Bloque("Ejemplo B · componente que recibe un evento") { EjemploB() }
        Bloque("Ejemplo C · evento que entrega un dato") { EjemploC() }
        Bloque("✏️ C5.1 · Tres botones navideños") { EjercicioC5_1() }
        Bloque("✏️ C5.2 · Piezas del evento") { Text("Contesta en el comentario del código (TODO C5.2).") }
    }
}
