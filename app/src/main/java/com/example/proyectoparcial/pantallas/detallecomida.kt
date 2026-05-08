package com.example.proyectoparcial.pantallas

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.proyectoparcial.R
import com.example.proyectoparcial.ui.viewmodel.MealsViewModel

private val LocalAzulBarra = Color(0xFF5C6BC0)
private val LocalFondoArena = Color(0xFFE8C87C)
private val LocalButtonBlue = Color(0xFF4552B3)

data class DetalleNutricional(
    @StringRes val descripcionResId: Int,
    val calorias: String,
    val proteinas: String,
    val carbohidratos: String,
    val grasas: String,
    val fibra: String
)

fun obtenerDetalle(nombre: String): DetalleNutricional {
    return when (nombre) {
        "Ensalada"    -> DetalleNutricional(R.string.food_desc_salad,       "25",  "1.5g", "4g",   "0.3g", "2g")
        "Frutas"      -> DetalleNutricional(R.string.food_desc_fruits,      "60",  "0.8g", "15g",  "0.2g", "2.5g")
        "Verduras"    -> DetalleNutricional(R.string.food_desc_vegetables,  "35",  "2g",   "7g",   "0.3g", "3g")
        "Pollo"       -> DetalleNutricional(R.string.food_desc_chicken,     "165", "31g",  "0g",   "3.6g", "0g")
        "Pescado"     -> DetalleNutricional(R.string.food_desc_fish,        "120", "22g",  "0g",   "3g",   "0g")
        "Agua"        -> DetalleNutricional(R.string.food_desc_water,       "0",   "0g",   "0g",   "0g",   "0g")
        "Avena"       -> DetalleNutricional(R.string.food_desc_oats,        "389", "17g",  "66g",  "7g",   "10g")
        "Huevo"       -> DetalleNutricional(R.string.food_desc_egg,         "143", "13g",  "1g",   "10g",  "0g")
        "Pizza"       -> DetalleNutricional(R.string.food_desc_pizza,       "266", "11g",  "33g",  "10g",  "2g")
        "Pasta"       -> DetalleNutricional(R.string.food_desc_pasta,       "220", "8g",   "43g",  "1.3g", "2.5g")
        "Pan"         -> DetalleNutricional(R.string.food_desc_bread,       "265", "9g",   "49g",  "3.2g", "2.7g")
        "Arroz"       -> DetalleNutricional(R.string.food_desc_rice,        "130", "2.7g", "28g",  "0.3g", "0.4g")
        "Queso"       -> DetalleNutricional(R.string.food_desc_cheese,      "402", "25g",  "1.3g", "33g",  "0g")
        "Jugo"        -> DetalleNutricional(R.string.food_desc_juice,       "90",  "0.7g", "22g",  "0.2g", "0.5g")
        "Refresco"    -> DetalleNutricional(R.string.food_desc_soda,        "140", "0g",   "39g",  "0g",   "0g")
        "Frituras"    -> DetalleNutricional(R.string.food_desc_chips,       "547", "6g",   "57g",  "35g",  "4g")
        "Dulces"      -> DetalleNutricional(R.string.food_desc_candy,       "390", "0g",   "98g",  "0g",   "0g")
        "Hamburguesa" -> DetalleNutricional(R.string.food_desc_burger,      "295", "17g",  "24g",  "14g",  "1g")
        "Alcohol"     -> DetalleNutricional(R.string.food_desc_alcohol,     "231", "0g",   "3.5g", "0g",   "0g")
        "Azúcar"      -> DetalleNutricional(R.string.food_desc_sugar,       "387", "0g",   "100g", "0g",   "0g")
        else          -> DetalleNutricional(R.string.food_desc_default,     "—",   "—",    "—",    "—",    "—")
    }
}

@Composable
fun DetalleComidaView(
    comida: ComidaItem,
    onNavigateBack: () -> Unit,
    viewModel: MealsViewModel = hiltViewModel()
) {
    var cantidad by remember { mutableStateOf("") }
    val detalle = obtenerDetalle(comida.nombre)
    val isLoading by viewModel.isLoading.collectAsState()
    val addSuccess by viewModel.addSuccess.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(addSuccess) {
        if (addSuccess) {
            onNavigateBack()
            viewModel.resetAddSuccess()
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(LocalAzulBarra)
                .padding(horizontal = 8.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    tint = Color.White
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(comida.nameResId),
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(LocalFondoArena),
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
                            text = comida.emoji,
                            fontSize = 72.sp,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(comida.nameResId),
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = stringResource(detalle.descripcionResId),
                            fontSize = 14.sp,
                            color = Color.Gray,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = LocalAzulBarra,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.nutritional_data),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = LocalAzulBarra
                            )
                        }
                        Text(
                            text = stringResource(R.string.per_100g),
                            fontSize = 12.sp,
                            color = Color.Gray,
                            modifier = Modifier.padding(start = 30.dp)
                        )
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 10.dp),
                            thickness = 2.dp,
                            color = LocalAzulBarra
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TarjetaNutriente(
                                etiqueta = stringResource(R.string.calories),
                                valor = detalle.calorias + " kcal",
                                modifier = Modifier.weight(1f)
                            )
                            TarjetaNutriente(
                                etiqueta = stringResource(R.string.proteins),
                                valor = detalle.proteinas,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TarjetaNutriente(
                                etiqueta = stringResource(R.string.carbohydrates),
                                valor = detalle.carbohidratos,
                                modifier = Modifier.weight(1f)
                            )
                            TarjetaNutriente(
                                etiqueta = stringResource(R.string.fats),
                                valor = detalle.grasas,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TarjetaNutriente(
                                etiqueta = stringResource(R.string.fiber),
                                valor = detalle.fibra,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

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
                            .padding(20.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.how_much_consume),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = LocalAzulBarra
                        )
                        Text(
                            text = stringResource(R.string.enter_portion),
                            fontSize = 13.sp,
                            color = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = cantidad,
                            onValueChange = { texto ->
                                if (texto.isEmpty() || texto.all { it.isDigit() }) {
                                    cantidad = texto
                                }
                            },
                            label = { Text(stringResource(R.string.quantity)) },
                            placeholder = { Text(stringResource(R.string.example_amount)) },
                            trailingIcon = { Text("g", fontWeight = FontWeight.Bold, color = Color.Gray) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(modifier = Modifier.height(20.dp))

                        if (error != null) {
                            Text(error!!, color = Color.Red, modifier = Modifier.padding(bottom = 8.dp))
                        }

                        Button(
                            onClick = {
                                val portion = cantidad.toIntOrNull() ?: 0
                                if (portion > 0) {
                                    val caloriesPer100 = detalle.calorias.toIntOrNull() ?: 0
                                    val totalCalories = (caloriesPer100 * portion) / 100
                                    viewModel.addMeal(
                                        name = comida.nombre,
                                        calories = totalCalories,
                                        portion = portion,
                                        emoji = comida.emoji
                                    )
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = LocalButtonBlue),
                            shape = RoundedCornerShape(28.dp),
                            enabled = !isLoading && cantidad.isNotBlank()
                        ) {
                            if (isLoading) {
                                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                            } else {
                                Icon(Icons.Default.Add, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(stringResource(R.string.add_to_log), fontSize = 18.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TarjetaNutriente(etiqueta: String, valor: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = valor,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = LocalAzulBarra,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = etiqueta,
                fontSize = 12.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
        }
    }
}
