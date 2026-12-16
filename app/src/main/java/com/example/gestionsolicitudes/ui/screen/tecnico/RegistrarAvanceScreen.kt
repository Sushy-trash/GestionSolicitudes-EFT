package com.example.gestionsolicitudes.ui.screen.tecnico

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestionsolicitudes.model.EstadoSolicitud
import com.example.gestionsolicitudes.model.Solicitud
import com.example.gestionsolicitudes.model.Historial
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrarAvanceScreen(
    solicitud: Solicitud,
    historial: List<Historial>,
    onRegistrarAvance: (String, EstadoSolicitud) -> Unit,
    onVolver: () -> Unit
) {
    var comentario by remember(solicitud.id) {
        mutableStateOf("")
    }

    var estadoSeleccionado by remember(solicitud.id) {
        mutableStateOf(solicitud.estado)
    }

    var errorMensaje by remember {
        mutableStateOf<String?>(null)
    }

    val estadosDisponibles = when (solicitud.estado) {

        EstadoSolicitud.ASIGNADA -> listOf(
            EstadoSolicitud.EN_PROCESO
        )

        EstadoSolicitud.EN_PROCESO -> listOf(
            EstadoSolicitud.EN_PROCESO,
            EstadoSolicitud.RESUELTA
        )

        else -> emptyList()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Registrar avance")
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedButton(
                onClick = onVolver,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver")
            }

            Text(
                text = "Solicitud ${solicitud.codigo}",
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = solicitud.titulo,
                style = MaterialTheme.typography.titleMedium
            )

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Estado actual",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = solicitud.estado.name.replace("_", " ")
                    )

                    Text(
                        text = "Prioridad: ${solicitud.prioridad.name}"
                    )
                }
            }

            Text(
                text = "Descripción del avance",
                style = MaterialTheme.typography.titleMedium
            )

            OutlinedTextField(
                value = comentario,
                onValueChange = {
                    comentario = it
                    errorMensaje = null
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Comentario")
                },
                placeholder = {
                    Text("Describe el trabajo realizado...")
                },
                minLines = 4,
                maxLines = 6
            )

            Text(
                text = "Nuevo estado de la solicitud",
                style = MaterialTheme.typography.titleMedium
            )

            estadosDisponibles.forEach { estado ->

                FilterChip(
                    selected = estadoSeleccionado == estado,
                    onClick = {
                        estadoSeleccionado = estado
                        errorMensaje = null
                    },
                    label = {
                        Text(estado.name.replace("_", " "))
                    }
                )
            }

            if (errorMensaje != null) {
                Text(
                    text = errorMensaje!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Button(
                onClick = {
                    if (comentario.isBlank()) {
                        errorMensaje = "Debes ingresar una descripción del avance."
                    } else if (comentario.trim().length < 5) {
                        errorMensaje = "El comentario debe tener al menos 5 caracteres."
                    } else {
                        onRegistrarAvance(
                            comentario.trim(),
                            estadoSeleccionado
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar avance")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Historial de avances",
                style = MaterialTheme.typography.titleLarge
            )

            if (historial.isEmpty()) {

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Todavía no hay avances registrados.",
                        modifier = Modifier.padding(16.dp)
                    )
                }

            } else {

                historial
                    .sortedByDescending { it.fecha }
                    .forEach { movimiento ->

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
                                        ?: "Movimiento registrado",
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = movimiento.comentario
                                )

                                Text(
                                    text = "Usuario: ${movimiento.usuarioId}",
                                    style = MaterialTheme.typography.bodySmall
                                )

                                Text(
                                    text = "Fecha: ${
                                        SimpleDateFormat(
                                            "dd/MM/yyyy HH:mm",
                                            Locale.getDefault()
                                        ).format(Date(movimiento.fecha))
                                    }",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
            }
        }
    }
}