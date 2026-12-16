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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.example.gestionsolicitudes.model.Prioridad
import com.example.gestionsolicitudes.model.Rol
import com.example.gestionsolicitudes.model.Solicitud
import com.example.gestionsolicitudes.model.Usuario

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AsignarTecnicoScreen(
    solicitud: Solicitud,
    tecnicos: List<Usuario>,
    onAsignarTecnico: (String) -> Unit,
    onCambiarPrioridad: (Prioridad) -> Unit,
    onVolver: () -> Unit
) {
    var tecnicoSeleccionado by remember(solicitud.id) {
        mutableStateOf(solicitud.tecnicoId)
    }

    var prioridadSeleccionada by remember(solicitud.id) {
        mutableStateOf(solicitud.prioridad)
    }

    val tecnicosDisponibles = tecnicos.filter {
        it.rol == Rol.TECNICO && it.activo
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Asignar técnico")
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

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Solicitud ${solicitud.codigo}",
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = solicitud.titulo,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Seleccionar técnico",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (tecnicosDisponibles.isEmpty()) {
                Text(
                    text = "No hay técnicos activos disponibles.",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(
                        items = tecnicosDisponibles,
                        key = { it.id }
                    ) { tecnico ->

                        val seleccionado =
                            tecnicoSeleccionado == tecnico.id

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    tecnicoSeleccionado = tecnico.id
                                },
                            colors = CardDefaults.cardColors(
                                containerColor = if (seleccionado) {
                                    MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    MaterialTheme.colorScheme.surface
                                }
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {

                                Text(
                                    text = "${tecnico.nombre} ${tecnico.apellido}",
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = tecnico.correo,
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                Text(
                                    text = if (seleccionado) {
                                        "Técnico seleccionado"
                                    } else {
                                        "Seleccionar técnico"
                                    },
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Prioridad de la solicitud",
                style = MaterialTheme.typography.titleMedium
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Prioridad.entries.forEach { prioridad ->

                    FilterChip(
                        selected = prioridadSeleccionada == prioridad,
                        onClick = {
                            prioridadSeleccionada = prioridad
                        },
                        label = {
                            Text(prioridad.name)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    tecnicoSeleccionado?.let {
                        onAsignarTecnico(it)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = tecnicoSeleccionado != null &&
                        tecnicosDisponibles.any {
                            it.id == tecnicoSeleccionado
                        }
            ) {
                Text("Asignar técnico")
            }

            OutlinedButton(
                onClick = {
                    onCambiarPrioridad(prioridadSeleccionada)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar prioridad")
            }
        }
    }
}