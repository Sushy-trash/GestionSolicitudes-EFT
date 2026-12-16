package com.example.gestionsolicitudes.data.remote.dto

data class SolicitudRequest(
    val titulo: String,
    val descripcion: String,
    val categoriaId: String,
    val servicioId: String
)