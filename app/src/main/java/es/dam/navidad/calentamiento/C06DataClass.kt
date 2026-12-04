package es.dam.navidad.calentamiento

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.dam.navidad.comun.Bloque
import es.dam.navidad.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 6 · Clases, data class, val, copy y ==
 *  Palabras que vas a usar: class, data class, val, var, copy, ==, toString
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen UF1-UF2, preguntas 27 y 28)
 *  P: ¿Qué representa una clase? ¿Cómo se instancia en Kotlin?
 *  R: Una clase representa un conjunto de objetos con la misma estructura
 *     (atributos) y comportamiento (métodos). Se instancia con el nombre de la
 *     clase y paréntesis, SIN la palabra new:  Regalo("Bici", 120)
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 35)
 *  P: ¿Qué es una data class? ¿Qué es un objeto inmutable?
 *  R: Una data class guarda datos y Kotlin le genera equals (comparar por
 *     contenido), copy (copiar cambiando algún campo) y toString (mostrarla).
 *     Un objeto INMUTABLE no se puede modificar: sus propiedades son val.
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 36)
 *  P: Si el objeto es inmutable, ¿cómo se cambia uno de sus valores?
 *  R: No se modifica: se crea uno NUEVO con copy, cambiando solo ese dato.
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 38)
 *  P: ¿Qué ventaja tiene para Compose que el estado sea una data class?
 *  R: equals compara por contenido: si el objeto nuevo es igual al anterior,
 *     Compose no repinta y se evitan redibujados innecesarios.
 */

// Las clases de este calentamiento
data class Regalo(val nombre: String, val precio: Int)          // data class con val → inmutable
class RegaloNormal(val nombre: String, val precio: Int)          // clase normal (sin "data")

// ── Ejemplo A (resuelto) · instanciar y toString ─────────────────────────
@Composable
private fun EjemploA() {
    val bici = Regalo("Bici", 120)              // ← SIN new
    val biciNormal = RegaloNormal("Bici", 120)
    Text("data class:   $bici")                 // Regalo(nombre=Bici, precio=120)
    Text("clase normal: $biciNormal")           // es.dam...RegaloNormal@1a2b3c (no se entiende)
}

// ── Ejemplo B (resuelto) · copy no cambia el original ────────────────────
@Composable
private fun EjemploB() {
    val libro = Regalo("Libro", 20)
    val libroRebajado = libro.copy(precio = 15)  // NUEVO objeto; `libro` sigue igual
    // libro.precio = 15   ← ❌ no compila: precio es val
    Text("Original: $libro")
    Text("Copia:    $libroRebajado")
}

// ── Ejemplo C (resuelto) · == compara por contenido ──────────────────────
@Composable
private fun EjemploC() {
    val a = Regalo("Puzle", 25)
    val b = Regalo("Puzle", 25)
    val c = RegaloNormal("Puzle", 25)
    val d = RegaloNormal("Puzle", 25)
    Text("data class   a == b → ${a == b}")     // true: mismo contenido
    Text("clase normal c == d → ${c == d}")     // false: son objetos distintos
}

// ── Ejemplo D (resuelto) · una data class como ESTADO ────────────────────
@Composable
private fun EjemploD() {
    var regalo by remember { mutableStateOf(Regalo("Patines", 60)) }
    // Para "cambiar" el estado se asigna un objeto NUEVO hecho con copy
    Button(onClick = { regalo = regalo.copy(precio = regalo.precio + 5) }) { Text("Subir 5 €") }
    Text("$regalo")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 36)
//  R: No se modifica el objeto: se crea uno nuevo con copy cambiando solo ese dato.
//
//  ✏️ TODO C6.1 · Rebajas de enero
//  Crea  val consola = Regalo("Consola", 300)  y, con copy, otro objeto
//  `consolaRebajada` con precio 250. Muestra los dos con un Text cada uno.
//  👉 Commit: "C6.1 copy de la consola"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC6_1() {
    Pendiente("C6.1")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 35)
//  R: Kotlin le genera a la data class equals (comparar por contenido), copy y toString.
//
//  ✏️ TODO C6.2 · ¿Es el mismo regalo?
//  Crea dos Regalo con el mismo nombre y precio y muestra con un Text el resultado
//  de compararlos con ==. Luego crea un tercero con copy cambiando el nombre y
//  muestra la comparación del primero con el tercero.
//  Escribe en un comentario por qué sale true y false.
//  👉 Commit: "C6.2 comparar regalos"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC6_2() {
    Pendiente("C6.2")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 38)
//  R: Con una data class como estado, cada cambio es un objeto nuevo y Compose compara con equals.
//
//  ✏️ TODO C6.3 · El estado es un Regalo
//  Copia la idea del Ejemplo D: estado `regalo` = Regalo("Muñeco de nieve", 30)
//  y un botón "Cambiar nombre" que, con copy, ponga el nombre "Reno".
//  Muestra el regalo debajo.
//  👉 Commit: "C6.3 data class como estado"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC6_3() {
    Pendiente("C6.3")
}

@Composable
fun PantallaC6() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 6 · data class, copy y ==", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo A · instanciar y toString") { EjemploA() }
        Bloque("Ejemplo B · copy") { EjemploB() }
        Bloque("Ejemplo C · == por contenido") { EjemploC() }
        Bloque("Ejemplo D · data class como estado") { EjemploD() }
        Bloque("✏️ C6.1 · Rebajas de enero") { EjercicioC6_1() }
        Bloque("✏️ C6.2 · ¿Es el mismo regalo?") { EjercicioC6_2() }
        Bloque("✏️ C6.3 · El estado es un Regalo") { EjercicioC6_3() }
    }
}
