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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarCatalogoScreen(
    titulo: String,
    nombreInicial: String = "",
    descripcionInicial: String = "",
    isLoading: Boolean = false,
    errorMessage: String? = null,
    successMessage: String? = null,
    onGuardar: (String, String) -> Unit,
    onVolver: () -> Unit
) {

    var nombre by rememberSaveable {
        mutableStateOf(nombreInicial)
    }

    var descripcion by rememberSaveable {
        mutableStateOf(descripcionInicial)
    }

    LaunchedEffect(nombreInicial, descripcionInicial) {
        nombre = nombreInicial
        descripcion = descripcionInicial
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(titulo)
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

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = {
                    Text("Nombre")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                enabled = !isLoading
            )

            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = {
                    Text("Descripción")
                },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                enabled = !isLoading
            )

            if (errorMessage != null) {
                Text(
                    text = errorMessage,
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
                    onGuardar(
                        nombre.trim(),
                        descripcion.trim()
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading &&
                        nombre.isNotBlank() &&
                        descripcion.isNotBlank()
            ) {

                if (isLoading) {
                    CircularProgressIndicator()
                } else {
                    Text("Guardar")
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
