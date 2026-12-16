package com.example.gestionsolicitudes.data.repository

import com.example.gestionsolicitudes.data.remote.api.EvidenciaApiService
import com.example.gestionsolicitudes.model.Evidencia
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Response

class EvidenciaRepository(
    private val api: EvidenciaApiService
) {

    // REGISTRAR EVIDENCIA
    suspend fun registrar(
        solicitudId: String,
        archivo: MultipartBody.Part,
        descripcion: RequestBody
    ): Evidencia {
        return api.registrar(
            solicitudId,
            archivo,
            descripcion
        )
    }

    // LISTAR EVIDENCIAS
    suspend fun listar(
        solicitudId: String
    ): List<Evidencia> {
        return api.listar(solicitudId)
    }

    // OBTENER EVIDENCIA POR ID
    suspend fun obtenerPorId(
        solicitudId: String,
        evidenciaId: String
    ): Evidencia {
        return api.obtenerPorId(
            solicitudId,
            evidenciaId
        )
    }

    // DESCARGAR ARCHIVO
    suspend fun descargar(
        solicitudId: String,
        evidenciaId: String
    ): Response<ResponseBody> {
        return api.descargar(
            solicitudId,
            evidenciaId
        )
    }
}