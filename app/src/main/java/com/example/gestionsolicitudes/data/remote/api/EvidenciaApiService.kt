package com.example.gestionsolicitudes.data.remote.api

import com.example.gestionsolicitudes.model.Evidencia
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.POST
import retrofit2.http.Streaming

interface EvidenciaApiService {

    // REGISTRAR EVIDENCIA
    @Multipart
    @POST("api/solicitudes/{solicitudId}/evidencias")
    suspend fun registrar(
        @Path("solicitudId") solicitudId: String,
        @Part archivo: MultipartBody.Part,
        @Part("descripcion") descripcion: RequestBody
    ): Evidencia

    // LISTAR EVIDENCIAS
    @GET("api/solicitudes/{solicitudId}/evidencias")
    suspend fun listar(
        @Path("solicitudId") solicitudId: String
    ): List<Evidencia>

    // OBTENER EVIDENCIA POR ID
    @GET("api/solicitudes/{solicitudId}/evidencias/{evidenciaId}")
    suspend fun obtenerPorId(
        @Path("solicitudId") solicitudId: String,
        @Path("evidenciaId") evidenciaId: String
    ): Evidencia

    // DESCARGAR ARCHIVO
    @Streaming
    @GET("api/solicitudes/{solicitudId}/evidencias/{evidenciaId}/archivo")
    suspend fun descargar(
        @Path("solicitudId") solicitudId: String,
        @Path("evidenciaId") evidenciaId: String
    ): Response<ResponseBody>
}