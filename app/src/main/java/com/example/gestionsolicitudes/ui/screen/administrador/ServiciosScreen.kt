package com.example.gestionsolicitudes.ui.screen.administrador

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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestionsolicitudes.model.Servicio

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServiciosScreen(
    servicios: List<Servicio>,
    onCrearServicio: () -> Unit,
    onSeleccionarServicio: (String) -> Unit,
    onActivarServicio: (String) -> Unit,
    onDesactivarServicio: (String) -> Unit,
    onVolver: () -> Unit
) {
    var busqueda by remember {
        mutableStateOf("")
    }

    var servicioPendiente by remember {
        mutableStateOf<Servicio?>(null)
    }

    val serviciosFiltrados = servicios.filter {
        it.nombre.contains(busqueda, ignoreCase = true) ||
                it.descripcion.contains(busqueda, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Gestión de servicios")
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

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Servicios registrados: ${servicios.size}",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = busqueda,
                onValueChange = { busqueda = it },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Buscar servicio")
                },
                placeholder = {
                    Text("Nombre o descripción")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onCrearServicio,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Crear servicio")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Resultados: ${serviciosFiltrados.size}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (serviciosFiltrados.isEmpty()) {
                Text(
                    text = "No se encontraron servicios.",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = serviciosFiltrados,
                        key = { it.id }
                    ) { servicio ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSeleccionarServicio(servicio.id)
                                }
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {

                                Text(
                                    text = servicio.nombre,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = servicio.descripcion.ifBlank {
                                        "Sin descripción"
                                    }
                                )

                                Text(
                                    text = if (servicio.activo) {
                                        "Estado: Activo"
                                    } else {
                                        "Estado: Inactivo"
                                    },
                                    color = if (servicio.activo) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.error
                                    }
                                )

                                Text(
                                    text = "Seleccionar servicio",
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.labelLarge
                                )

                                OutlinedButton(
                                    onClick = {
                                        servicioPendiente = servicio
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        if (servicio.activo) {
                                            "Desactivar servicio"
                                        } else {
                                            "Activar servicio"
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    servicioPendiente?.let { servicio ->

        AlertDialog(
            onDismissRequest = {
                servicioPendiente = null
            },

            title = {
                Text(
                    if (servicio.activo) {
                        "Desactivar servicio"
                    } else {
                        "Activar servicio"
                    }
                )
            },

            text = {
                Text(
                    "¿Deseas ${
                        if (servicio.activo) "desactivar" else "activar"
                    } el servicio ${servicio.nombre}?"
                )
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        if (servicio.activo) {
                            onDesactivarServicio(servicio.id)
                        } else {
                            onActivarServicio(servicio.id)
                        }

                        servicioPendiente = null
                    }
                ) {
                    Text("Confirmar")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        servicioPendiente = null
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}