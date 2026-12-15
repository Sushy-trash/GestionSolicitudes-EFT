package com.example.gestionsolicitudes.model

data class Solicitud(
    val id: String = "",
    val codigo: String = "",
    val titulo: String = "",
    val descripcion: String = "",
    val categoriaId: String = "",
    val servicioId: String = "",
    val clienteId: String = "",
    val coordinadorId: String? = null,
    val tecnicoId: String? = null,
    val estado: EstadoSolicitud = EstadoSolicitud.RECIBIDA,
    val prioridad: Prioridad = Prioridad.MEDIA,
    val fechaCreacion: Long = 0L,
    val fechaActualizacion: Long = 0L
)