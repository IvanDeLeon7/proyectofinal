package com.example.proyectoparcial.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.proyectoparcial.pantallas.*
import com.example.proyectoparcial.ui.viewmodel.AuthViewModel
import com.example.proyectoparcial.ui.viewmodel.MeasurementsViewModel
import com.example.proyectoparcial.ui.viewmodel.PetViewModel

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object Glucosa : Screen("glucosa")
    object Estadisticas : Screen("estadisticas")
    object Comidas : Screen("comidas")
    object Personalizacion : Screen("personalizacion")
    object DetalleComida : Screen("detalle_comida/{nombre}/{emoji}") {
        fun createRoute(nombre: String, emoji: String) = "detalle_comida/$nombre/$emoji"
    }
}

@Composable
fun NavGraph(navController: NavHostController) {
    val authViewModel: AuthViewModel = hiltViewModel()
    val isLoggedIn by authViewModel.isLoggedIn.collectAsState()

    // Redirect to Login when the session is invalidated (e.g. 401 clears the token)
    var wasLoggedIn by remember { mutableStateOf(false) }
    LaunchedEffect(isLoggedIn) {
        if (wasLoggedIn && !isLoggedIn) {
            navController.navigate(Screen.Login.route) {
                popUpTo(0) { inclusive = true }
            }
        }
        if (isLoggedIn) wasLoggedIn = true
    }

    NavHost(
        navController = navController,
        startDestination = if (isLoggedIn) Screen.Home.route else Screen.Login.route
    ) {
        // Pestaña login
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = authViewModel,
                onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // Pestaña registro
        composable(Screen.Register.route) {
            RegisterScreen(
                viewModel = authViewModel,
                onNavigateToLogin = { navController.popBackStack() }
            )
        }

        // Pestaña home
        composable(Screen.Home.route) {
            val petViewModel: PetViewModel = hiltViewModel()
            MenuInicialView(
                viewModel = petViewModel,
                onNavigateToGlucosa = { navController.navigate(Screen.Glucosa.route) },
                onNavigateToEstadisticas = { navController.navigate(Screen.Estadisticas.route) },
                onNavigateToComidas = { navController.navigate(Screen.Comidas.route) },
                onNavigateToPersonalizacion = { navController.navigate(Screen.Personalizacion.route) },
                onLogout = { authViewModel.logout() }
            )
        }

        // Pestaña medición de glucosa
        composable(Screen.Glucosa.route) {
            val measurementsViewModel: MeasurementsViewModel = hiltViewModel()

            GlucosaView(
                viewModel = measurementsViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // Pestaña de estadísticas
        composable(Screen.Estadisticas.route) {
            val measurementsViewModel: MeasurementsViewModel = hiltViewModel()
            StatisticsView(viewModel = measurementsViewModel)
        }

        // Pestaña de comidas
        composable(Screen.Comidas.route) {
            RegistroComidasView(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDetalle = { comida ->
                    navController.navigate(Screen.DetalleComida.createRoute(comida.nombre, comida.emoji))
                }
            )
        }

        // Pestaña de personalización
        composable(Screen.Personalizacion.route) {
            val homeEntry = remember(it) { navController.getBackStackEntry(Screen.Home.route) }
            val petViewModel: PetViewModel = hiltViewModel(homeEntry)
            PantallaPersonalizar(navController, petViewModel)
        }

        // Pestaña de detalles de cada comida
        composable(
            route = Screen.DetalleComida.route,
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("emoji") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            val emoji = backStackEntry.arguments?.getString("emoji") ?: ""
            DetalleComidaView(
                comida = comidaItemFromNombre(nombre, emoji),
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
