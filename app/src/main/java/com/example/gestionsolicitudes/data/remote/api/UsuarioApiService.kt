package com.example.gestionsolicitudes.data.remote.api

import com.example.gestionsolicitudes.data.remote.dto.UsuarioResponse
import com.example.gestionsolicitudes.data.remote.dto.ActualizarPerfilRequest

import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Body

interface UsuarioApiService {

    // LISTAR TÉCNICOS
    @GET("api/usuarios/tecnicos")
    suspend fun listarTecnicos(): List<UsuarioResponse>

    // OBTENER PERFIL DEL USUARIO AUTENTICADO
    @GET("api/usuarios/perfil")
    suspend fun obtenerPerfil(): UsuarioResponse

    // ACTUALIZAR PERFIL
    @PUT("api/usuarios/perfil")
    suspend fun actualizarPerfil(
        @Body request: ActualizarPerfilRequest
    ): UsuarioResponse
}