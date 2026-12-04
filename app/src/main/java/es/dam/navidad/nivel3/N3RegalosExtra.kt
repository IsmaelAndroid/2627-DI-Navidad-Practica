@file:OptIn(ExperimentalMaterial3Api::class)

package es.dam.navidad.nivel3

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import es.dam.navidad.comun.Pendiente
import es.dam.navidad.nivel2.Prioridad
import es.dam.navidad.nivel2.Regalo
import es.dam.navidad.nivel2.TarjetaRegalo
import es.dam.navidad.nivel2.regalosDeEjemplo

/* ═══════════════════════════════════════════════════════════════════════
 *  🔴 NIVEL 3 · EXTRA · Añadir regalos, filtrar y confirmar   (temas 2, 4 y 5)
 *  Antes: el nivel 2 terminado (aquí se reutiliza TarjetaRegalo) y el Calentamiento 10.
 *
 *  Qué tiene que hacer la pantalla:
 *   - Un formulario (nombre, para quién, precio y prioridad) que NO se pierde
 *     al girar el móvil, con el precio marcado en rojo si no es un número.
 *   - Un filtro Todos / Pendientes / Comprados.
 *   - Antes de borrar un regalo, una ventana que pregunte "¿Seguro?".
 *   - Un aviso si te pasas del presupuesto.
 *
 *  👉 Un COMMIT al terminar cada TODO ("N3.1 ...").
 * ═══════════════════════════════════════════════════════════════════════ */

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen T3-4-5, pregunta 37)
//  P: ¿Por qué es útil tener toda la configuración en un único objeto?
//  R: Quien la recibe tiene todo el estado en un solo objeto, sin dudas sobre
//     qué ha cambiado, y ese objeto se puede guardar de una vez con un Saver.
//  📘 TEORÍA (examen T3-4-5, pregunta 32)
//  R: El Saver convierte nuestro objeto en datos sencillos (save) y lo
//     reconstruye (restore). Un enum se guarda por su `name` y se recupera
//     con Prioridad.valueOf(...).
//
//  ✏️ TODO N3.1 · El Saver del formulario
//  Completa FormSaver con listSaver, guardando los 4 campos en este orden:
//     nombre, para, precio, prioridad.name
//  y en restore reconstruye el FormRegalo leyendo it[0], it[1], it[2] y
//  Prioridad.valueOf(it[3] as String).
//  👉 Commit: "N3.1 Saver del formulario"
// ─────────────────────────────────────────────────────────────────────────
data class FormRegalo(
    val nombre: String = "",
    val para: String = "",
    val precio: String = "",            // String porque es lo que se escribe; se valida después
    val prioridad: Prioridad = Prioridad.MEDIA,
)

val FormSaver: Saver<FormRegalo, Any> = listSaver(
    save = { listOf<Any>() },   // TODO N3.1
    restore = { FormRegalo() }, // TODO N3.1
)

// ─────────────────────────────────────────────────────────────────────────
//  📘 TEORÍA (examen UF1-UF2, pregunta 36)
//  R: En una selección única, todos los botones comparan su opción con la misma variable.
//  📘 TEORÍA (examen T3-4-5, preguntas 15 y 16)
//  R: Componente sin estado propio: recibe lo seleccionado y avisa con una lambda.
//
//  ✏️ TODO N3.2 · El componente SelectorPrioridad
//  Una Row (con el modifier) que, por cada valor de Prioridad.entries, pinte
//  un RadioButton + Text(etiqueta). Está marcado el que sea == seleccionada,
//  y al pulsarlo llama a onSeleccion(esaPrioridad).
//  👉 Commit: "N3.2 SelectorPrioridad"
// ─────────────────────────────────────────────────────────────────────────
@Composable
fun SelectorPrioridad(
    seleccionada: Prioridad,
    onSeleccion: (Prioridad) -> Unit,
    modifier: Modifier = Modifier,
) {
    Pendiente("N3.2")
}

/** Los tres filtros de la lista (ya está hecho). */
enum class Filtro(val texto: String) { TODOS("Todos"), PENDIENTES("Pendientes"), COMPRADOS("Comprados") }

const val PRESUPUESTO = 120

