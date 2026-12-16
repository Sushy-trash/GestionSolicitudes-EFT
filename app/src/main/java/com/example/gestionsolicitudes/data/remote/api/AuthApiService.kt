package com.example.gestionsolicitudes.data.remote.api

import com.example.gestionsolicitudes.data.remote.dto.AuthResponse
import com.example.gestionsolicitudes.data.remote.dto.LoginRequest
import com.example.gestionsolicitudes.data.remote.dto.RegisterRequest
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
}