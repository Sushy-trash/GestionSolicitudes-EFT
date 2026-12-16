package com.example.gestionsolicitudes.ui.screen.administrador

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
fun AdminScreen(
    nombreUsuario: String,
    onGestionSolicitudes: () -> Unit,
    onGestionUsuarios: () -> Unit,
    onGestionCatalogos: () -> Unit,
    onResumenGeneral: () -> Unit,
    onPerfil: () -> Unit,
    onCerrarSesion: () -> Unit
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Panel de Administración")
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
                text = "Administra y supervisa la plataforma.",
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
                        text = "Gestión de solicitudes",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Supervisa, clasifica y administra "
                                + "los requerimientos registrados."
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = onGestionSolicitudes,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Administrar solicitudes")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onGestionUsuarios,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Gestión de usuarios")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onGestionCatalogos,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Categorías y servicios")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onResumenGeneral,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Resumen general")
            }

            Spacer(modifier = Modifier.weight(1f))

            OutlinedButton(
                onClick = onPerfil,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mi perfil")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onCerrarSesion,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cerrar sesión")
            }
        }
    }
}