package es.dam.navidad.calentamiento

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import es.dam.navidad.comun.Bloque
import es.dam.navidad.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 7 · enum class (con y sin propiedades)
 *  Palabras que vas a usar: enum class, entries, name, when
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 22)
 *  P: ¿Qué es un enum class en Kotlin?
 *  R: Un tipo que solo puede tomar un conjunto CERRADO de valores fijados de
 *     antemano. Sirve para opciones concretas (días, estados de un pedido…).
 *       enum class Semaforo { ROJO, AMBAR, VERDE }
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 23)
 *  P: ¿Qué ventaja tiene guardar propiedades (texto, color) dentro del enum?
 *  R: Cada valor lleva sus propiedades consigo, así que esos datos están en un
 *     solo sitio y no repartidos por las pantallas. Para cambiar un color
 *     basta con tocar una línea.
 */

// ── Ejemplo A (resuelto) · enum sin propiedades + when ───────────────────
enum class Dia { NOCHEBUENA, NAVIDAD, NOCHEVIEJA, REYES }

@Composable
private fun EjemploA() {
    var dia by remember { mutableStateOf(Dia.NAVIDAD) }
    // when: una rama por cada valor del enum
    val plan = when (dia) {
        Dia.NOCHEBUENA -> "Cena en familia"
        Dia.NAVIDAD -> "Abrir regalos"
        Dia.NOCHEVIEJA -> "Las uvas"
        Dia.REYES -> "Roscón"
    }
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        // entries = lista con todos los valores del enum
        Dia.entries.forEach { d -> TextButton(onClick = { dia = d }) { Text(d.name.take(4)) } }
    }
    Text("${dia.name}: $plan")
}

// ── Ejemplo B (resuelto) · enum CON propiedades ──────────────────────────
// Cada valor lleva su texto y su color: ya no hace falta un when en cada pantalla.
enum class Tiempo(val emoji: String, val color: Color) {
    SOL("☀️", Color(0xFFFFB300)),
    LLUVIA("🌧️", Color(0xFF1E88E5)),
    NIEVE("❄️", Color(0xFF90CAF9)),
}

@Composable
private fun EjemploB() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Tiempo.entries.forEach { t ->
            Text(
                "${t.emoji} ${t.name}",
                modifier = Modifier.background(t.color, RoundedCornerShape(8.dp)).padding(8.dp),
            )
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 23)
//  R: Cada valor del enum lleva sus propiedades consigo: los datos están en un solo sitio.
//
//  ✏️ TODO C7.1 · La prioridad de un regalo
//  Completa el enum Prioridad de abajo: cada valor necesita su etiqueta y su color.
//    ALTA  → "Imprescindible", Color(0xFFC62828)
//    MEDIA → "Me haría ilusión", Color(0xFFF9A825)
//    BAJA  → "Si sobra dinero", Color(0xFF2E7D32)
//  👉 Commit: "C7.1 enum Prioridad"
// ─────────────────────────────────────────────────────────────────────────
enum class PrioridadC7(val etiqueta: String, val color: Color) {
    ALTA("?", Color.Gray),
    MEDIA("?", Color.Gray),
    BAJA("?", Color.Gray),
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 22)
//  R: Un enum solo puede tomar un conjunto cerrado de valores; entries los da todos.
//
//  ✏️ TODO C7.2 · Pinta todas las prioridades
//  Recorre PrioridadC7.entries y, por cada una, pinta un Text con su etiqueta,
//  en blanco, con fondo de SU color (copia la idea del Ejemplo B).
//  👉 Commit: "C7.2 pintar prioridades"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC7_2() {
    Pendiente("C7.2")
}

@Composable
fun PantallaC7() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 7 · enum class", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo A · enum sin propiedades + when") { EjemploA() }
        Bloque("Ejemplo B · enum con propiedades") { EjemploB() }
        Bloque("✏️ C7.2 · Pinta todas las prioridades (usa tu enum de C7.1)") { EjercicioC7_2() }
    }
}
