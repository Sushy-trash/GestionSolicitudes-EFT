package com.example.gestionsolicitudes.ui.screen.cliente

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClienteScreen(
    nombreUsuario: String,
    onMisSolicitudes: () -> Unit,
    onCrearSolicitud: () -> Unit,
    onPerfil: () -> Unit,
    onPublicacionesExternas: () -> Unit,
    onCerrarSesion: () -> Unit
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Gestión de Solicitudes")
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.Top
        ) {

            Text(
                text = "¡Hola, $nombreUsuario!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Bienvenido a tu espacio de solicitudes.",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(28.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "¿Necesitas ayuda?",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Registra una nueva solicitud y "
                                + "realiza seguimiento de su estado."
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = onCrearSolicitud,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Nueva solicitud")
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedButton(
                onClick = onMisSolicitudes,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mis solicitudes")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onPerfil,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mi perfil")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onPublicacionesExternas,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Publicaciones externas")
            }

            Spacer(modifier = Modifier.weight(1f))

            OutlinedButton(
                onClick = onCerrarSesion,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cerrar sesión")
            }
        }
    }
}