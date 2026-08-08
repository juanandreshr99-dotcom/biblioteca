package com.example.biblioteca.navigation

sealed class Pantalla(val ruta: String) {
    object Inicio : Pantalla("inicio")
    object ListaLibros : Pantalla("lista_libros")
    object DetalleLibro : Pantalla("detalle_libro/{libroId}") {
        fun crearRuta(libroId: Int) = "detalle_libro/$libroId"
    }
    object Confirmacion : Pantalla("confirmacion/{libroId}") {
        fun crearRuta(libroId: Int) = "confirmacion/$libroId"
    }
}