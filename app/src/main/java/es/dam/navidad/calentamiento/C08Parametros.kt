package es.dam.navidad.calentamiento

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import es.dam.navidad.comun.Bloque
import es.dam.navidad.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 8 · Propiedades de un componente: valores por defecto y modifier
 *  Palabras que vas a usar: parámetro = valorPorDefecto, argumentos con nombre,
 *                           modifier: Modifier = Modifier
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 13)
 *  P: ¿Cómo se definen las propiedades de un componente y su valor por defecto?
 *  R: Las propiedades son los PARÁMETROS de la función @Composable. El valor por
 *     defecto es el del parámetro: si quien llama no lo indica, se usa ese.
 *
 *  📘 TEORÍA (examen T3-4-5, pregunta 14)
 *  P: ¿Por qué un componente debe aceptar modifier: Modifier = Modifier?
 *  R: Para que quien lo usa decida su posición, tamaño y márgenes DESDE FUERA.
 *     Se pone como primer parámetro opcional y se aplica al contenedor raíz.
 *     Sin él, el componente no se puede colocar ni dimensionar desde fuera.
 *
 *  📘 TEORÍA (examen T3-4-5, preguntas 26 y 27)
 *  R: Saludo() usa el valor por defecto; Saludo("Ana") lo sustituye.
 *     Un parámetro SIN valor por defecto es obligatorio; CON valor, opcional.
 */

// ── Ejemplo A (resuelto) · un parámetro con valor por defecto ────────────
@Composable
private fun Saludo(nombre: String = "invitado") {
    Text("Hola, $nombre")
}

@Composable
private fun EjemploA() {
    Saludo()          // "Hola, invitado" → usa el valor por defecto
    Saludo("Ana")     // "Hola, Ana"      → lo sustituye
}

// ── Ejemplo B (resuelto) · obligatorios, opcionales y argumentos con nombre ──
@Composable
private fun Etiqueta(texto: String, color: Color = Color.Black, tamano: Int = 14) {
    Text(texto, color = color, fontSize = tamano.sp)
}

@Composable
private fun EjemploB() {
    Etiqueta("Hola")                              // negro, 14
    Etiqueta("Aviso", color = Color.Red)          // rojo, 14
    Etiqueta("Grande", tamano = 24)               // negro, 24 (me salto color gracias al NOMBRE)
}

// ── Ejemplo C (resuelto) · el parámetro modifier ─────────────────────────
@Composable
private fun Marco(texto: String, modifier: Modifier = Modifier) {
    // modifier se aplica al contenedor RAÍZ del componente (aquí, el Box)
    Box(modifier.border(2.dp, Color(0xFFC62828)).padding(8.dp)) { Text(texto) }
}

@Composable
private fun EjemploC() {
    Marco("Sin modifier")                                  // como lo dejó quien lo programó
    Marco("Ancho completo", Modifier.fillMaxWidth())       // lo decido YO desde fuera
    Marco("Con margen", Modifier.padding(start = 32.dp))
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 13)
//  R: Las propiedades son los parámetros; el valor por defecto se usa si no se indica.
//  📘 TEORÍA (examen T3-4-5, pregunta 14)
//  R: modifier: Modifier = Modifier, primer parámetro opcional, aplicado al contenedor raíz.
//
//  ✏️ TODO C8.1 · Tu componente Adorno
//  Completa el componente Adorno de abajo para que tenga estas propiedades:
//    - emoji: String                (OBLIGATORIA)
//    - texto: String = "Adorno"     (opcional)
//    - tamano: Int = 32             (opcional, tamaño del emoji en sp)
//    - modifier: Modifier = Modifier
//  y dibuje una Row (con el modifier) con el emoji (fontSize = tamano.sp) y el texto.
//  👉 Commit: "C8.1 componente Adorno"
// ─────────────────────────────────────────────────────────────────────────
@Composable
fun Adorno(
    emoji: String,
) {
    Pendiente("C8.1")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 27)
//  R: Los parámetros con valor por defecto se pueden omitir o cambiar por su nombre.
//
//  ✏️ TODO C8.2 · Usa tu Adorno de tres formas
//    1) Solo con el emoji "🔔"
//    2) Con emoji "⭐" y texto "Estrella"
//    3) Con emoji "🎅", tamano = 48 y un Modifier.padding(start = 24.dp)
//       (sin pasar el texto: usa argumentos con nombre)
//  👉 Commit: "C8.2 usar Adorno"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC8_2() {
    Pendiente("C8.2")
}

@Composable
fun PantallaC8() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 8 · Valores por defecto y modifier", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo A · valor por defecto") { EjemploA() }
        Bloque("Ejemplo B · obligatorios y opcionales") { EjemploB() }
        Bloque("Ejemplo C · el parámetro modifier") { EjemploC() }
        Bloque("✏️ C8.2 · Usa tu Adorno (C8.1)") { EjercicioC8_2() }
    }
}
