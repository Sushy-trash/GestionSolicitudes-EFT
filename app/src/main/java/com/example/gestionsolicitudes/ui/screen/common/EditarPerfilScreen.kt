package com.example.gestionsolicitudes.ui.screen.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ExperimentalMaterial3Api
import com.example.gestionsolicitudes.validation.UsuarioValidator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarPerfilScreen(
    nombreActual: String,
    apellidoActual: String,
    telefonoActual: String,
    isLoading: Boolean,
    errorMessage: String?,
    successMessage: String?,
    onGuardar: (String, String, String) -> Unit,
    onVolver: () -> Unit
) {

    var nombre by rememberSaveable {
        mutableStateOf(nombreActual)
    }

    var apellido by rememberSaveable {
        mutableStateOf(apellidoActual)
    }

    var telefono by rememberSaveable {
        mutableStateOf(telefonoActual)
    }

    var validationError by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    LaunchedEffect(nombreActual, apellidoActual, telefonoActual) {
        nombre = nombreActual
        apellido = apellidoActual
        telefono = telefonoActual
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Editar perfil")
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Text(
                text = "Actualiza tu información personal.",
                style = MaterialTheme.typography.bodyLarge
            )

            OutlinedTextField(
                value = nombre,
                onValueChange = {
                    nombre = it
                    validationError = null
                },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                enabled = !isLoading
            )

            OutlinedTextField(
                value = apellido,
                onValueChange = {
                    apellido = it
                    validationError = null
                },
                label = { Text("Apellido") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                enabled = !isLoading
            )

            OutlinedTextField(
                value = telefono,
                onValueChange = {
                    telefono = it
                    validationError = null
                },
                label = { Text("Teléfono") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                enabled = !isLoading
            )

            val errorMostrar = validationError ?: errorMessage

            errorMostrar?.let { mensaje ->
                Text(
                    text = mensaje,
                    color = MaterialTheme.colorScheme.error
                )
            }

            if (successMessage != null) {
                Text(
                    text = successMessage,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    validationError = UsuarioValidator.validarDatosPersonales(
                        nombre = nombre,
                        apellido = apellido,
                        telefono = telefono
                    )

                    if (validationError == null) {
                        onGuardar(
                            nombre.trim(),
                            apellido.trim(),
                            telefono.trim()
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading &&
                        nombre.isNotBlank() &&
                        apellido.isNotBlank() &&
                        telefono.isNotBlank()
            ) {
                if (isLoading) {
                    CircularProgressIndicator()
                } else {
                    Text("Guardar cambios")
                }
            }

            OutlinedButton(
                onClick = onVolver,
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            ) {
                Text("Cancelar")
            }
        }
    }
}