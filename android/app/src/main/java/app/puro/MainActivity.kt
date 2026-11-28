package app.puro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Cream = Color(0xFFF7F2E9)
private val Ink = Color(0xFF3D342B)
private val Clay = Color(0xFFB87955)
private val Muted = Color(0xFF82766A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PuroApp() }
    }
}

@Composable
fun PuroApp() {
    var page by remember { mutableStateOf("Inicio") }
    MaterialTheme(colorScheme = lightColorScheme(primary = Clay, background = Cream, surface = Cream, onBackground = Ink, onSurface = Ink)) {
        Row(Modifier.fillMaxSize().background(Cream)) {
            Column(Modifier.width( minOf(220.dp, 0.dp) )) {}
            Column(Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 28.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                Text("puro", fontSize = 34.sp, fontWeight = FontWeight.SemiBold, color = Ink)
                Text("Tu hogar, en calma.", color = Muted)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Inicio", "Dispositivos", "Rutinas", "Ajustes").forEach { item ->
                        FilterChip(selected = page == item, onClick = { page = item }, label = { Text(item) })
                    }
                }
                when (page) {
                    "Inicio" -> {
                        Text("Buenos días", fontSize = 27.sp, fontWeight = FontWeight.Medium)
                        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFEDE2D3)), shape = RoundedCornerShape(24.dp)) {
                            Column(Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Tu casa está lista", fontSize = 20.sp, fontWeight = FontWeight.Medium)
                                Text("Conecta un sistema compatible para empezar a controlar tu hogar.", color = Muted)
                                Button(onClick = { page = "Dispositivos" }) { Text("Configurar dispositivos") }
                            }
                        }
                        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(24.dp)) {
                            Column(Modifier.padding(22.dp)) {
                                Text("Hey Puro", fontSize = 20.sp, fontWeight = FontWeight.Medium)
                                Text("El asistente de voz se incorporará aquí. Primero estamos preparando el control fiable y seguro.", color = Muted)
                            }
                        }
                    }
                    "Dispositivos" -> {
                        Text("Dispositivos", fontSize = 27.sp, fontWeight = FontWeight.Medium)
                        Text("Conecta Home Assistant para descubrir y controlar tus dispositivos compatibles.", color = Muted)
                        Text("La conexión local se añadirá en la siguiente iteración; no se muestran dispositivos ficticios.", color = Muted)
                    }
                    "Rutinas" -> Text("Rutinas", fontSize = 27.sp)
                    else -> Text("Ajustes", fontSize = 27.sp)
                }
                Spacer(Modifier.weight(1f))
                Text("Puro · versión inicial", color = Muted, fontSize = 12.sp)
            }
        }
    }
}
