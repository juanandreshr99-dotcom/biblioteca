package com.example.biblioteca.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.biblioteca.model.RepositorioLibros
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ConfirmacionScreen(libroId: Int, onVolverInicioClick: () -> Unit) {
    val libro = RepositorioLibros.obtenerPorId(libroId)
    val fecha = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            modifier = Modifier.size(100.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Reserva Exitosa",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Libro:", fontWeight = FontWeight.SemiBold)
                Text(text = libro?.nombre ?: "-")
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Fecha:", fontWeight = FontWeight.SemiBold)
                Text(text = fecha)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = onVolverInicioClick, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Default.Home, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Volver al Inicio")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ConfirmacionScreenPreview() {
    ConfirmacionScreen(libroId = 1, onVolverInicioClick = {})
}