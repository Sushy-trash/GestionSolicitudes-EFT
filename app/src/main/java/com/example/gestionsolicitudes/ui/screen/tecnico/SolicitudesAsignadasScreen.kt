package com.example.gestionsolicitudes.ui.screen.tecnico

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestionsolicitudes.model.EstadoSolicitud
import com.example.gestionsolicitudes.model.Solicitud

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SolicitudesAsignadasScreen(
    solicitudes: List<Solicitud>,
    onSeleccionarSolicitud: (String) -> Unit,
    onVolver: () -> Unit
) {
    var busqueda by remember {
        mutableStateOf("")
    }

    val solicitudesFiltradas = solicitudes.filter { solicitud ->
        solicitud.codigo.contains(busqueda, ignoreCase = true) ||
                solicitud.titulo.contains(busqueda, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Mis solicitudes asignadas")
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
                text = "Solicitudes asignadas: ${solicitudes.size}",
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
                    Text("Código o título")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (solicitudesFiltradas.isEmpty()) {
                Text(
                    text = "No tienes solicitudes asignadas.",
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
                                    text = "Estado: ${
                                        solicitud.estado.name.replace("_", " ")
                                    }"
                                )

                                Text(
                                    text = "Prioridad: ${solicitud.prioridad.name}"
                                )

                                Text(
                                    text = "Cliente: ${solicitud.clienteId}"
                                )

                                Text(
                                    text = when (solicitud.estado) {
                                        EstadoSolicitud.ASIGNADA ->
                                            "Pendiente de iniciar"

                                        EstadoSolicitud.EN_PROCESO ->
                                            "Trabajo en curso"

                                        EstadoSolicitud.PENDIENTE_DE_INFORMACION ->
                                            "Requiere información"

                                        EstadoSolicitud.RESUELTA ->
                                            "Solución propuesta"

                                        else ->
                                            "Revisar solicitud"
                                    },
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.labelMedium
                                )

                                Text(
                                    text = "Ver detalles",
                                    style = MaterialTheme.typography.labelLarge,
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