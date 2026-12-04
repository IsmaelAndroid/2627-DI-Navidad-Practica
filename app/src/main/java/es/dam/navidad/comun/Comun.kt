package es.dam.navidad.comun

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/*
 * Piezas comunes a todas las pantallas. NO hace falta tocar este fichero.
 */

/** Marca un ejercicio que todavía no has hecho. Cuando lo hagas, borra la llamada a Pendiente(...). */
@Composable
fun Pendiente(todo: String) {
    Text(
        "⏳ Falta el TODO $todo",
        color = Color(0xFF8A6D00),
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFF4CC), RoundedCornerShape(8.dp))
            .padding(12.dp),
    )
}

/** Título de un bloque dentro de una pantalla (Ejemplo A, Ejercicio C1.1...). */
@Composable
fun Bloque(titulo: String, contenido: @Composable ColumnScope.() -> Unit) {
    OutlinedCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(titulo, style = MaterialTheme.typography.titleMedium)
            contenido()
        }
    }
}
