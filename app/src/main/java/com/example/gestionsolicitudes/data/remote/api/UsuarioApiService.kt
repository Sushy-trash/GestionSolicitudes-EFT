package com.example.gestionsolicitudes.data.remote.api

import com.example.gestionsolicitudes.data.remote.dto.UsuarioResponse
import retrofit2.http.GET

interface UsuarioApiService {

    @GET("api/usuarios/tecnicos")
    suspend fun listarTecnicos(): List<UsuarioResponse>
}