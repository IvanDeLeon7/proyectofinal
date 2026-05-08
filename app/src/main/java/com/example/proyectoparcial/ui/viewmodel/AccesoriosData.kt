package com.example.proyectoparcial.ui.viewmodel

import com.example.proyectoparcial.R
import androidx.compose.ui.unit.dp
import com.example.proyectoparcial.pantallas.Accesorio
import com.example.proyectoparcial.pantallas.AccesorioLayout

object AccesoriosData {
    val lista = listOf(
        Accesorio(
            nombre = "Gorra Luigi",
            drawableRes = R.drawable.gorraluigi,
            layout = AccesorioLayout(widthDp = 110.dp, heightDp = 60.dp, offsetXDp = 25.dp, offsetYDp = (-25).dp),
            nombreResId = R.string.acc_luigi_hat
        ),
        Accesorio(
            nombre = "Gorra Mario",
            drawableRes = R.drawable.gorramario,
            layout = AccesorioLayout(widthDp = 110.dp, heightDp = 60.dp, offsetXDp = 25.dp, offsetYDp = (-25).dp),
            nombreResId = R.string.acc_mario_hat
        ),
        Accesorio(
            nombre = "Gorra Helicóptero",
            drawableRes = R.drawable.gorrahelicoptero,
            layout = AccesorioLayout(widthDp = 130.dp, heightDp = 90.dp, offsetXDp = 16.dp, offsetYDp = (-55).dp),
            nombreResId = R.string.acc_helicopter_hat
        ),
        Accesorio(
            nombre = "Lentes",
            drawableRes = R.drawable.lentes,
            layout = AccesorioLayout(widthDp = 110.dp, heightDp = 60.dp, offsetXDp = 25.dp, offsetYDp = 29.dp),
            nombreResId = R.string.acc_glasses
        ),
        Accesorio(
            nombre = "Lentes Nerd",
            drawableRes = R.drawable.lentesnerd,
            layout = AccesorioLayout(widthDp = 110.dp, heightDp = 60.dp, offsetXDp = 25.dp, offsetYDp = 29.dp),
            nombreResId = R.string.acc_nerd_glasses
        ),
        Accesorio(
            nombre = "Flor",
            drawableRes = R.drawable.flor,
            layout = AccesorioLayout(widthDp = 100.dp, heightDp = 50.dp, offsetXDp = 45.dp, offsetYDp = (-18).dp),
            nombreResId = R.string.acc_flower
        )
    )
}
