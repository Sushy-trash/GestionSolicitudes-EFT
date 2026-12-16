package com.example.gestionsolicitudes.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.gestionsolicitudes.model.EstadoSolicitud
import com.example.gestionsolicitudes.model.Prioridad
import com.example.gestionsolicitudes.model.Solicitud

@Entity(tableName = "solicitudes")
data class SolicitudEntity(

    @PrimaryKey
    val id: String,

    val codigo: String,
    val titulo: String,
    val descripcion: String,
    val categoriaId: String,
    val servicioId: String,
    val clienteId: String,
    val coordinadorId: String?,
    val tecnicoId: String?,
    val estado: String,
    val prioridad: String,
    val fechaCreacion: Long,
    val fechaActualizacion: Long
)

// Convertir entidad a modelo
fun SolicitudEntity.toModel(): Solicitud {
    return Solicitud(
        id = id,
        codigo = codigo,
        titulo = titulo,
        descripcion = descripcion,
        categoriaId = categoriaId,
        servicioId = servicioId,
        clienteId = clienteId,
        coordinadorId = coordinadorId,
        tecnicoId = tecnicoId,
        estado = EstadoSolicitud.valueOf(estado),
        prioridad = Prioridad.valueOf(prioridad),
        fechaCreacion = fechaCreacion,
        fechaActualizacion = fechaActualizacion
    )
}

// Convertir modelo a entidad
fun Solicitud.toEntity(): SolicitudEntity {
    return SolicitudEntity(
        id = id,
        codigo = codigo,
        titulo = titulo,
        descripcion = descripcion,
        categoriaId = categoriaId,
        servicioId = servicioId,
        clienteId = clienteId,
        coordinadorId = coordinadorId,
        tecnicoId = tecnicoId,
        estado = estado.name,
        prioridad = prioridad.name,
        fechaCreacion = fechaCreacion,
        fechaActualizacion = fechaActualizacion
    )
}