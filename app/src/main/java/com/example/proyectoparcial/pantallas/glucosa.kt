package com.example.proyectoparcial.pantallas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectoparcial.R
import com.example.proyectoparcial.ui.viewmodel.MeasurementsViewModel
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

val ButtonBlue = Color(0xFF4552B3)

@Composable
fun GlucosaView(
    viewModel: MeasurementsViewModel,
    onNavigateBack: () -> Unit
) {
    var valorGlucosa by remember { mutableStateOf("") }
    var notas by remember { mutableStateOf("") }

    val isLoading by viewModel.isLoading.collectAsState()
    val addSuccess by viewModel.addSuccess.collectAsState()
    val error by viewModel.error.collectAsState()

    val currentDateTime = LocalDateTime.now()
    val dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

    LaunchedEffect(addSuccess) {
        if (addSuccess) {
            onNavigateBack()
            viewModel.resetAddSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.register_your_measurement),
                    color = Color(0xFF7986CB),
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = valorGlucosa,
                    onValueChange = { if (it.all { char -> char.isDigit() }) valorGlucosa = it },
                    label = { Text(stringResource(R.string.glucose_level)) },
                    placeholder = { Text("mg/dL") },
                    leadingIcon = { Icon(Icons.Default.Info, null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = notas,
                    onValueChange = { notas = it },
                    label = { Text(stringResource(R.string.notes_optional)) },
                    placeholder = { Text(stringResource(R.string.notes_example)) },
                    leadingIcon = { Icon(Icons.Default.Info, null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = currentDateTime.format(dateFormatter),
                        onValueChange = {},
                        label = { Text(stringResource(R.string.date_label)) },
                        enabled = false,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    OutlinedTextField(
                        value = currentDateTime.format(timeFormatter),
                        onValueChange = {},
                        label = { Text(stringResource(R.string.time_label)) },
                        enabled = false,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = stringResource(R.string.quick_values),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                    color = Color.Gray,
                    fontSize = 14.sp
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
                ) {
                    val valores1 = listOf("65", "90", "110", "150")
                    valores1.forEach { valor ->
                        OutlinedButton(
                            onClick = { valorGlucosa = valor },
                            shape = CircleShape,
                            border = BorderStroke(2.dp, Color(0xFF7986CB)),
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier.size(width = 65.dp, height = 40.dp)
                        ) {
                            Text(text = valor, color = Color.Black, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                if (error != null) {
                    Text(error!!, color = Color.Red, modifier = Modifier.padding(bottom = 8.dp))
                }

                Button(
                    onClick = {
                        val value = valorGlucosa.toIntOrNull()
                        if (value != null) {
                            viewModel.addMeasurement(value, notas.takeIf { it.isNotBlank() })
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ButtonBlue),
                    shape = RoundedCornerShape(28.dp),
                    enabled = !isLoading && valorGlucosa.isNotBlank()
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                    } else {
                        Icon(Icons.Default.CheckCircle, null)
                        Spacer(Modifier.width(8.dp))
                        Text(stringResource(R.string.save_measurement), fontSize = 18.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(32.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier
                    .background(GradientPink)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.reference_ranges),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.Black,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                val filaEstilo = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .background(Color.White.copy(alpha = 0.7f), RoundedCornerShape(16.dp))
                    .padding(horizontal = 16.dp, vertical = 12.dp)

                Box(modifier = filaEstilo) {
                    Text(stringResource(R.string.range_low), color = Color.Black)
                }
                Box(modifier = filaEstilo) {
                    Text(stringResource(R.string.range_normal), color = Color.Black)
                }
                Box(modifier = filaEstilo) {
                    Text(stringResource(R.string.range_high), color = Color.Black)
                }
            }
        }
    }
}
