package com.example.gestionsolicitudes.model

data class Historial(
    val id: String = "",
    val solicitudId: String = "",
    val usuarioId: String = "",
    val comentario: String = "",
    val estadoAnterior: EstadoSolicitud? = null,
    val estadoNuevo: EstadoSolicitud? = null,
    val fecha: Long = 0L
)