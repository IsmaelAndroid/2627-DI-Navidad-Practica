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
 *  CALENTAMIENTO 4 · Casillas (Checkbox) y selección única (RadioButton)
 *  Palabras que vas a usar: Checkbox, checked, onCheckedChange,
 *                           RadioButton, selected, onClick, listOf, forEach
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen UF1-UF2, pregunta 35)
 *  P: ¿Cómo se comportan las casillas (Checkbox) entre sí? ¿Qué se usa cuando
 *     se necesita exclusividad?
 *  R: Son INDEPENDIENTES: marcar una no afecta a las demás.
 *     Para exclusividad se usa RadioButton: solo se puede escoger una opción.
 *
 *  📘 TEORÍA (examen UF1-UF2, pregunta 36)
 *  P: En una selección única con botones, ¿con qué compara su opción cada botón?
 *  R: Todos los botones comparan su opción con LA MISMA VARIABLE.
 */

// ── Ejemplo A (resuelto) · dos casillas independientes ───────────────────
@Composable
private fun EjemploA() {
    // Una variable POR casilla: por eso son independientes
    var conLazo by remember { mutableStateOf(false) }
    var conTarjeta by remember { mutableStateOf(true) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = conLazo, onCheckedChange = { conLazo = it })
        Text("Con lazo")
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = conTarjeta, onCheckedChange = { conTarjeta = it })
        Text("Con tarjeta")
    }
}

// ── Ejemplo B (resuelto) · selección única con RadioButton ───────────────
@Composable
private fun EjemploB() {
    val opciones = listOf("Pequeño", "Mediano", "Grande")
    // UNA SOLA variable para todo el grupo
    var elegido by remember { mutableStateOf("Mediano") }
    opciones.forEach { opcion ->
        Row(verticalAlignment = Alignment.CenterVertically) {
            // cada botón compara SU opción con LA MISMA variable
            RadioButton(selected = elegido == opcion, onClick = { elegido = opcion })
            Text(opcion)
        }
    }
    Text("Tamaño del regalo: $elegido")
}

// ── Ejemplo C (resuelto) · el fallo típico ───────────────────────────────
@Composable
private fun EjemploC() {
    var elegido by remember { mutableStateOf("Mediano") }
    listOf("Pequeño", "Mediano", "Grande").forEach { opcion ->
        Row(verticalAlignment = Alignment.CenterVertically) {
            // ❌ Compara con un texto FIJO en vez de con `opcion`: las tres filas
            //    calculan lo mismo y nunca se marca bien. (¡Es el error 5 de la Parte B!)
            RadioButton(selected = elegido == "Mediano", onClick = { elegido = opcion })
            Text(opcion)
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen UF1-UF2, pregunta 35)
//  R: Las casillas son independientes: cada una tiene su propia variable.
//
//  ✏️ TODO C4.1 · ¿Qué llevas a la cena?
//  Tres Checkbox con su texto: "Turrón", "Polvorones" y "Mazapán".
//  Cada uno con SU estado Boolean. Debajo, un Text que diga cuántos llevas:
//  "Llevas X dulces"  (pista: listOf(a, b, c).count { it })
//  👉 Commit: "C4.1 dulces de la cena"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC4_1() {
    Pendiente("C4.1")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen UF1-UF2, pregunta 36)
//  R: Todos los botones del grupo comparan su opción con la misma variable.
//
//  ✏️ TODO C4.2 · ¿Dónde cenas en Nochebuena?
//  Un grupo de RadioButton con las opciones "Casa de los abuelos", "Mi casa"
//  y "Restaurante". Al principio no hay ninguna elegida (usa un String vacío "").
//  Debajo: "Cenas en: X", o "Elige un sitio" si todavía no hay ninguno.
//  👉 Commit: "C4.2 sitio de la cena"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC4_2() {
    Pendiente("C4.2")
}

@Composable
fun PantallaC4() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 4 · Checkbox y RadioButton", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo A · casillas independientes") { EjemploA() }
        Bloque("Ejemplo B · selección única") { EjemploB() }
        Bloque("Ejemplo C · el fallo típico") { EjemploC() }
        Bloque("✏️ C4.1 · Dulces de la cena") { EjercicioC4_1() }
        Bloque("✏️ C4.2 · Sitio de la cena") { EjercicioC4_2() }
    }
}
