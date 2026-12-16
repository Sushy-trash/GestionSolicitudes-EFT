package com.example.gestionsolicitudes.ui.screen.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.gestionsolicitudes.model.Solicitud
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleSolicitudScreen(
    solicitud: Solicitud,
    nombreCategoria: String,
    nombreServicio: String,
    historial: List<Historial>,
    isLoading: Boolean = false,
    errorMessage: String? = null,
    successMessage: String? = null,
    mostrarAccionesCliente: Boolean = false,
    mostrarAccionesCoordinador: Boolean = false,
    onAsignarTecnico: () -> Unit = {},
    onVerHistorial: () -> Unit = {},
    onVolver: () -> Unit,
    onConfirmarResolucion: () -> Unit = {},
    onSolicitarReapertura: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Detalle de solicitud")
                }
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {
                OutlinedButton(
                    onClick = onVolver,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Volver")
                }
            }

            // INDICADOR DE CARGA

            if (isLoading) {
                item {
                    Text(
                        text = "Procesando solicitud...",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            // MENSAJE DE ÉXITO

            if (successMessage != null) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Text(
                            text = successMessage,
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            // MENSAJE DE ERROR

            if (errorMessage != null) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Text(
                            text = errorMessage,
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }

            item {
                Text(
                    text = solicitud.codigo.ifBlank { "Solicitud" },
                    style = MaterialTheme.typography.headlineSmall
                )

                Text(
                    text = solicitud.titulo,
                    style = MaterialTheme.typography.titleLarge
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Información general",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text("Descripción: ${solicitud.descripcion}")

                        Text("Categoría: $nombreCategoria")

                        Text("Servicio: $nombreServicio")

                        Text("Estado: ${solicitud.estado.name.replace("_", " ")}")

                        Text("Prioridad: ${solicitud.prioridad.name}")

                        Text(
                            "Fecha de creación: ${
                                formatearFecha(solicitud.fechaCreacion)
                            }"
                        )

                        Text(
                            "Última actualización: ${
                                formatearFecha(solicitud.fechaActualizacion)
                            }"
                        )
                    }
                }
            }

            if (mostrarAccionesCliente) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Acciones disponibles",
                                style = MaterialTheme.typography.titleMedium
                            )

                            Button(
                                onClick = onConfirmarResolucion,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Confirmar resolución")
                            }

                            OutlinedButton(
                                onClick = onSolicitarReapertura,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Solicitar reapertura")
                            }
                        }
                    }
                }
            }

            if (mostrarAccionesCoordinador) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Gestión de solicitud",
                                style = MaterialTheme.typography.titleMedium
                            )

                            Button(
                                onClick = onAsignarTecnico,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Asignar técnico y modificar prioridad")
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Historial de la solicitud",
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(
                            text = "Consulta todos los movimientos y actualizaciones registrados."
                        )

                        Button(
                            onClick = onVerHistorial,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Ver historial completo")
                        }
                    }
                }
            }

            if (historial.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Todavía no hay movimientos registrados.",
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            } else {
                items(
                    items = historial.sortedByDescending { it.fecha },
                    key = { it.id }
                ) { movimiento ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = movimiento.estadoNuevo
                                    ?.name
                                    ?.replace("_", " ")
                                    ?: "Actualización",
                                style = MaterialTheme.typography.titleMedium
                            )

                            if (movimiento.estadoAnterior != null) {
                                Text(
                                    text = "Estado anterior: ${
                                        movimiento.estadoAnterior.name
                                            .replace("_", " ")
                                    }"
                                )
                            }

                            Text(
                                text = "Comentario: ${
                                    movimiento.comentario.ifBlank {
                                        "Sin comentario"
                                    }
                                }"
                            )

                            Text(
                                text = "Fecha: ${formatearFecha(movimiento.fecha)}",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

private fun formatearFecha(timestamp: Long): String {
    if (timestamp <= 0L) return "No disponible"

    val formato = SimpleDateFormat(
        "dd/MM/yyyy HH:mm",
        Locale.getDefault()
    )

    return formato.format(Date(timestamp))
}