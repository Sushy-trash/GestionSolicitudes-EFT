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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestionsolicitudes.model.Categoria

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriasScreen(
    categorias: List<Categoria>,
    onCrearCategoria: () -> Unit,
    onSeleccionarCategoria: (String) -> Unit,
    onActivarCategoria: (String) -> Unit,
    onDesactivarCategoria: (String) -> Unit,
    onVerServicios: () -> Unit,
    onVolver: () -> Unit
) {
    var busqueda by remember {
        mutableStateOf("")
    }

    var categoriaPendiente by remember {
        mutableStateOf<Categoria?>(null)
    }

    val categoriasFiltradas = categorias.filter {
        it.nombre.contains(busqueda, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Gestión de categorías")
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
                text = "Categorías registradas: ${categorias.size}",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = busqueda,
                onValueChange = { busqueda = it },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Buscar categoría")
                },
                placeholder = {
                    Text("Escribe el nombre")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onCrearCategoria,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Crear categoría")
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = onVerServicios,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Gestionar servicios")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Resultados: ${categoriasFiltradas.size}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (categoriasFiltradas.isEmpty()) {
                Text(
                    text = "No se encontraron categorías.",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = categoriasFiltradas,
                        key = { it.id }
                    ) { categoria ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSeleccionarCategoria(categoria.id)
                                }
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {

                                Text(
                                    text = categoria.nombre,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = categoria.descripcion.ifBlank {
                                        "Sin descripción"
                                    }
                                )

                                Text(
                                    text = if (categoria.activo) {
                                        "Estado: Activa"
                                    } else {
                                        "Estado: Inactiva"
                                    },
                                    color = if (categoria.activo) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.error
                                    }
                                )

                                Text(
                                    text = "Seleccionar categoría",
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.labelLarge
                                )

                                OutlinedButton(
                                    onClick = {
                                        categoriaPendiente = categoria
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        if (categoria.activo) {
                                            "Desactivar categoría"
                                        } else {
                                            "Activar categoría"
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

    categoriaPendiente?.let { categoria ->

        AlertDialog(
            onDismissRequest = {
                categoriaPendiente = null
            },

            title = {
                Text(
                    if (categoria.activo) {
                        "Desactivar categoría"
                    } else {
                        "Activar categoría"
                    }
                )
            },

            text = {
                Text(
                    "¿Deseas ${
                        if (categoria.activo) "desactivar" else "activar"
                    } la categoría ${categoria.nombre}?"
                )
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        if (categoria.activo) {
                            onDesactivarCategoria(categoria.id)
                        } else {
                            onActivarCategoria(categoria.id)
                        }

                        categoriaPendiente = null
                    }
                ) {
                    Text("Confirmar")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        categoriaPendiente = null
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}