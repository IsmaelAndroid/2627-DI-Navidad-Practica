package es.dam.navidad.calentamiento

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.dam.navidad.comun.Bloque
import es.dam.navidad.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 10 · Sobrevivir al giro: rememberSaveable y Saver
 *  Palabras que vas a usar: rememberSaveable, Saver, listSaver, save, restore, stateSaver
 *  ⚠️ Para probarlo, GIRA EL MÓVIL (o el emulador) después de cambiar los valores.
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 30)
 *  P: Diferencia entre remember y rememberSaveable al girar el móvil.
 *  R: remember conserva el valor mientras dura la composición: al girar, Android
 *     destruye y vuelve a crear la actividad y el valor SE PIERDE.
 *     rememberSaveable lo guarda en el BUNDLE y SOBREVIVE al giro.
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 31)
 *  P: ¿Qué es el Bundle? ¿Qué se guarda en él y qué no?
 *  R: Donde Android guarda el estado de la interfaz al destruir la actividad.
 *     Es pequeño. SÍ: lo que el usuario ha puesto o elegido (texto, filtro…).
 *     NO: lo que se puede volver a pedir (listados del servidor, imágenes…).
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 32)
 *  P: ¿Qué es un Saver y cuándo hace falta?
 *  R: rememberSaveable solo sabe guardar datos sencillos (números, texto).
 *     Para un tipo NUESTRO hay que explicarle cómo: el Saver lo convierte en
 *     datos sencillos (guardar) y lo vuelve a construir (recuperar).
 */

// ── Ejemplo A (resuelto) · remember frente a rememberSaveable ────────────
@Composable
private fun EjemploA() {
    var sePierde by remember { mutableStateOf(0) }
    var sobrevive by rememberSaveable { mutableStateOf(0) }
    Button(onClick = { sePierde++; sobrevive++ }) { Text("Sumar a los dos") }
    Text("remember: $sePierde   ← vuelve a 0 al girar")
    Text("rememberSaveable: $sobrevive   ← sobrevive al giro")
}

// ── Ejemplo B (resuelto) · un Saver para una data class ──────────────────
data class Postal(val para: String, val texto: String)

// listSaver: save convierte la Postal en una LISTA de datos sencillos;
// restore la vuelve a construir LEYENDO EN EL MISMO ORDEN.
val PostalSaver: Saver<Postal, Any> = listSaver(
    save = { listOf(it.para, it.texto) },
    restore = { Postal(para = it[0] as String, texto = it[1] as String) },
)

@Composable
private fun EjemploB() {
    var postal by rememberSaveable(stateSaver = PostalSaver) { mutableStateOf(Postal("", "")) }
    OutlinedTextField(postal.para, { postal = postal.copy(para = it) }, label = { Text("Para") })
    OutlinedTextField(postal.texto, { postal = postal.copy(texto = it) }, label = { Text("Texto") })
    Text("$postal  ← gira el móvil: no se pierde")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 30)
//  R: rememberSaveable guarda el valor en el Bundle y sobrevive al giro.
//
//  ✏️ TODO C10.1 · Arregla el formulario que se borra
//  Este campo pierde lo escrito al girar el móvil. Cambia UNA palabra para
//  que sobreviva al giro. Escribe en un comentario por qué funciona.
//  👉 Commit: "C10.1 campo que sobrevive al giro"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC10_1() {
    var nombre by remember { mutableStateOf("") }
    OutlinedTextField(nombre, { nombre = it }, label = { Text("Tu nombre (gira el móvil)") })
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 32)
//  R: Un Saver guarda nuestro objeto como datos sencillos y lo vuelve a construir.
//
//  ✏️ TODO C10.2 · Un Saver para la carta a los Reyes
//  1) Completa CartaSaver con listSaver: guarda nino (String), edad (Int) y
//     buenoEsteAno (Boolean), y en restore reconstruye la Carta en el MISMO orden.
//  2) En EjercicioC10_2, cambia remember por rememberSaveable(stateSaver = CartaSaver).
//  Comprueba girando el móvil que no se pierde nada.
//  👉 Commit: "C10.2 Saver de la carta"
// ─────────────────────────────────────────────────────────────────────────
data class Carta(val nino: String = "", val edad: Int = 8, val buenoEsteAno: Boolean = true)

val CartaSaver: Saver<Carta, Any> = listSaver(
    save = { listOf<Any>() },     // TODO C10.2: guarda los tres campos
    restore = { Carta() },        // TODO C10.2: reconstruye la Carta con it[0], it[1], it[2]
)

@Composable
private fun EjercicioC10_2() {
    var carta by remember { mutableStateOf(Carta()) }
    OutlinedTextField(carta.nino, { carta = carta.copy(nino = it) }, label = { Text("Niño o niña") })
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = { carta = carta.copy(edad = carta.edad + 1) }) { Text("Edad +1") }
        Button(onClick = { carta = carta.copy(buenoEsteAno = !carta.buenoEsteAno) }) { Text("¿Bueno?") }
    }
    Text("$carta")
}

@Composable
fun PantallaC10() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 10 · rememberSaveable y Saver", style = MaterialTheme.typography.headlineSmall)
        Text("Cambia los valores y gira el móvil.")
        Bloque("Ejemplo A · remember frente a rememberSaveable") { EjemploA() }
        Bloque("Ejemplo B · Saver de una data class") { EjemploB() }
        Bloque("✏️ C10.1 · El formulario que se borra") { EjercicioC10_1() }
        Bloque("✏️ C10.2 · Saver de la carta") { EjercicioC10_2() }
    }
}
