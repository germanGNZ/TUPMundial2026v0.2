package com.gonzalez.tupmundial2026v02.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gonzalez.tupmundial2026v02.ui.PartidosScreen
import com.gonzalez.tupmundial2026v02.viewModel.MundialViewModel

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    viewModel: MundialViewModel,
    navController: NavHostController
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "partidos", modifier = modifier) {
        composable("partidos") {
            PartidosScreen(viewModel = viewModel)
        }
        // Agrega más pantallas (detalle de partido, etc.)
    }
}