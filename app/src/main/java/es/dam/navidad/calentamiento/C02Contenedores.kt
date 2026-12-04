package es.dam.navidad.calentamiento

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import es.dam.navidad.comun.Bloque
import es.dam.navidad.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  CALENTAMIENTO 2 · Contenedores: Column, Row y Box
 *  Palabras que vas a usar: Column, Row, Box, Arrangement, Alignment, Modifier.align
 * ═══════════════════════════════════════════════════════════════════════
 *
 *  📘 TEORÍA (examen UF1-UF2, pregunta 38)
 *  P: ¿Qué permite un layout (contenedor de disposición)? ¿Qué hacen Column y Row?
 *  R: Un layout permite adaptar la distribución de los componentes en la pantalla.
 *     Column apila los elementos uno debajo de otro (vertical);
 *     Row los coloca uno al lado de otro (horizontal).
 *
 *  📘 TEORÍA (examen UF1-UF2, pregunta 39)
 *  P: ¿Qué hace el contenedor Box?
 *  R: Es el contenedor de superposición: apila los elementos uno SOBRE otro
 *     (el último tapa a los anteriores).
 *
 *  📘 TEORÍA (examen UF1-UF2, pregunta 30)
 *  P: ¿Qué son los contenedores?
 *  R: Composables que no se ven por sí mismos (no pintan nada) pero organizan a otros.
 */

// ── Ejemplo A (resuelto) · Column ───────────────────────────────────────
@Composable
private fun EjemploA() {
    // verticalArrangement = Arrangement.spacedBy(4.dp) → 4 dp de hueco entre hijos
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text("1. Comprar el árbol")
        Text("2. Poner las luces")
        Text("3. Colocar la estrella")
    }
}

// ── Ejemplo B (resuelto) · Row ──────────────────────────────────────────
@Composable
private fun EjemploB() {
    // verticalAlignment centra los hijos en vertical dentro de la fila
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("🦌", fontSize = 32.sp)
        Text("Rodolfo")
        Text("🔴")
    }
}

// ── Ejemplo C (resuelto) · Box ──────────────────────────────────────────
@Composable
private fun EjemploC() {
    // Dentro de un Box, cada hijo se coloca con Modifier.align(...)
    Box(
        Modifier
            .size(120.dp)
            .background(Color(0xFF1B5E20)),
    ) {
        Text("⭐", fontSize = 28.sp, modifier = Modifier.align(Alignment.TopCenter))
        Text("Árbol", color = Color.White, modifier = Modifier.align(Alignment.Center))
    }
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen UF1-UF2, pregunta 38)
//  R: Row coloca los elementos uno al lado de otro, en horizontal.
//
//  ✏️ TODO C2.1 · La fila de adornos
//  Haz una Row con tres Text: "🎄", "🎁" y "⭐", con fontSize = 32.sp
//  y 16 dp de separación entre ellos (Arrangement.spacedBy).
//  👉 Commit: "C2.1 fila de adornos"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC2_1() {
    Pendiente("C2.1")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen UF1-UF2, pregunta 39)
//  R: Box es el contenedor de superposición: un elemento encima de otro.
//
//  ✏️ TODO C2.2 · El regalo con aviso
//  Haz un Box de 100 x 100 dp con fondo rojo (Color(0xFFC62828)) que tenga:
//    - en el CENTRO el texto "🎁" con fontSize = 40.sp
//    - en la esquina SUPERIOR DERECHA el texto "3" en blanco (es el número de regalos)
//  Pista: Modifier.align(Alignment.Center) y Modifier.align(Alignment.TopEnd)
//  👉 Commit: "C2.2 regalo con aviso"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC2_2() {
    Pendiente("C2.2")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen UF1-UF2, pregunta 38)
//  R: Column apila en vertical; Row coloca en horizontal. Se pueden meter uno dentro de otro.
//
//  ✏️ TODO C2.3 · La tarjeta de felicitación
//  Combina contenedores: una Column con
//    - un Text "Felices fiestas" (style = MaterialTheme.typography.titleLarge)
//    - una Row con dos Text: "De: Ana" y "Para: Luis", separados 24 dp
//  👉 Commit: "C2.3 tarjeta de felicitación"
// ─────────────────────────────────────────────────────────────────────────
@Composable
private fun EjercicioC2_3() {
    Pendiente("C2.3")
}

@Composable
fun PantallaC2() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Calentamiento 2 · Column, Row y Box", style = MaterialTheme.typography.headlineSmall)
        Bloque("Ejemplo A · Column") { EjemploA() }
        Bloque("Ejemplo B · Row") { EjemploB() }
        Bloque("Ejemplo C · Box") { EjemploC() }
        Bloque("✏️ C2.1 · La fila de adornos") { EjercicioC2_1() }
        Bloque("✏️ C2.2 · El regalo con aviso") { EjercicioC2_2() }
        Bloque("✏️ C2.3 · La tarjeta de felicitación") { EjercicioC2_3() }
    }
}
