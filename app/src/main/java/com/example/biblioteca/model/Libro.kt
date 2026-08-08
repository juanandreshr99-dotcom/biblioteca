package com.example.biblioteca.model

data class Libro(
    val id: Int,
    val nombre: String,
    val autor: String,
    val categoria: String,
    val descripcion: String
)

object RepositorioLibros {
    val libros = listOf(
        Libro(
            id = 1,
            nombre = "Clean Code",
            autor = "Robert C. Martin",
            categoria = "Programación",
            descripcion = "Guía práctica para escribir código limpio, legible y mantenible. Un clásico imprescindible para desarrolladores."
        ),
        Libro(
            id = 2,
            nombre = "Kotlin para Android",
            autor = "Antonio Leiva",
            categoria = "Programación",
            descripcion = "Aprende a desarrollar aplicaciones Android modernas usando Kotlin desde cero."
        ),
        Libro(
            id = 3,
            nombre = "Arquitectura de Software",
            autor = "Mark Richards",
            categoria = "Arquitectura",
            descripcion = "Principios y patrones fundamentales para diseñar sistemas de software escalables."
        ),
        Libro(
            id = 4,
            nombre = "Jetpack Compose",
            autor = "Google Developers",
            categoria = "Android",
            descripcion = "Todo lo que necesitas saber para crear interfaces modernas y declarativas en Android."
        )
    )

    fun obtenerPorId(id: Int): Libro? = libros.find { it.id == id }
}