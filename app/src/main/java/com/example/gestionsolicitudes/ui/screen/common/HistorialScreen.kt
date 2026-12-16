package com.example.gestionsolicitudes.ui.screen.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestionsolicitudes.model.Historial
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorialScreen(
    historial: List<Historial>,
    onVolver: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Historial de movimientos")
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            OutlinedButton(
                onClick = onVolver,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver")
            }

            Text(
                text = "Movimientos registrados",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(vertical = 16.dp)
            )

            if (historial.isEmpty()) {
                Text(
                    text = "Todavía no hay movimientos registrados.",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = historial.sortedByDescending { it.fecha },
                        key = { it.id }
                    ) { movimiento ->

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {

                                Text(
                                    text = "Solicitud: ${movimiento.solicitudId}",
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = "Usuario responsable: ${
                                        movimiento.usuarioId.ifBlank {
                                            "No disponible"
                                        }
                                    }"
                                )

                                Text(
                                    text = "Estado anterior: ${
                                        movimiento.estadoAnterior
                                            ?.name
                                            ?.replace("_", " ")
                                            ?: "No especificado"
                                    }"
                                )

                                Text(
                                    text = "Estado nuevo: ${
                                        movimiento.estadoNuevo
                                            ?.name
                                            ?.replace("_", " ")
                                            ?: "Sin cambio de estado"
                                    }"
                                )

                                Text(
                                    text = "Comentario: ${
                                        movimiento.comentario.ifBlank {
                                            "Sin comentarios"
                                        }
                                    }"
                                )

                                Text(
                                    text = "Fecha: ${formatearFechaHistorial(movimiento.fecha)}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun formatearFechaHistorial(timestamp: Long): String {
    if (timestamp <= 0L) return "No disponible"

    val formato = SimpleDateFormat(
        "dd/MM/yyyy HH:mm",
        Locale.getDefault()
    )

    return formato.format(Date(timestamp))
}