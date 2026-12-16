package com.example.gestionsolicitudes.ui.screen.administrador

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestionsolicitudes.model.Categoria
import com.example.gestionsolicitudes.model.EstadoSolicitud
import com.example.gestionsolicitudes.model.Rol
import com.example.gestionsolicitudes.model.Servicio
import com.example.gestionsolicitudes.model.Solicitud
import com.example.gestionsolicitudes.model.Usuario

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResumenGeneralScreen(
    solicitudes: List<Solicitud>,
    usuarios: List<Usuario>,
    categorias: List<Categoria>,
    servicios: List<Servicio>,
    onVolver: () -> Unit
) {
    val solicitudesPendientes = solicitudes.count {
        it.estado == EstadoSolicitud.RECIBIDA ||
                it.estado == EstadoSolicitud.EN_REVISION ||
                it.estado == EstadoSolicitud.ASIGNADA ||
                it.estado == EstadoSolicitud.PENDIENTE_DE_INFORMACION
    }

    val solicitudesEnProceso = solicitudes.count {
        it.estado == EstadoSolicitud.EN_PROCESO
    }

    val solicitudesResueltas = solicitudes.count {
        it.estado == EstadoSolicitud.RESUELTA ||
                it.estado == EstadoSolicitud.CERRADA
    }

    val solicitudesCanceladas = solicitudes.count {
        it.estado == EstadoSolicitud.CANCELADA
    }

    val usuariosActivos = usuarios.count {
        it.activo
    }

    val tecnicosActivos = usuarios.count {
        it.rol == Rol.TECNICO && it.activo
    }

    val categoriasActivas = categorias.count {
        it.activo
    }

    val serviciosActivos = servicios.count {
        it.activo
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Resumen general")
                }
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {
                OutlinedButton(
                    onClick = onVolver,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Volver al panel")
                }
            }

            item {
                Text(
                    text = "Indicadores del sistema",
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            item {
                Text(
                    text = "Solicitudes",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TarjetaResumen(
                        titulo = "Total",
                        cantidad = solicitudes.size,
                        modifier = Modifier.weight(1f)
                    )

                    TarjetaResumen(
                        titulo = "Pendientes",
                        cantidad = solicitudesPendientes,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TarjetaResumen(
                        titulo = "En proceso",
                        cantidad = solicitudesEnProceso,
                        modifier = Modifier.weight(1f)
                    )

                    TarjetaResumen(
                        titulo = "Resueltas",
                        cantidad = solicitudesResueltas,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                TarjetaResumen(
                    titulo = "Canceladas",
                    cantidad = solicitudesCanceladas,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Usuarios",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TarjetaResumen(
                        titulo = "Registrados",
                        cantidad = usuarios.size,
                        modifier = Modifier.weight(1f)
                    )

                    TarjetaResumen(
                        titulo = "Activos",
                        cantidad = usuariosActivos,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                TarjetaResumen(
                    titulo = "Técnicos activos",
                    cantidad = tecnicosActivos,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Catálogos",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TarjetaResumen(
                        titulo = "Categorías activas",
                        cantidad = categoriasActivas,
                        modifier = Modifier.weight(1f)
                    )

                    TarjetaResumen(
                        titulo = "Servicios activos",
                        cantidad = serviciosActivos,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun TarjetaResumen(
    titulo: String,
    cantidad: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = cantidad.toString(),
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}