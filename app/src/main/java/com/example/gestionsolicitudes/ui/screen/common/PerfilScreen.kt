package com.example.gestionsolicitudes.ui.screen.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestionsolicitudes.model.Usuario
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.OutlinedButton
import com.example.gestionsolicitudes.utils.WhatsAppHelper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilScreen(
    usuario: Usuario,
    onVolver: () -> Unit,
    onEditarPerfil: () -> Unit = {},
    onCerrarSesion: () -> Unit
) {
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Mi perfil")
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Información personal",
                style = MaterialTheme.typography.headlineSmall
            )

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "${usuario.nombre} ${usuario.apellido}",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text("Correo electrónico: ${usuario.correo}")

                    Text(
                        text = "Teléfono: ${
                            usuario.telefono.ifBlank { "No registrado" }
                        }"
                    )

                    if (usuario.telefono.isNotBlank()) {

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedButton(
                            onClick = {
                                WhatsAppHelper.abrirWhatsApp(
                                    context = context,
                                    numero = usuario.telefono,
                                    mensaje = "Hola, necesito ayuda con mi cuenta de Gestión de Solicitudes."
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Contactar por WhatsApp")
                        }
                    }

                    Text(
                        text = "Rol: ${usuario.rol.name.replace("_", " ")}"
                    )

                    Text(
                        text = "Estado de la cuenta: ${
                            if (usuario.activo) "Activa" else "Inactiva"
                        }"
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onEditarPerfil,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Editar perfil")
            }

            OutlinedButton(
                onClick = onVolver,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver")
            }

            OutlinedButton(
                onClick = onCerrarSesion,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cerrar sesión")
            }
        }
    }
}