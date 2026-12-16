package com.example.gestionsolicitudes.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.gestionsolicitudes.model.EstadoSolicitud
import com.example.gestionsolicitudes.model.Historial

@Entity(
    tableName = "historial",
    indices = [Index(value = ["solicitudId"])]
)
data class HistorialEntity(

    @PrimaryKey
    val id: String,

    val solicitudId: String,
    val usuarioId: String,
    val comentario: String,
    val estadoAnterior: String?,
    val estadoNuevo: String?,
    val fecha: Long
)

// Convertir entidad a modelo
fun HistorialEntity.toModel(): Historial {
    return Historial(
        id = id,
        solicitudId = solicitudId,
        usuarioId = usuarioId,
        comentario = comentario,
        estadoAnterior = estadoAnterior?.let {
            EstadoSolicitud.valueOf(it)
        },
        estadoNuevo = estadoNuevo?.let {
            EstadoSolicitud.valueOf(it)
        },
        fecha = fecha
    )
}

// Convertir modelo a entidad
fun Historial.toEntity(): HistorialEntity {
    return HistorialEntity(
        id = id,
        solicitudId = solicitudId,
        usuarioId = usuarioId,
        comentario = comentario,
        estadoAnterior = estadoAnterior?.name,
        estadoNuevo = estadoNuevo?.name,
        fecha = fecha
    )
}