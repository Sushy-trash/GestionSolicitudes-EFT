package com.example.gestionsolicitudes.data.remote.api

import com.example.gestionsolicitudes.data.remote.dto.SolicitudRequest
import com.example.gestionsolicitudes.data.remote.dto.SolicitudResponse
import com.example.gestionsolicitudes.data.remote.dto.AsignarTecnicoRequest
import com.example.gestionsolicitudes.data.remote.dto.ActualizarEstadoRequest
import com.example.gestionsolicitudes.data.remote.dto.ActualizarPrioridadRequest
import com.example.gestionsolicitudes.data.remote.dto.RegistrarAvanceRequest
import com.example.gestionsolicitudes.model.Historial

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PATCH
import retrofit2.http.Path

interface SolicitudApiService {

    // CREAR SOLICITUD
    @POST("api/solicitudes")
    suspend fun crearSolicitud(
        @Body request: SolicitudRequest
    ): SolicitudResponse

    // LISTAR SOLICITUDES
    @GET("api/solicitudes")
    suspend fun listarSolicitudes(): List<SolicitudResponse>

    // OBTENER SOLICITUD POR ID
    @GET("api/solicitudes/{id}")
    suspend fun obtenerSolicitud(
        @Path("id") id: String
    ): SolicitudResponse

    // BUSCAR SOLICITUD POR CÓDIGO
    @GET("api/solicitudes/codigo/{codigo}")
    suspend fun obtenerSolicitudPorCodigo(
        @Path("codigo") codigo: String
    ): SolicitudResponse

    // ASIGNAR TÉCNICO
    @PATCH("api/solicitudes/{id}/asignar")
    suspend fun asignarTecnico(
        @Path("id") id: String,
        @Body request: AsignarTecnicoRequest
    ): SolicitudResponse

    // ACTUALIZAR PRIORIDAD
    @PATCH("api/solicitudes/{id}/prioridad")
    suspend fun actualizarPrioridad(
        @Path("id") id: String,
        @Body request: ActualizarPrioridadRequest
    ): SolicitudResponse

    // ACTUALIZAR ESTADO
    @PATCH("api/solicitudes/{id}/estado")
    suspend fun actualizarEstado(
        @Path("id") id: String,
        @Body request: ActualizarEstadoRequest
    ): SolicitudResponse

    // REGISTRAR AVANCE
    @POST("api/solicitudes/{id}/avances")
    suspend fun registrarAvance(
        @Path("id") id: String,
        @Body request: RegistrarAvanceRequest
    ): SolicitudResponse

    // CONSULTAR HISTORIAL DE UNA SOLICITUD
    @GET("api/solicitudes/{solicitudId}/historial")
    suspend fun listarHistorial(
        @Path("solicitudId") solicitudId: String
    ): List<Historial>
}