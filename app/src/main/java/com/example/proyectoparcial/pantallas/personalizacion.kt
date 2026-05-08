package com.example.proyectoparcial.pantallas

import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.proyectoparcial.R
import com.example.proyectoparcial.ui.viewmodel.AccesoriosData
import com.example.proyectoparcial.ui.viewmodel.PetViewModel

private val PinkBackground = Color(0xFFFFC5D3)
private val PurpleAccent   = Color(0xFF673AB7)
private val PurpleLight    = Color(0xFFEDE7F6)
private val SelectedBorder = Color(0xFF673AB7)

data class AccesorioLayout(
    val widthDp: Dp,
    val heightDp: Dp,
    val offsetXDp: Dp,
    val offsetYDp: Dp
)

data class Accesorio(
    val nombre: String,
    val drawableRes: Int,
    val layout: AccesorioLayout,
    @StringRes val nombreResId: Int
)

private val BOX_SIZE = 160.dp
private val BOX_TOP_PAD = 60.dp

@Composable
fun PantallaPersonalizar(
    navController: NavHostController,
    viewModel: PetViewModel
) {
    var nombreTexto        by remember { mutableStateOf(viewModel.nombreMascota.value) }
    var generoSeleccionado by remember { mutableStateOf(viewModel.generoSeleccionado.value) }
    var accesorioSel       by remember { mutableStateOf(viewModel.accesorioSel.value) }

    val mascotaRes = if (generoSeleccionado == 0) R.drawable.mascotanina else R.drawable.mascotanino

    val accesorios = AccesoriosData.lista

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PinkBackground)
            .verticalScroll(rememberScrollState())
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {
                viewModel.guardarPersonalizacion(generoSeleccionado, accesorioSel, nombreTexto)
                navController.popBackStack()
            }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                stringResource(R.string.customize_pet),
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier.width(160.dp).height(230.dp),
                    contentAlignment = Alignment.TopStart
                ) {
                    Image(
                        painter = painterResource(id = mascotaRes),
                        contentDescription = stringResource(R.string.pet_content_desc),
                        modifier = Modifier
                            .size(BOX_SIZE)
                            .offset(y = BOX_TOP_PAD),
                        contentScale = ContentScale.Fit
                    )

                    if (accesorioSel >= 0) {
                        val layout = accesorios[accesorioSel].layout
                        Image(
                            painter = painterResource(id = accesorios[accesorioSel].drawableRes),
                            contentDescription = stringResource(accesorios[accesorioSel].nombreResId),
                            modifier = Modifier
                                .size(width = layout.widthDp, height = layout.heightDp)
                                .offset(x = layout.offsetXDp, y = layout.offsetYDp + BOX_TOP_PAD),
                            contentScale = ContentScale.Fit
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(nombreTexto, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                Text(
                    if (generoSeleccionado == 0) stringResource(R.string.girl) else stringResource(R.string.boy),
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                if (accesorioSel >= 0) {
                    Text(
                        stringResource(R.string.with_accessory, stringResource(accesorios[accesorioSel].nombreResId)),
                        fontSize = 12.sp,
                        color = PurpleAccent
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(stringResource(R.string.pet_name_label), color = PurpleAccent, fontWeight = FontWeight.Bold)
                OutlinedTextField(
                    value = nombreTexto,
                    onValueChange = { nombreTexto = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    leadingIcon = {
                        Icon(Icons.Default.Edit, contentDescription = null, tint = Color.Gray)
                    },
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    stringResource(R.string.pet_gender_label),
                    color = PurpleAccent,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    GeneroButton(
                        label = stringResource(R.string.gender_girl),
                        seleccionado = generoSeleccionado == 0,
                        modifier = Modifier.weight(1f),
                        onClick = { generoSeleccionado = 0 }
                    )
                    GeneroButton(
                        label = stringResource(R.string.gender_boy),
                        seleccionado = generoSeleccionado == 1,
                        modifier = Modifier.weight(1f),
                        onClick = { generoSeleccionado = 1 }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    stringResource(R.string.accessories),
                    color = PurpleAccent,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Text(stringResource(R.string.choose_accessory), fontSize = 12.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(12.dp))

                accesorios.chunked(3).forEach { fila ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        fila.forEach { accesorio ->
                            val indexGlobal = accesorios.indexOf(accesorio)
                            AccesorioButton(
                                accesorio = accesorio,
                                seleccionado = indexGlobal == accesorioSel,
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    accesorioSel = if (accesorioSel == indexGlobal) -1 else indexGlobal
                                }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun GeneroButton(
    label: String,
    seleccionado: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(52.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, if (seleccionado) SelectedBorder else Color.Transparent),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (seleccionado) PurpleLight else Color(0xFFF5F5F5)
        )
    ) {
        Text(
            label,
            color = if (seleccionado) PurpleAccent else Color.DarkGray,
            fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Normal,
            fontSize = 15.sp
        )
    }
}

@Composable
private fun AccesorioButton(
    accesorio: Accesorio,
    seleccionado: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (seleccionado) PurpleLight else Color(0xFFF5F5F5)
        ),
        border = BorderStroke(2.dp, if (seleccionado) SelectedBorder else Color.Transparent),
        elevation = CardDefaults.cardElevation(if (seleccionado) 4.dp else 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = accesorio.drawableRes),
                contentDescription = stringResource(accesorio.nombreResId),
                modifier = Modifier.size(36.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(accesorio.nombreResId),
                fontSize = 10.sp,
                color = if (seleccionado) PurpleAccent else Color.DarkGray,
                fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Normal
            )
        }
    }
}
