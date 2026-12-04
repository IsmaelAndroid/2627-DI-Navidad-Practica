package es.dam.navidad.calentamiento

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.dam.navidad.comun.Bloque
import es.dam.navidad.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 3 · Campos de texto: value y onValueChange
 *  Palabras que vas a usar: OutlinedTextField, value, onValueChange, label,
 *                           enabled, isBlank / isNotBlank, length
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen UF1-UF2, pregunta 34)
 *  P: Un campo de texto, a diferencia de un botón, ¿qué necesita?
 *     ¿Qué hacen los parámetros value y onValueChange?
 *  R: Necesita ESTADO: un botón es autónomo, pero un campo de texto guarda
 *     información que la app debe leer después.
 *     value MUESTRA el estado y onValueChange lo ACTUALIZA.
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 34)
 *  P: Pasos para asociar una acción a un evento. ¿Quién repinta?
 *  R: Detectar (onValueChange) → interpretar (llega el texto en la lambda) →
 *     VALIDAR (rechazar lo imposible) → cambiar el estado → recomponer.
 *     La acción no repinta: solo cambia el estado. Repinta Compose.
 */

// ── Ejemplo A (resuelto) · el campo "eco" ────────────────────────────────
@Composable
private fun EjemploA() {
    var texto by remember { mutableStateOf("") }   // 1) el estado
    OutlinedTextField(
        value = texto,                    // 2) value MUESTRA el estado
        onValueChange = { texto = it },   // 3) onValueChange lo ACTUALIZA (it = lo que hay escrito)
        label = { Text("Escribe tu deseo") },
    )
    Text("Has escrito: $texto")           // 4) cualquier otro sitio puede leer el estado
}

// ── Ejemplo B (resuelto) · ¿qué pasa si olvidas onValueChange? ───────────
@Composable
private fun EjemploB() {
    // El campo muestra siempre "" porque nadie cambia el estado:
    // escribes y no aparece nada. Pruébalo en la app.
    val texto = ""
    OutlinedTextField(value = texto, onValueChange = { }, label = { Text("❌ No escribe") })
}

// ── Ejemplo C (resuelto) · validar al escribir ───────────────────────────
@Composable
private fun EjemploC() {
    var edad by remember { mutableStateOf("") }
    OutlinedTextField(
        value = edad,
        // VALIDAR: solo aceptamos dígitos y como mucho 3 cifras; lo demás se ignora
        onValueChange = { nuevo -> if (nuevo.all { it.isDigit() } && nuevo.length <= 3) edad = nuevo },
        label = { Text("Edad (solo números)") },
    )
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen UF1-UF2, pregunta 34)
//  R: value muestra el estado y onValueChange lo actualiza.
//
//  ✏️ TODO C3.1 · ¿Cuántas letras tiene tu nombre?
//  Crea un estado `nombre` (String vacío), un OutlinedTextField con label "Tu nombre"
//  y debajo un Text: "Tu nombre tiene X letras"  (pista: nombre.length)
//  👉 Commit: "C3.1 contar letras"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC3_1() {
    Pendiente("C3.1")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 34)
//  R: … → VALIDAR: se comprueba que el dato sea correcto y se rechaza lo imposible → …
//
//  ✏️ TODO C3.2 · La carta a los Reyes
//  Crea un estado `deseo` y un OutlinedTextField con label "¿Qué pides?".
//  Debajo, un Button "Enviar carta" que solo esté activo si se ha escrito algo
//  (enabled = deseo.isNotBlank()). Al pulsarlo, guarda el deseo en otro estado
//  `enviado` y vacía el campo. Muestra: "📮 Carta enviada: <enviado>" si no está vacío.
//  👉 Commit: "C3.2 carta a los Reyes"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC3_2() {
    Pendiente("C3.2")
}

@Composable
fun PantallaC3() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 3 · Campos de texto", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo A · el campo eco") { EjemploA() }
        Bloque("Ejemplo B · sin onValueChange no escribe") { EjemploB() }
        Bloque("Ejemplo C · validar al escribir") { EjemploC() }
        Bloque("✏️ C3.1 · Contar letras") { EjercicioC3_1() }
        Bloque("✏️ C3.2 · La carta a los Reyes") { EjercicioC3_2() }
    }
}
