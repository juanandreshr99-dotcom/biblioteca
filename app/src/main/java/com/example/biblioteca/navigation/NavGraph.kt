package com.example.biblioteca.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.biblioteca.ui.screens.ConfirmacionScreen
import com.example.biblioteca.ui.screens.DetalleLibroScreen
import com.example.biblioteca.ui.screens.InicioBibliotecaScreen
import com.example.biblioteca.ui.screens.ListaLibrosScreen

@Composable
fun BibliotecaNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Pantalla.Inicio.ruta
    ) {
        // Pantalla 1: Inicio
        composable(Pantalla.Inicio.ruta) {
            InicioBibliotecaScreen(
                onVerLibrosClick = {
                    navController.navigate(Pantalla.ListaLibros.ruta)
                }
            )
        }

        // Pantalla 2: Lista de Libros
        composable(Pantalla.ListaLibros.ruta) {
            ListaLibrosScreen(
                onLibroClick = { libroId ->
                    navController.navigate(Pantalla.DetalleLibro.crearRuta(libroId))
                }
            )
        }

        // Pantalla 3: Detalle del Libro (recibe parámetro libroId)
        composable(
            route = Pantalla.DetalleLibro.ruta,
            arguments = listOf(navArgument("libroId") { type = NavType.IntType })
        ) { backStackEntry ->
            val libroId = backStackEntry.arguments?.getInt("libroId") ?: 0
            DetalleLibroScreen(
                libroId = libroId,
                onReservarClick = {
                    navController.navigate(Pantalla.Confirmacion.crearRuta(libroId))
                }
            )
        }

        // Pantalla 4: Confirmación (recibe parámetro libroId)
        composable(
            route = Pantalla.Confirmacion.ruta,
            arguments = listOf(navArgument("libroId") { type = NavType.IntType })
        ) { backStackEntry ->
            val libroId = backStackEntry.arguments?.getInt("libroId") ?: 0
            ConfirmacionScreen(
                libroId = libroId,
                onVolverInicioClick = {
                    // Limpia todo el back stack y vuelve a Inicio
                    navController.navigate(Pantalla.Inicio.ruta) {
                        popUpTo(Pantalla.Inicio.ruta) { inclusive = true }
                    }
                }
            )
        }
    }
}