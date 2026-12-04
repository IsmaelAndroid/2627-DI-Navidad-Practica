package es.dam.navidad.calentamiento

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.dam.navidad.comun.Bloque
import es.dam.navidad.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 1 · El estado: remember y mutableStateOf
 *  Palabras que vas a usar: var, by, remember, mutableStateOf
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 5) · ya la sabes, ahora úsala
 *  P: ¿Para qué sirven remember y mutableStateOf en Jetpack Compose?
 *  R: mutableStateOf crea un ESTADO OBSERVABLE: cuando cambia su valor,
 *     Compose recompone (vuelve a dibujar) la parte que lo usa.
 *     remember hace que ese estado se CONSERVE entre recomposiciones;
 *     sin él, el valor volvería a su valor inicial en cada redibujado.
 *
 *  📘 TEORÍA (examen UF1-UF2, pregunta 40)
 *  P: Cuando el usuario hace una acción, ¿qué ocurre hasta que la interfaz cambia?
 *  R: El evento actualiza el estado, y el estado redibuja la interfaz.
 */

// ── Ejemplo A (resuelto) ─────────────────────────────────────────────────
// Un contador que SÍ funciona.
@Composable
private fun EjemploA() {
    // var      → la variable puede cambiar
    // by       → "delegado": escribimos pulsaciones en vez de pulsaciones.value
    // remember → guarda el valor entre redibujados
    // mutableStateOf(0) → estado observable con valor inicial 0
    var pulsaciones by remember { mutableStateOf(0) }

    // EVENTO (onClick) → cambia el ESTADO (pulsaciones++) → Compose REDIBUJA el Text
    Button(onClick = { pulsaciones++ }) {
        Text("🎅 He pulsado $pulsaciones veces")
    }
}

// ── Ejemplo B (resuelto) ─────────────────────────────────────────────────
// El mismo contador SIN remember: no funciona. Pruébalo.
@Composable
private fun EjemploB() {
    // Cada vez que Compose redibuja, esta línea se vuelve a ejecutar y la
    // variable vuelve a valer 0. El número nunca sube.
    var pulsaciones by mutableStateOf(0)
    Button(onClick = { pulsaciones++ }) {
        Text("❌ Sin remember: $pulsaciones")
    }
}

// ── Ejemplo C (resuelto) ─────────────────────────────────────────────────
// El estado no tiene por qué ser un número: también puede ser un texto o un Boolean.
@Composable
private fun EjemploC() {
    var nieva by remember { mutableStateOf(false) }   // Boolean
    Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
        Switch(checked = nieva, onCheckedChange = { nieva = it })
        Spacer(Modifier.width(8.dp))
        Text(if (nieva) "❄️ Está nevando" else "☀️ Hace sol")
    }
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 5)
//  R: mutableStateOf crea un estado observable y remember lo conserva entre redibujados.
//
//  ✏️ TODO C1.1 · Contador de turrones
//  Crea un estado `turrones` que empiece en 3 y dos botones:
//    - "+" que suma 1
//    - "−" que resta 1, pero NUNCA baja de 0 (usa un if dentro del onClick)
//  Debajo, un Text: "Quedan X turrones".
//  👉 Commit: "C1.1 contador de turrones"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC1_1() {
    Pendiente("C1.1")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen UF1-UF2, pregunta 40)
//  R: El evento actualiza el estado, y el estado redibuja la interfaz.
//
//  ✏️ TODO C1.2 · Las luces del árbol
//  Crea un estado Boolean `encendidas` (empieza en false) y UN botón:
//    - si están apagadas, el botón dice "Encender luces" y el texto de abajo "🌲 Árbol apagado"
//    - si están encendidas, el botón dice "Apagar luces" y el texto "🎄✨ Árbol encendido"
//  Al pulsar, el estado cambia a su contrario:  encendidas = !encendidas
//  👉 Commit: "C1.2 luces del árbol"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC1_2() {
    Pendiente("C1.2")
}

@Composable
fun PantallaC1() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 1 · remember y mutableStateOf", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo A · contador que funciona") { EjemploA() }
        Bloque("Ejemplo B · sin remember no funciona") { EjemploB() }
        Bloque("Ejemplo C · estado Boolean") { EjemploC() }
        Bloque("✏️ C1.1 · Contador de turrones") { EjercicioC1_1() }
        Bloque("✏️ C1.2 · Las luces del árbol") { EjercicioC1_2() }
    }
}
