@file:OptIn(ExperimentalMaterial3Api::class)

package es.dam.navidad.nivel2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import es.dam.navidad.comun.Pendiente

/* ═══════════════════════════════════════════════════════════════════════
 *  🟡 NIVEL 2 · La lista de regalos con componentes propios   (temas 4 y 5)
 *  Antes: Calentamientos 5, 6, 7, 8 y 9 (y haber hecho el nivel 1).
 *
 *  Qué tiene que hacer la pantalla:
 *   - Mostrar los regalos con una tarjeta (componente propio TarjetaRegalo)
 *     que enseña el nombre, para quién, el precio y una "insignia" de prioridad.
 *   - Marcar un regalo como comprado (casilla) y borrarlo (botón).
 *   - Abajo, cuánto llevas gastado (solo los comprados).
 *
 *  👉 Haz los TODO EN ORDEN y un COMMIT al terminar cada uno ("N2.1 ...").
 * ═══════════════════════════════════════════════════════════════════════ */

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, preguntas 22 y 23)
//  P: ¿Qué es un enum class? ¿Qué ventaja tiene guardar propiedades dentro?
//  R: Un tipo con un conjunto cerrado de valores. Si cada valor lleva su texto
//     y su color, esos datos están en un solo sitio y no repartidos por las pantallas.
//
//  ✏️ TODO N2.1 · El enum Prioridad
//  Pon a cada valor su etiqueta y su color:
//    ALTA  → "Alta",  Color(0xFFC62828)
//    MEDIA → "Media", Color(0xFFF9A825)
//    BAJA  → "Baja",  Color(0xFF2E7D32)
//  👉 Commit: "N2.1 enum Prioridad"
// ─────────────────────────────────────────────────────────────────────────
enum class Prioridad(val etiqueta: String, val color: Color) {
    ALTA("?", Color.Gray),
    MEDIA("?", Color.Gray),
    BAJA("?", Color.Gray),
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 35)
//  R: Una data class guarda datos; con val es inmutable; Kotlin le genera equals, copy y toString.
//  (Ya está hecha. Fíjate en que todo es val: para cambiar algo habrá que usar copy.)
// ─────────────────────────────────────────────────────────────────────────
data class Regalo(
    val id: Int,
    val nombre: String,
    val para: String,
    val precio: Int,
    val prioridad: Prioridad,
    val comprado: Boolean = false,
)

val regalosDeEjemplo = listOf(
    Regalo(1, "Bufanda", "Abuela", 18, Prioridad.MEDIA),
    Regalo(2, "Auriculares", "Hermano", 45, Prioridad.ALTA),
    Regalo(3, "Libro de cocina", "Mamá", 25, Prioridad.ALTA),
    Regalo(4, "Calcetines locos", "Papá", 9, Prioridad.BAJA),
)

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 13)
//  R: Las propiedades son los parámetros de la función; los opcionales llevan valor por defecto.
//  📘 TEORÍA (examen T3-4-5, pregunta 14)
//  R: modifier: Modifier = Modifier se aplica al contenedor raíz para colocarlo desde fuera.
//
//  ✏️ TODO N2.2 · El componente BadgePrioridad
//  Dibuja un Text con la etiqueta de la prioridad, en blanco, con fondo de SU
//  color y esquinas redondeadas:
//    Modifier.background(prioridad.color, RoundedCornerShape(50)).padding(horizontal = 10.dp, vertical = 2.dp)
//  ¡Ojo! El `modifier` que recibe va PRIMERO en la cadena:  modifier.background(...)...
//  👉 Commit: "N2.2 BadgePrioridad"
// ─────────────────────────────────────────────────────────────────────────
@Composable
fun BadgePrioridad(prioridad: Prioridad, modifier: Modifier = Modifier) {
    Pendiente("N2.2")
}

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 16)
//  P: ¿Qué es un componente sin estado propio?
//  R: No guarda datos por su cuenta: dibuja lo que le pasan y AVISA con eventos.
//  📘 TEORÍA (examen T3-4-5, pregunta 15)
//  R: El evento es un parámetro lambda; el componente lo llama para avisar hacia fuera.
//  📘 TEORÍA (examen T3-4-5, pregunta 11)
//  R: Un buen componente: interfaz pública clara, valores por defecto sensatos,
//     sin efectos sorpresa, comunicación por eventos, aislado y portable.
//
//  ✏️ TODO N2.3 · El componente TarjetaRegalo (SIN estado propio)
//  1) Completa los parámetros:
//       regalo: Regalo
//       onCompradoCambia: (Boolean) -> Unit     ← avisa del nuevo valor de la casilla
//       onBorrar: () -> Unit                    ← avisa de que quieren borrarlo
//       modifier: Modifier = Modifier
//  2) Dibuja un Card(modifier) con una Row que tenga:
//       - Checkbox(checked = regalo.comprado, onCheckedChange = onCompradoCambia)
//       - una Column (Modifier.weight(1f)) con el nombre y "Para: X · Y €"
//         (si está comprado, el nombre tachado: textDecoration = TextDecoration.LineThrough)
//       - BadgePrioridad(regalo.prioridad)
//       - TextButton(onClick = onBorrar) { Text("Borrar") }
//  ❗ El componente NO cambia el regalo: solo avisa. (¡Recuerda el error 3 de la Parte B!)
//  👉 Commit: "N2.3 TarjetaRegalo"
// ─────────────────────────────────────────────────────────────────────────
@Composable
fun TarjetaRegalo(
    regalo: Regalo,
    // TODO N2.3: añade aquí los dos eventos y el modifier
) {
    Pendiente("N2.3 (${regalo.nombre})")
}

