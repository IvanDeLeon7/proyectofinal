package com.example.proyectoparcial.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.RemoveCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectoparcial.R
import com.example.proyectoparcial.ui.viewmodel.AccesoriosData
import com.example.proyectoparcial.ui.viewmodel.PetViewModel

val FondoArena = Color(0xFFE8C87C)
val AzulBarra = Color(0xFF5C6BC0)
val VerdeSeccion = Color(0xFF4CAF50)
val AmbarSeccion = Color(0xFFFFC107)
val RojoSeccion = Color(0xFFF44336)

data class ComidaItem(val nombre: String, val emoji: String)

@Composable
fun RegistroComidasView(
    onNavigateBack: () -> Unit,
    onNavigateToDetalle: (ComidaItem) -> Unit
) {
    val saludables = listOf(
        ComidaItem("Ensalada", "🥗"),
        ComidaItem("Frutas", "🍎"),
        ComidaItem("Verduras", "🥦"),
        ComidaItem("Pollo", "🍗"),
        ComidaItem("Pescado", "🐟"),
        ComidaItem("Agua", "💧"),
        ComidaItem("Avena", "🌾"),
        ComidaItem("Huevo", "🥚")
    )

    val moderacion = listOf(
        ComidaItem("Pizza", "🍕"),
        ComidaItem("Pasta", "🍝"),
        ComidaItem("Pan", "🍞"),
        ComidaItem("Arroz", "🍚"),
        ComidaItem("Queso", "🧀"),
        ComidaItem("Jugo", "🧃")
    )

    val evitar = listOf(
        ComidaItem("Refresco", "🥤"),
        ComidaItem("Frituras", "🍟"),
        ComidaItem("Dulces", "🍬"),
        ComidaItem("Hamburguesa", "🍔"),
        ComidaItem("Alcohol", "🍺"),
        ComidaItem("Azúcar", "🍭")
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(AzulBarra)
                .padding(horizontal = 8.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = null,
                    tint = Color.White
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Registro de Comidas",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(FondoArena),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Selecciona lo que comiste hoy",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            item {
                SeccionComida(
                    titulo = "Comidas Saludables",
                    icono = Icons.Default.CheckCircle,
                    colorSeccion = VerdeSeccion,
                    comidas = saludables,
                    onItemClick = onNavigateToDetalle
                )
            }

            item {
                SeccionComida(
                    titulo = "Con Moderación",
                    icono = Icons.Default.RemoveCircle,
                    colorSeccion = AmbarSeccion,
                    comidas = moderacion,
                    onItemClick = onNavigateToDetalle
                )
            }

            item {
                SeccionComida(
                    titulo = "Evitar",
                    icono = Icons.Default.Cancel,
                    colorSeccion = RojoSeccion,
                    comidas = evitar,
                    onItemClick = onNavigateToDetalle
                )
            }
        }
    }
}

@Composable
fun SeccionComida(
    titulo: String, 
    icono: ImageVector, 
    colorSeccion: Color, 
    comidas: List<ComidaItem>,
    onItemClick: (ComidaItem) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icono,
                    contentDescription = null,
                    tint = colorSeccion,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = titulo,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorSeccion
                )
            }
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                thickness = 2.dp,
                color = colorSeccion
            )
            comidas.chunked(2).forEach { fila ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    fila.forEach { comida ->
                        TarjetaComida(
                            comida = comida, 
                            modifier = Modifier.weight(1f).clickable { onItemClick(comida) }
                        )
                    }
                    if (fila.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun TarjetaComida(comida: ComidaItem, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = comida.emoji,
                fontSize = 36.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = comida.nombre,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
        }
    }
}
