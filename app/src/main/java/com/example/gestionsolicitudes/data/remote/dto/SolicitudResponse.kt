package com.example.gestionsolicitudes.data.remote.dto

import com.example.gestionsolicitudes.model.EstadoSolicitud
import com.example.gestionsolicitudes.model.Prioridad

data class SolicitudResponse(
    val id: String,
    val codigo: String,
    val titulo: String,
    val descripcion: String,
    val categoriaId: String,
    val servicioId: String,
    val clienteId: String,
    val coordinadorId: String?,
    val tecnicoId: String?,
    val estado: EstadoSolicitud,
    val prioridad: Prioridad,
    val fechaCreacion: Long?,
    val fechaActualizacion: Long?
)