@Composable
fun PantallaNivel2() {
    // El estado de la pantalla: la lista de regalos (ya está hecho).
    var regalos by remember { mutableStateOf(regalosDeEjemplo) }

    Scaffold(topBar = { TopAppBar(title = { Text("🎁 Mis regalos") }) }) { padding ->
        Column(
            Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {

            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen T3-4-5, pregunta 36)
            //  P: Si el objeto es inmutable, ¿cómo se cambia uno de sus valores?
            //  R: No se modifica: se crea uno nuevo con copy, cambiando solo ese dato.
            //  📘 TEORÍA (examen T3-4-5, pregunta 21)
            //  R: Para que un componente cambie, se cambia el ESTADO del que salen sus parámetros.
            //
            //  ✏️ TODO N2.4 · Pintar las tarjetas y marcar como comprado
            //  Recorre `regalos` con forEach y pinta una TarjetaRegalo por regalo.
            //  En onCompradoCambia, sustituye en la lista el regalo por una copia:
            //     regalos = regalos.map { if (it.id == regalo.id) it.copy(comprado = nuevo) else it }
            //  (En onBorrar, de momento, deja la lambda vacía: { } → es el TODO N2.5)
            //  👉 Commit: "N2.4 tarjetas y comprado"
            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen UF1-UF2, pregunta 40)
            //  R: El evento actualiza el estado, y el estado redibuja la interfaz.
            //
            //  ✏️ TODO N2.5 · Borrar un regalo
            //  En onBorrar, quita el regalo de la lista con filter:
            //     regalos = regalos.filter { it.id != regalo.id }
            //  👉 Commit: "N2.5 borrar regalo"
            // ─────────────────────────────────────────────────────────────
            Pendiente("N2.4 y N2.5")

            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen T3-4-5, pregunta 31)
            //  R: En el estado se guarda lo que el usuario pone o elige; lo que se puede
            //     CALCULAR a partir de él no se guarda: se calcula.
            //
            //  ✏️ TODO N2.6 · Lo que llevas gastado
            //  Calcula (NO lo guardes en un estado) la suma de los precios de los
            //  regalos comprados:  regalos.filter { it.comprado }.sumOf { it.precio }
            //  y muéstralo: "Llevas gastado: X € de Y €" (Y = suma de todos).
            //  👉 Commit: "N2.6 total gastado"
            // ─────────────────────────────────────────────────────────────
            Pendiente("N2.6")
        }
    }
}
