package com.example.gestionsolicitudes.data.repository

import com.example.gestionsolicitudes.data.remote.api.AuthApiService
import com.example.gestionsolicitudes.data.remote.dto.AuthResponse
import com.example.gestionsolicitudes.data.remote.dto.LoginRequest
import com.example.gestionsolicitudes.data.remote.dto.RegisterRequest
import com.example.gestionsolicitudes.data.remote.dto.RecuperarPasswordRequest
import com.example.gestionsolicitudes.data.remote.dto.RestablecerPasswordRequest
import com.example.gestionsolicitudes.security.SessionManager
import com.example.gestionsolicitudes.security.TokenManager

class AuthRepository(
    private val authApiService: AuthApiService,
    private val tokenManager: TokenManager,
    private val sessionManager: SessionManager
) {

    suspend fun login(
        correo: String,
        password: String
    ): AuthResponse {

        val response = authApiService.login(
            LoginRequest(correo, password)
        )

        guardarDatosSesion(response)

        return response
    }

    suspend fun registrar(
        nombre: String,
        apellido: String,
        correo: String,
        telefono: String,
        password: String
    ): AuthResponse {

        val response = authApiService.registrar(
            RegisterRequest(
                nombre = nombre,
                apellido = apellido,
                correo = correo,
                telefono = telefono,
                password = password
            )
        )

        guardarDatosSesion(response)

        return response
    }

    suspend fun recuperarPassword(
        correo: String
    ): String {

        val response = authApiService.recuperarPassword(
            RecuperarPasswordRequest(correo)
        )

        return response["mensaje"]
            ?: "Si existe una cuenta activa, se iniciará la recuperación."
    }

    suspend fun restablecerPassword(
        token: String,
        nuevaPassword: String
    ): String {

        val response = authApiService.restablecerPassword(
            RestablecerPasswordRequest(
                token = token,
                nuevaPassword = nuevaPassword
            )
        )

        return response["mensaje"]
            ?: "Contraseña actualizada correctamente."
    }

    private suspend fun guardarDatosSesion(response: AuthResponse) {

        tokenManager.guardarToken(response.token)

        sessionManager.guardarSesion(
            userId = response.usuario.id,
            nombre = "${response.usuario.nombre} ${response.usuario.apellido}",
            correo = response.usuario.correo,
            rol = response.usuario.rol
        )
    }

    suspend fun cerrarSesion() {
        tokenManager.eliminarToken()
        sessionManager.cerrarSesion()
    }
}