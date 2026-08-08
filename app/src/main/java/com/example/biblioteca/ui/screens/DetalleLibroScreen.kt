package com.example.biblioteca.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.biblioteca.model.RepositorioLibros

@Composable
fun DetalleLibroScreen(libroId: Int, onReservarClick: () -> Unit) {
    val libro = RepositorioLibros.obtenerPorId(libroId)

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        if (libro == null) {
            Text("Libro no encontrado")
            return@Column
        }

        Text(text = libro.nombre, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Autor: ${libro.autor}", fontWeight = FontWeight.SemiBold)
        Text(text = "Categoría: ${libro.categoria}")
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = "Descripción:", fontWeight = FontWeight.SemiBold)
        Text(text = libro.descripcion)

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onReservarClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reservar Libro")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetalleLibroScreenPreview() {
    DetalleLibroScreen(libroId = 1, onReservarClick = {})
}