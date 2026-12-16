package com.example.gestionsolicitudes.data.repository

import com.example.gestionsolicitudes.data.remote.api.AuthApiService
import com.example.gestionsolicitudes.data.remote.dto.AuthResponse
import com.example.gestionsolicitudes.data.remote.dto.LoginRequest
import com.example.gestionsolicitudes.data.remote.dto.RegisterRequest
import com.example.gestionsolicitudes.data.remote.dto.UsuarioResponse
import com.example.gestionsolicitudes.security.SessionManager
import com.example.gestionsolicitudes.security.TokenManager
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class AuthRepositoryTest {

    private val authApiService = mockk<AuthApiService>()
    private val tokenManager = mockk<TokenManager>(relaxed = true)
    private val sessionManager = mockk<SessionManager>(relaxed = true)

    private val repository = AuthRepository(
        authApiService,
        tokenManager,
        sessionManager
    )

    private val respuestaPrueba = AuthResponse(
        token = "token_prueba",
        tipo = "Bearer",
        usuario = UsuarioResponse(
            id = "1",
            nombre = "Paula",
            apellido = "González",
            correo = "paula@gmail.com",
            telefono = "912345678",
            rol = "CLIENTE",
            activo = true
        )
    )

    @Test
    fun loginDebeGuardarTokenYSesion() = runTest {
        coEvery {
            authApiService.login(any<LoginRequest>())
        } returns respuestaPrueba

        val resultado = repository.login(
            "paula@gmail.com",
            "Password123"
        )

        assertEquals("token_prueba", resultado.token)

        coVerify(exactly = 1) {
            tokenManager.guardarToken("token_prueba")
        }

        coVerify(exactly = 1) {
            sessionManager.guardarSesion(
                userId = "1",
                nombre = "Paula González",
                correo = "paula@gmail.com",
                rol = "CLIENTE"
            )
        }
    }

    @Test
    fun registrarDebeGuardarTokenYSesion() = runTest {
        coEvery {
            authApiService.registrar(any<RegisterRequest>())
        } returns respuestaPrueba

        val resultado = repository.registrar(
            nombre = "Paula",
            apellido = "González",
            correo = "paula@gmail.com",
            telefono = "912345678",
            password = "Password123"
        )

        assertEquals("token_prueba", resultado.token)

        coVerify(exactly = 1) {
            tokenManager.guardarToken("token_prueba")
        }

        coVerify(exactly = 1) {
            sessionManager.guardarSesion(
                userId = "1",
                nombre = "Paula González",
                correo = "paula@gmail.com",
                rol = "CLIENTE"
            )
        }
    }

    @Test
    fun cerrarSesionDebeEliminarTokenYCerrarSesion() = runTest {
        repository.cerrarSesion()

        coVerify(exactly = 1) {
            tokenManager.eliminarToken()
        }

        coVerify(exactly = 1) {
            sessionManager.cerrarSesion()
        }
    }
}