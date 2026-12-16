package com.example.gestionsolicitudes.ui.screen.administrador

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestionsolicitudes.model.Rol
import com.example.gestionsolicitudes.model.Usuario

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun DetalleUsuarioScreen(
    usuario: Usuario?,
    isLoading: Boolean,
    errorMessage: String?,
    successMessage: String?,
    onCambiarRol: (Rol) -> Unit,
    onVolver: () -> Unit
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Detalle del usuario")
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedButton(
                onClick = onVolver,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver")
            }

            if (isLoading && usuario == null) {
                CircularProgressIndicator()
            }

            if (errorMessage != null) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error
                )
            }

            if (usuario != null) {

                Text(
                    text = "${usuario.nombre} ${usuario.apellido}",
                    style = MaterialTheme.typography.headlineSmall
                )

                Text("Correo: ${usuario.correo}")

                Text("Teléfono: ${usuario.telefono}")

                Text("ID: ${usuario.id}")

                Text(
                    text = if (usuario.activo) {
                        "Estado: Activo"
                    } else {
                        "Estado: Inactivo"
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Rol actual: ${usuario.rol.name}",
                    style = MaterialTheme.typography.titleMedium
                )

                Text("Seleccionar nuevo rol:")

                Rol.entries.forEach { rol ->

                    FilterChip(
                        selected = usuario.rol == rol,
                        onClick = {
                            if (rol != usuario.rol) {
                                onCambiarRol(rol)
                            }
                        },
                        label = {
                            Text(rol.name.replace("_", " "))
                        },
                        enabled = !isLoading
                    )
                }

                if (successMessage != null) {
                    Text(
                        text = successMessage,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Button(
                    onClick = onVolver,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Volver a usuarios")
                }
            }
        }
    }
}