@Composable
fun PantallaNivel3() {
    var regalos by remember { mutableStateOf(regalosDeEjemplo) }
    var siguienteId by remember { mutableStateOf(100) }

    // ─────────────────────────────────────────────────────────────────────
    //  📘 TEORÍA (examen T3-4-5, pregunta 30)
    //  R: rememberSaveable guarda el valor en el Bundle y sobrevive al giro.
    //  📘 TEORÍA (examen T3-4-5, pregunta 31)
    //  R: En el Bundle va lo que el usuario escribe o elige (el formulario, el filtro),
    //     no los datos grandes.
    //
    //  ✏️ TODO N3.3 · Los estados que sobreviven al giro
    //  Crea:
    //    - `form` con rememberSaveable(stateSaver = FormSaver) { mutableStateOf(FormRegalo()) }
    //    - `filtro` con rememberSaveable { mutableStateOf(Filtro.TODOS) }
    //    - `aBorrar` (Regalo? = null) con remember: el regalo pendiente de confirmar
    //  👉 Commit: "N3.3 estados guardables"
    // ─────────────────────────────────────────────────────────────────────
    // escribe aquí los tres estados

    Scaffold(topBar = { TopAppBar(title = { Text("🎄 Regalos · Extra") }) }) { padding ->
        Column(
            Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {

            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen T3-4-5, pregunta 34)
            //  R: detectar → interpretar → VALIDAR → cambiar el estado (con copy) → recomponer.
            //  📘 TEORÍA (examen T3-4-5, pregunta 36)
            //  R: Cada cambio crea un objeto nuevo:  form = form.copy(campo = valor)
            //
            //  ✏️ TODO N3.4 · El formulario
            //  - Tres OutlinedTextField (nombre, para, precio) que cambian `form` con copy.
            //  - El precio con keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            //    e isError = form.precio.isNotEmpty() && form.precio.toIntOrNull() == null
            //  - Tu SelectorPrioridad conectado a form.prioridad.
            //  - Un Button "Añadir", activo solo si nombre y para no están en blanco y el
            //    precio es un número. Al pulsar: añade a `regalos` un Regalo nuevo con
            //    id = siguienteId (y súmale 1), y deja form = FormRegalo().
            //  👉 Commit: "N3.4 formulario"
            // ─────────────────────────────────────────────────────────────
            Pendiente("N3.4")

            HorizontalDivider()

            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen UF1-UF2, pregunta 36)
            //  R: Selección única: todos comparan su opción con la misma variable (filtro).
            //  📘 TEORÍA (examen T3-4-5, pregunta 12)
            //  R: Reutilización: la pieza (TarjetaRegalo) se escribe una vez y se usa en
            //     todas las pantallas.
            //
            //  ✏️ TODO N3.5 · Filtro y lista
            //  - Una Row con un FilterChip por cada Filtro.entries
            //    (selected = filtro == f, onClick = { filtro = f }, label = { Text(f.texto) }).
            //  - Calcula (no guardes) la lista visible con when(filtro) y pinta una
            //    TarjetaRegalo por regalo visible (reutiliza la del nivel 2).
            //    Marcar comprado: como en el N2.4. Borrar: aBorrar = regalo (NO borres aún).
            //  👉 Commit: "N3.5 filtro y lista"
            // ─────────────────────────────────────────────────────────────
            Pendiente("N3.5")

            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen UF1-UF2, pregunta 24)
            //  P: ¿Qué es un diálogo modal?
            //  R: Una ventana que aparece sobre la pantalla y no deja interactuar con
            //     nada más hasta que se cierra.
            //  📘 TEORÍA (examen UF1-UF2, pregunta 40)
            //  R: El diálogo se muestra o se cierra cambiando un ESTADO (aquí, aBorrar).
            //
            //  ✏️ TODO N3.6 · Confirmar antes de borrar
            //  Si aBorrar no es null, muestra un AlertDialog:
            //    - title: "¿Borrar regalo?"   text: "Se borrará <nombre>."
            //    - confirmButton: TextButton "Borrar" → quita el regalo de la lista y aBorrar = null
            //    - dismissButton: TextButton "Cancelar" → aBorrar = null
            //    - onDismissRequest = { aBorrar = null }
            //  👉 Commit: "N3.6 diálogo de confirmación"
            // ─────────────────────────────────────────────────────────────
            Pendiente("N3.6")

            // ─────────────────────────────────────────────────────────────
            //  📘 TEORÍA (examen UF1-UF2, pregunta 33)
            //  R: Buena práctica al dar estilo: usar los estilos y colores del TEMA
            //     (MaterialTheme.typography…, MaterialTheme.colorScheme…), no literales.
            //
            //  ✏️ TODO N3.7 · El presupuesto
            //  Calcula el total de TODOS los regalos. Si pasa de PRESUPUESTO, muestra
            //  "⚠️ Te pasas X € del presupuesto" con color = MaterialTheme.colorScheme.error;
            //  si no, "Te quedan X € de presupuesto".
            //  👉 Commit: "N3.7 presupuesto"
            // ─────────────────────────────────────────────────────────────
            Pendiente("N3.7")
        }
    }
}

