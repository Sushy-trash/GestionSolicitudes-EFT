package com.example.gestionsolicitudes.ui.screen.cliente

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestionsolicitudes.model.Categoria
import com.example.gestionsolicitudes.model.Servicio
import com.example.gestionsolicitudes.validation.SolicitudValidator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrearSolicitudScreen(
    categorias: List<Categoria>,
    servicios: List<Servicio>,
    onGuardar: (String, String, String, String) -> Unit,
    onVolver: () -> Unit
) {

    var titulo by rememberSaveable {
        mutableStateOf("")
    }

    var descripcion by rememberSaveable {
        mutableStateOf("")
    }

    var categoriaSeleccionada by remember {
        mutableStateOf<Categoria?>(null)
    }

    var servicioSeleccionado by remember {
        mutableStateOf<Servicio?>(null)
    }

    var categoriaExpandida by remember {
        mutableStateOf(false)
    }

    var servicioExpandido by remember {
        mutableStateOf(false)
    }

    var errorMensaje by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Nueva solicitud")
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.Top
        ) {

            Text(
                text = "Registra tu requerimiento",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Completa los antecedentes para enviar tu solicitud."
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = titulo,
                onValueChange = {
                    titulo = it
                    errorMensaje = null
                },
                label = {
                    Text("Título de la solicitud")
                },
                placeholder = {
                    Text("Ejemplo: Luminaria defectuosa")
                },
                singleLine = true,
                isError = errorMensaje != null && (
                        titulo.isBlank() ||
                                titulo.trim().length < 5 ||
                                titulo.trim().length > 100
                        ),
                supportingText = {
                    if (errorMensaje != null && (
                                titulo.isBlank() ||
                                        titulo.trim().length < 5 ||
                                        titulo.trim().length > 100
                                )) {
                        Text(errorMensaje!!)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = descripcion,
                onValueChange = {
                    descripcion = it
                    errorMensaje = null
                },
                label = {
                    Text("Descripción")
                },
                modifier = Modifier.fillMaxWidth(),
                minLines = 4,
                maxLines = 6,
                isError = errorMensaje != null && (
                        descripcion.isBlank() ||
                                descripcion.trim().length < 10 ||
                                descripcion.trim().length > 2000
                        ),
                supportingText = {
                    if (errorMensaje != null && (
                                descripcion.isBlank() ||
                                        descripcion.trim().length < 10 ||
                                        descripcion.trim().length > 2000
                                )) {
                        Text(errorMensaje!!)
                    }
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Categoría",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Column {

                OutlinedButton(
                    onClick = {
                        categoriaExpandida = true
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        categoriaSeleccionada?.nombre
                            ?: "Seleccionar categoría"
                    )
                }

                DropdownMenu(
                    expanded = categoriaExpandida,
                    onDismissRequest = {
                        categoriaExpandida = false
                    }
                ) {
                    categorias
                        .filter { it.activo }
                        .forEach { categoria ->

                            DropdownMenuItem(
                                text = {
                                    Text(categoria.nombre)
                                },
                                onClick = {
                                    categoriaSeleccionada = categoria
                                    categoriaExpandida = false
                                    errorMensaje = null
                                }
                            )
                        }
                }

                if (
                    errorMensaje == "Debes seleccionar una categoría." &&
                    categoriaSeleccionada == null
                ) {
                    Text(
                        text = errorMensaje!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Servicio relacionado",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Column {

                OutlinedButton(
                    onClick = {
                        servicioExpandido = true
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        servicioSeleccionado?.nombre
                            ?: "Seleccionar servicio"
                    )
                }

                DropdownMenu(
                    expanded = servicioExpandido,
                    onDismissRequest = {
                        servicioExpandido = false
                    }
                ) {
                    servicios
                        .filter { it.activo }
                        .forEach { servicio ->

                            DropdownMenuItem(
                                text = {
                                    Text(servicio.nombre)
                                },
                                onClick = {
                                    servicioSeleccionado = servicio
                                    servicioExpandido = false
                                    errorMensaje = null
                                }
                            )
                        }
                }
                if (
                    errorMensaje == "Debes seleccionar un servicio." &&
                    servicioSeleccionado == null
                ) {
                    Text(
                        text = errorMensaje!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            if (errorMensaje != null) {

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = errorMensaje!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {

                    errorMensaje = SolicitudValidator.validarSolicitud(
                        titulo = titulo,
                        descripcion = descripcion,
                        categoriaId = categoriaSeleccionada?.id,
                        servicioId = servicioSeleccionado?.id
                    )

                    if (errorMensaje == null) {
                        onGuardar(
                            titulo.trim(),
                            descripcion.trim(),
                            categoriaSeleccionada!!.id,
                            servicioSeleccionado!!.id
                        )
                    }

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text("Enviar solicitud")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onVolver,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cancelar")
            }
        }
    }
}