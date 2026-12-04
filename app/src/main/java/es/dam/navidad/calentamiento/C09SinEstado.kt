package es.dam.navidad.calentamiento

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.dam.navidad.comun.Bloque
import es.dam.navidad.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 9 · Componente sin estado propio que avisa con un evento
 *  Palabras que vas a usar: parámetro de valor + parámetro de evento (Boolean) -> Unit
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 16)
 *  P: ¿Qué es un componente sin estado propio? ¿Por qué es más fácil de reutilizar?
 *  R: No guarda datos por su cuenta: solo DIBUJA lo que le pasan por parámetros
 *     y AVISA con eventos. El estado lo decide quien lo usa. Sirve en cualquier
 *     pantalla y siempre muestra exactamente lo que le indican.
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 15)
 *  P: ¿Cómo se asocia un evento a un componente propio? (SelectorMes)
 *  R: Se declara como un parámetro lambda (onSeleccion: (Int) -> Unit). Cuando
 *     ocurre algo, el componente llama a esa lambda para avisar hacia fuera, y la
 *     pantalla decide qué hacer.
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 21)
 *  P: ¿Por qué no se puede cambiar una propiedad de un componente ya dibujado?
 *  R: Porque no hay un objeto vivo del componente: es una función que dibuja con
 *     los parámetros que recibe. Para que cambie, se cambia el ESTADO del que
 *     salen los parámetros y Compose vuelve a dibujarlo.
 */

// ── Ejemplo A (resuelto) · un contador SIN estado propio ─────────────────
// valor  → lo que hay que pintar (viene de fuera)
// onCambio → evento: "el usuario quiere este valor nuevo"
@Composable
private fun Contador(valor: Int, onCambio: (Int) -> Unit, modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        // ❗ No hace valor++ (valor es un parámetro, es val). Solo AVISA.
        Button(onClick = { onCambio(valor - 1) }) { Text("−") }
        Text("  $valor  ")
        Button(onClick = { onCambio(valor + 1) }) { Text("+") }
    }
}

@Composable
private fun EjemploA() {
    // El ESTADO vive en la pantalla, no en el componente
    var adultos by remember { mutableStateOf(2) }
    var ninos by remember { mutableStateOf(1) }
    Text("Adultos"); Contador(adultos, onCambio = { adultos = it })
    Text("Niños");   Contador(ninos, onCambio = { if (it >= 0) ninos = it })  // la pantalla valida
    Text("Somos ${adultos + ninos} a cenar")   // la pantalla puede usar los dos valores
}

// ── Ejemplo B (resuelto) · ¿y si el componente tuviera estado propio? ─────
@Composable
private fun ContadorConEstadoPropio() {
    var valor by remember { mutableStateOf(0) }   // ← estado DENTRO del componente
    Button(onClick = { valor++ }) { Text("Propio: $valor") }
}

@Composable
private fun EjemploB() {
    ContadorConEstadoPropio()
    // ❌ La pantalla no puede leer ese valor ni ponerlo a 0: está encerrado dentro.
    Text("La pantalla no sabe cuánto vale el contador de arriba")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, preguntas 15 y 16)
//  R: Sin estado propio: pinta lo que recibe y avisa con una lambda; la pantalla decide.
//
//  ✏️ TODO C9.1 · El componente Interruptor
//  Completa Interruptor SIN estado propio:
//    - etiqueta: String
//    - encendido: Boolean                    (lo que hay que pintar)
//    - onCambio: (Boolean) -> Unit           (el evento)
//    - modifier: Modifier = Modifier
//  Dibuja una Row (con el modifier) con un Switch(checked = encendido,
//  onCheckedChange = onCambio) y el Text de la etiqueta.
//  👉 Commit: "C9.1 componente Interruptor"
// ─────────────────────────────────────────────────────────────────────────
@Composable
fun Interruptor(
    etiqueta: String,
) {
    Pendiente("C9.1")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 21)
//  R: Para que el componente cambie, se cambia el estado del que salen sus parámetros.
//
//  ✏️ TODO C9.2 · Usa el Interruptor dos veces
//  En la pantalla crea dos estados Boolean: `luces` y `musica`.
//  Usa Interruptor("Luces", ...) e Interruptor("Música", ...) con su estado.
//  Debajo, un Text: "🎉 ¡Fiesta!" solo si los dos están encendidos.
//  👉 Commit: "C9.2 usar Interruptor"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC9_2() {
    Pendiente("C9.2")
}

@Composable
fun PantallaC9() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 9 · Componente sin estado propio", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo A · Contador sin estado propio") { EjemploA() }
        Bloque("Ejemplo B · el problema del estado propio") { EjemploB() }
        Bloque("✏️ C9.2 · Usa tu Interruptor (C9.1)") { EjercicioC9_2() }
    }
}
