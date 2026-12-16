package com.example.gestionsolicitudes.ui.screen.coordinador

import androidx.compose.foundation.clickable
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
import com.example.gestionsolicitudes.model.Prioridad
import com.example.gestionsolicitudes.model.Solicitud

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GestionSolicitudesScreen(
    solicitudes: List<Solicitud>,
    onSeleccionarSolicitud: (String) -> Unit,
    onVolver: () -> Unit
) {
    var busqueda by remember { mutableStateOf("") }
    var estadoSeleccionado by remember {
        mutableStateOf<EstadoSolicitud?>(null)
    }
    var prioridadSeleccionada by remember {
        mutableStateOf<Prioridad?>(null)
    }

    val solicitudesFiltradas = solicitudes.filter { solicitud ->

        val coincideBusqueda =
            solicitud.codigo.contains(busqueda, ignoreCase = true) ||
                    solicitud.titulo.contains(busqueda, ignoreCase = true) ||
                    solicitud.clienteId.contains(busqueda, ignoreCase = true)

        val coincideEstado =
            estadoSeleccionado == null ||
                    solicitud.estado == estadoSeleccionado

        val coincidePrioridad =
            prioridadSeleccionada == null ||
                    solicitud.prioridad == prioridadSeleccionada

        coincideBusqueda && coincideEstado && coincidePrioridad
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Gestión de solicitudes")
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
                Text("Volver al panel")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Solicitudes registradas: ${solicitudes.size}",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = busqueda,
                onValueChange = { busqueda = it },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Buscar solicitud")
                },
                placeholder = {
                    Text("Código, título o cliente")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Filtrar por estado",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = estadoSeleccionado == null,
                    onClick = { estadoSeleccionado = null },
                    label = { Text("Todos") }
                )

                FilterChip(
                    selected = estadoSeleccionado == EstadoSolicitud.RECIBIDA,
                    onClick = {
                        estadoSeleccionado = EstadoSolicitud.RECIBIDA
                    },
                    label = { Text("Recibidas") }
                )

                FilterChip(
                    selected = estadoSeleccionado == EstadoSolicitud.EN_PROCESO,
                    onClick = {
                        estadoSeleccionado = EstadoSolicitud.EN_PROCESO
                    },
                    label = { Text("En proceso") }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Filtrar por prioridad",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterChip(
                    selected = prioridadSeleccionada == null,
                    onClick = { prioridadSeleccionada = null },
                    label = { Text("Todas") }
                )

                FilterChip(
                    selected = prioridadSeleccionada == Prioridad.ALTA,
                    onClick = {
                        prioridadSeleccionada = Prioridad.ALTA
                    },
                    label = { Text("Alta") }
                )

                FilterChip(
                    selected = prioridadSeleccionada == Prioridad.URGENTE,
                    onClick = {
                        prioridadSeleccionada = Prioridad.URGENTE
                    },
                    label = { Text("Urgente") }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Resultados: ${solicitudesFiltradas.size}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (solicitudesFiltradas.isEmpty()) {
                Text(
                    text = "No se encontraron solicitudes.",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = solicitudesFiltradas,
                        key = { it.id }
                    ) { solicitud ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSeleccionarSolicitud(solicitud.id)
                                }
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {

                                Text(
                                    text = solicitud.codigo,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = solicitud.titulo,
                                    style = MaterialTheme.typography.bodyLarge
                                )

                                Text(
                                    text = "Cliente: ${solicitud.clienteId}"
                                )

                                Text(
                                    text = "Estado: ${
                                        solicitud.estado.name.replace("_", " ")
                                    }"
                                )

                                Text(
                                    text = "Prioridad: ${solicitud.prioridad.name}"
                                )

                                Text(
                                    text = if (solicitud.tecnicoId.isNullOrBlank()) {
                                        "Técnico: Sin asignar"
                                    } else {
                                        "Técnico: ${solicitud.tecnicoId}"
                                    }
                                )

                                Text(
                                    text = "Seleccionar para gestionar",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}