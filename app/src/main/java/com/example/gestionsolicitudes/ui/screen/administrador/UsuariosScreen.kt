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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestionsolicitudes.model.Rol
import com.example.gestionsolicitudes.model.Usuario

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsuariosScreen(
    usuarios: List<Usuario>,
    isLoading: Boolean,
    errorMessage: String?,
    onSeleccionarUsuario: (String) -> Unit,
    onActualizar: () -> Unit,
    onVolver: () -> Unit
) {
    var busqueda by remember {
        mutableStateOf("")
    }

    var rolSeleccionado by remember {
        mutableStateOf<Rol?>(null)
    }

    val usuariosFiltrados = usuarios.filter { usuario ->

        val coincideBusqueda =
            usuario.nombre.contains(busqueda, ignoreCase = true) ||
                    usuario.apellido.contains(busqueda, ignoreCase = true) ||
                    usuario.correo.contains(busqueda, ignoreCase = true)

        val coincideRol =
            rolSeleccionado == null || usuario.rol == rolSeleccionado

        coincideBusqueda && coincideRol
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Gestión de usuarios")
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

            if (isLoading) {
                androidx.compose.material3.CircularProgressIndicator()
            }

            if (errorMessage != null) {

                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error
                )

                OutlinedButton(
                    onClick = onActualizar,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Reintentar")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Usuarios registrados: ${usuarios.size}",
                style = MaterialTheme.typography.titleLarge
            )

            OutlinedButton(
                onClick = onActualizar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Actualizar listado")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = busqueda,
                onValueChange = { busqueda = it },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Buscar usuario")
                },
                placeholder = {
                    Text("Nombre, apellido o correo")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Filtrar por rol",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = rolSeleccionado == null,
                        onClick = { rolSeleccionado = null },
                        label = { Text("Todos") }
                    )
                }

                items(Rol.entries.toList()) { rol ->
                    FilterChip(
                        selected = rolSeleccionado == rol,
                        onClick = { rolSeleccionado = rol },
                        label = {
                            Text(rol.name.replace("_", " "))
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Resultados: ${usuariosFiltrados.size}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (usuariosFiltrados.isEmpty()) {
                Text("No se encontraron usuarios.")
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = usuariosFiltrados,
                        key = { it.id }
                    ) { usuario ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSeleccionarUsuario(usuario.id)
                                }
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {

                                Text(
                                    text = "${usuario.nombre} ${usuario.apellido}",
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text("Correo: ${usuario.correo}")

                                Text(
                                    text = "Rol: ${
                                        usuario.rol.name.replace("_", " ")
                                    }"
                                )

                                Text(
                                    text = if (usuario.activo) {
                                        "Estado: Activo"
                                    } else {
                                        "Estado: Inactivo"
                                    },
                                    color = if (usuario.activo) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.error
                                    }
                                )

                                Text(
                                    text = "Ver usuario",
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}