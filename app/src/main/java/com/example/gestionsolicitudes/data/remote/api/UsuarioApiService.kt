package com.example.gestionsolicitudes.data.remote.api

import com.example.gestionsolicitudes.data.remote.dto.UsuarioResponse
import com.example.gestionsolicitudes.data.remote.dto.ActualizarPerfilRequest

import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Body
import retrofit2.http.Path
import retrofit2.http.Query

interface UsuarioApiService {

    @GET("api/usuarios")
    suspend fun listarUsuarios(): List<UsuarioResponse>

    @GET("api/usuarios/{id}")
    suspend fun obtenerUsuario(
        @Path("id") id: String
    ): UsuarioResponse

    @PUT("api/usuarios/{id}/rol")
    suspend fun cambiarRol(
        @Path("id") id: String,
        @Query("rol") rol: String
    ): UsuarioResponse

    @GET("api/usuarios/tecnicos")
    suspend fun listarTecnicos(): List<UsuarioResponse>

    @GET("api/usuarios/perfil")
    suspend fun obtenerPerfil(): UsuarioResponse

    @PUT("api/usuarios/perfil")
    suspend fun actualizarPerfil(
        @Body request: ActualizarPerfilRequest
    ): UsuarioResponse
}