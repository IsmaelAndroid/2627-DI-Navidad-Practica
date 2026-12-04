package es.dam.navidad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.dam.navidad.calentamiento.*
import es.dam.navidad.nivel1.PantallaNivel1
import es.dam.navidad.nivel2.PantallaNivel2
import es.dam.navidad.nivel3.PantallaNivel3

/*
 * Menú de la práctica. NO hace falta tocar este fichero.
 *
 *  📘 TEORÍA (examen UF1-UF2, pregunta 17)
 *  R: El ensamblado de la interfaz siempre sigue este orden:
 *     actividad → setContent { } → composable raíz → resto del árbol.
 *  📘 TEORÍA (examen UF1-UF2, pregunta 29)
 *  R: La actividad (ComponentActivity) es la pantalla del sistema que aloja la
 *     interfaz, y setContent { } monta dentro los composables.
 */

private val calentamientos: List<Pair<String, @Composable () -> Unit>> = listOf(
    "C1 · remember y mutableStateOf" to { PantallaC1() },
    "C2 · Column, Row y Box" to { PantallaC2() },
    "C3 · Campos de texto" to { PantallaC3() },
    "C4 · Checkbox y RadioButton" to { PantallaC4() },
    "C5 · Eventos y lambdas" to { PantallaC5() },
    "C6 · data class, copy y ==" to { PantallaC6() },
    "C7 · enum class" to { PantallaC7() },
    "C8 · Valores por defecto y modifier" to { PantallaC8() },
    "C9 · Componente sin estado propio" to { PantallaC9() },
    "C10 · rememberSaveable y Saver" to { PantallaC10() },
)

private val niveles: List<Pair<String, @Composable () -> Unit>> = listOf(
    "🟢 Nivel 1 · Lista de la compra" to { PantallaNivel1() },
    "🟡 Nivel 2 · Regalos con componentes" to { PantallaNivel2() },
    "🔴 Nivel 3 · Extra: añadir, filtrar y confirmar" to { PantallaNivel3() },
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                AppNavidad()
            }
        }
    }
}

@Composable
fun AppNavidad() {
    var actual by rememberSaveable { mutableIntStateOf(-1) }

    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.safeDrawingPadding()) {
            if (actual == -1) {
                Column(
                    Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text("🎄 DI · Práctica de Navidad", style = MaterialTheme.typography.headlineSmall)
                    Text("1) Calentamientos: ejemplos comentados + mini-ejercicios")
                    calentamientos.forEachIndexed { i, (titulo, _) ->
                        OutlinedButton(onClick = { actual = i }, Modifier.fillMaxWidth()) { Text(titulo) }
                    }
                    Text("2) Niveles: haz hasta donde llegues")
                    niveles.forEachIndexed { i, (titulo, _) ->
                        FilledTonalButton(onClick = { actual = calentamientos.size + i }, Modifier.fillMaxWidth()) { Text(titulo) }
                    }
                }
            } else {
                BackHandler { actual = -1 }
                TextButton(onClick = { actual = -1 }) { Text("← Volver al menú") }
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    if (actual < calentamientos.size) {
                        calentamientos[actual].second()
                    } else {
                        // Las pantallas de los niveles usan Scaffold: necesitan una altura fija.
                        Box(Modifier.fillMaxWidth().height(1700.dp)) {
                            niveles[actual - calentamientos.size].second()
                        }
                    }
                }
            }
        }
    }
}
