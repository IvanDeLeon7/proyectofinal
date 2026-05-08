package com.example.proyectoparcial.pantallas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectoparcial.R
import com.example.proyectoparcial.ui.viewmodel.AccesoriosData
import com.example.proyectoparcial.ui.viewmodel.PetViewModel

val BackgroundLight = Color(0xFFE0F7F9)
val CardYellow = Color(0xFFFFF59D)
val CardBlue = Color(0xFF81D4FA)
val CardGreen = Color(0xFFA5D6A7)
val GradientPink = Brush.linearGradient(listOf(Color(0xFFF48FB1), Color(0xFFFFCC80)))

@Composable
fun MenuInicialView(
    viewModel: PetViewModel,
    onNavigateToGlucosa: () -> Unit,
    onNavigateToEstadisticas: () -> Unit,
    onNavigateToComidas: () -> Unit,
    onNavigateToPersonalizacion: () -> Unit,
    onLogout: () -> Unit
) {

    val genero       by viewModel.generoSeleccionado.collectAsState()
    val accesorioIdx by viewModel.accesorioSel.collectAsState()
    val accesorios = AccesoriosData.lista

    val petStatus   by viewModel.petStatus.collectAsState()
    val glucosaAlta = (petStatus?.lastGlucose ?: 0) > 180

    val mascotaRes = when {
        glucosaAlta && genero == 0 -> R.drawable.mascotaninatriste
        glucosaAlta && genero == 1 -> R.drawable.mascotaninotriste
        genero == 0                -> R.drawable.mascotanina
        else                       -> R.drawable.mascotanino
    }

    val isLoading by viewModel.isLoading.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.End
        ) {
            IconButton(onClick = onLogout) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                    contentDescription = stringResource(R.string.logout),
                    tint = Color(0xFF5C6BC0)
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            SmallInfoCard(Icons.Default.Favorite, "${petStatus?.health ?: "--"}%", Color(0xFF5C6BC0))
            SmallInfoCard(Icons.Default.Info, "${petStatus?.lastGlucose ?: "--"} mg/dL", Color(0xFF5C6BC0))
        }

        Spacer(modifier = Modifier.height(40.dp))

        Box(
            modifier = Modifier.size(180.dp),
            contentAlignment = Alignment.TopStart
        ) {
            Image(
                painter = painterResource(id = mascotaRes),
                contentDescription = stringResource(R.string.pet_content_desc),
                modifier = Modifier.size(160.dp).offset(y = 20.dp),
                contentScale = ContentScale.Fit
            )
            if (accesorioIdx >= 0) {
                val layout = accesorios[accesorioIdx].layout
                Image(
                    painter = painterResource(id = accesorios[accesorioIdx].drawableRes),
                    contentDescription = stringResource(accesorios[accesorioIdx].nombreResId),
                    modifier = Modifier
                        .size(width = layout.widthDp, height = layout.heightDp)
                        .offset(x = layout.offsetXDp, y = layout.offsetYDp + 20.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            shape = CircleShape,
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(2.dp, Color(0xFFFFEB3B)),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.padding(8.dp).size(24.dp))
            } else {
                Text(
                    text = petStatus?.message ?: stringResource(R.string.pet_default_message),
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 10.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                StandardActionCard(
                    title = stringResource(R.string.measure_glucose),
                    subtitle = stringResource(R.string.register_your_level),
                    bgColor = CardBlue,
                    icon = Icons.Default.Info,
                    modifier = Modifier.weight(1f).clickable { onNavigateToGlucosa() }
                )
                StandardActionCard(
                    title = stringResource(R.string.meals),
                    subtitle = stringResource(R.string.what_did_you_eat),
                    bgColor = CardYellow,
                    icon = Icons.Default.Info,
                    modifier = Modifier.weight(1f).clickable { onNavigateToComidas() }
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                StandardActionCard(
                    title = stringResource(R.string.statistics),
                    subtitle = stringResource(R.string.your_numbers),
                    bgColor = Color.Transparent,
                    icon = Icons.Default.Info,
                    modifier = Modifier.weight(1f).clickable { onNavigateToEstadisticas() },
                    brush = GradientPink
                )
                StandardActionCard(
                    title = stringResource(R.string.my_pet),
                    subtitle = stringResource(R.string.personalize_it),
                    bgColor = CardGreen,
                    icon = Icons.Default.Info,
                    modifier = Modifier.weight(1f).clickable { onNavigateToPersonalizacion() }
                )
            }
        }
    }
}

@Composable
fun SmallInfoCard(icon: ImageVector, value: String, color: Color) {
    Card(
        modifier = Modifier.size(width = 110.dp, height = 75.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
            Text(text = value, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
    }
}

@Composable
fun StandardActionCard(
    title: String,
    subtitle: String,
    bgColor: Color,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    brush: Brush? = null
) {
    Card(
        modifier = modifier.height(150.dp),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .then(if (brush != null) Modifier.background(brush) else Modifier.background(bgColor))
                .padding(16.dp)
        ) {
            Column {
                Icon(icon, contentDescription = null, modifier = Modifier.size(32.dp), tint = Color.Black)
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = title, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = Color.Black)
                Text(text = subtitle, fontSize = 12.sp, color = Color.DarkGray)
            }
        }
    }
}
