package com.example.biblioteca.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.biblioteca.ui.screens.FormularioLibroScreen
import com.example.biblioteca.ui.screens.ListaLibrosScreen
import com.example.biblioteca.ui.viewmodel.LibroViewModel

@Composable
fun AppNavegacion(viewModel: LibroViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "lista") {
        composable("lista") {
            ListaLibrosScreen(
                viewModel = viewModel,
                onNuevo = { navController.navigate("formulario") },
                onEditar = { id -> navController.navigate("formulario?libroId=$id") }
            )
        }
        composable(
            route = "formulario?libroId={libroId}",
            arguments = listOf(
                navArgument("libroId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { entrada ->
            val id = entrada.arguments?.getInt("libroId") ?: -1
            FormularioLibroScreen(
                viewModel = viewModel,
                libroId = id,
                onVolver = { navController.popBackStack() }
            )
        }
    }
}