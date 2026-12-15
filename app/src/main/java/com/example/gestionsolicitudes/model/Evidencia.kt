package com.example.gestionsolicitudes.model

data class Evidencia(
    val id: String = "",
    val solicitudId: String = "",
    val usuarioId: String = "",
    val nombreArchivo: String = "",
    val url: String = "",
    val descripcion: String = "",
    val fecha: Long = 0L
)