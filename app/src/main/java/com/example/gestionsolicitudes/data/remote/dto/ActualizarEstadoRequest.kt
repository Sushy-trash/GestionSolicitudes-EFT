package com.example.gestionsolicitudes.data.remote.dto

import com.example.gestionsolicitudes.model.EstadoSolicitud

data class ActualizarEstadoRequest(
    val estado: EstadoSolicitud,
    val comentario: String? = null
)