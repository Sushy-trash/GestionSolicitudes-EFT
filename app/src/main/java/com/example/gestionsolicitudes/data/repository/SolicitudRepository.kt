package com.example.gestionsolicitudes.data.repository

import com.example.gestionsolicitudes.data.remote.api.SolicitudApiService
import com.example.gestionsolicitudes.data.remote.dto.SolicitudRequest
import com.example.gestionsolicitudes.data.remote.dto.AsignarTecnicoRequest
import com.example.gestionsolicitudes.data.remote.dto.ActualizarEstadoRequest
import com.example.gestionsolicitudes.data.remote.dto.ActualizarPrioridadRequest
import com.example.gestionsolicitudes.data.remote.dto.RegistrarAvanceRequest
import com.example.gestionsolicitudes.data.remote.dto.SolicitudResponse
import com.example.gestionsolicitudes.model.Solicitud
import com.example.gestionsolicitudes.model.Historial

class SolicitudRepository(
    private val api: SolicitudApiService
) {

    // -------------------------
    // CREAR SOLICITUD
    // -------------------------

    suspend fun crearSolicitud(
        titulo: String,
        descripcion: String,
        categoriaId: String,
        servicioId: String
    ): Solicitud {

        val request = SolicitudRequest(
            titulo = titulo,
            descripcion = descripcion,
            categoriaId = categoriaId,
            servicioId = servicioId
        )

        return api.crearSolicitud(request).toModel()
    }


    // -------------------------
    // CONSULTAR SOLICITUDES
    // -------------------------

    suspend fun listarSolicitudes(): List<Solicitud> {
        return api.listarSolicitudes().map { it.toModel() }
    }

    suspend fun obtenerSolicitud(id: String): Solicitud {
        return api.obtenerSolicitud(id).toModel()
    }

    suspend fun obtenerSolicitudPorCodigo(
        codigo: String
    ): Solicitud {
        return api.obtenerSolicitudPorCodigo(codigo).toModel()
    }

    // -------------------------
    // CONSULTAR HISTORIAL
    // -------------------------

    suspend fun listarHistorial(
        solicitudId: String
    ): List<Historial> {
        return api.listarHistorial(solicitudId)
    }


    // -------------------------
    // ASIGNAR TÉCNICO
    // -------------------------

    suspend fun asignarTecnico(
        id: String,
        tecnicoId: String
    ): Solicitud {

        val request = AsignarTecnicoRequest(
            tecnicoId = tecnicoId
        )

        return api.asignarTecnico(id, request).toModel()
    }


    // -------------------------
    // ACTUALIZAR PRIORIDAD
    // -------------------------

    suspend fun actualizarPrioridad(
        id: String,
        prioridad: com.example.gestionsolicitudes.model.Prioridad
    ): Solicitud {

        val request = ActualizarPrioridadRequest(
            prioridad = prioridad
        )

        return api.actualizarPrioridad(id, request).toModel()
    }


    // -------------------------
    // ACTUALIZAR ESTADO
    // -------------------------

    suspend fun actualizarEstado(
        id: String,
        estado: com.example.gestionsolicitudes.model.EstadoSolicitud,
        comentario: String? = null
    ): Solicitud {

        val request = ActualizarEstadoRequest(
            estado = estado,
            comentario = comentario
        )

        return api.actualizarEstado(id, request).toModel()
    }


    // -------------------------
    // REGISTRAR AVANCE
    // -------------------------

    suspend fun registrarAvance(
        id: String,
        comentario: String
    ): Solicitud {

        val request = RegistrarAvanceRequest(
            comentario = comentario
        )

        return api.registrarAvance(id, request).toModel()
    }


    // -------------------------
    // CONVERTIR DTO A MODELO
    // -------------------------

    private fun SolicitudResponse.toModel(): Solicitud {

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
            estado = estado,
            prioridad = prioridad,
            fechaCreacion = fechaCreacion ?: 0L,
            fechaActualizacion = fechaActualizacion ?: 0L
        )
    }
}