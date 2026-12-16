package com.example.gestionsolicitudes.data.remote.api

import com.example.gestionsolicitudes.data.remote.dto.AuthResponse
import com.example.gestionsolicitudes.data.remote.dto.LoginRequest
import com.example.gestionsolicitudes.data.remote.dto.RegisterRequest
import com.example.gestionsolicitudes.data.remote.dto.RecuperarPasswordRequest
import com.example.gestionsolicitudes.data.remote.dto.RestablecerPasswordRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {

    @POST("api/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): AuthResponse

    @POST("api/auth/register")
    suspend fun registrar(
        @Body request: RegisterRequest
    ): AuthResponse

    @POST("api/auth/recuperar-password")
    suspend fun recuperarPassword(
        @Body request: RecuperarPasswordRequest
    ): Map<String, String>

    @POST("api/auth/restablecer-password")
    suspend fun restablecerPassword(
        @Body request: RestablecerPasswordRequest
    ): Map<String, String>
}