package com.example.gestionsolicitudes.viewmodel

import com.example.gestionsolicitudes.data.remote.dto.AuthResponse
import com.example.gestionsolicitudes.data.remote.dto.UsuarioResponse
import com.example.gestionsolicitudes.data.repository.AuthRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class AuthViewModelTest {

    private lateinit var repository: AuthRepository
    private lateinit var viewModel: AuthViewModel

    private val respuesta = AuthResponse(
        token = "token-prueba",
        tipo = "Bearer",
        usuario = UsuarioResponse(
            id = "user-1",
            nombre = "Juan",
            apellido = "Pérez",
            correo = "juan@email.com",
            telefono = "912345678",
            rol = "CLIENTE",
            activo = true
        )
    )

    @Before
    fun configurar() {
        Dispatchers.setMain(UnconfinedTestDispatcher())

        repository = mockk()
        viewModel = AuthViewModel(repository)
    }

    @After
    fun finalizar() {
        Dispatchers.resetMain()
    }

    @Test
    fun login_deberiaAutenticarUsuarioCorrectamente() = runTest {
        coEvery {
            repository.login("juan@email.com", "12345678")
        } returns respuesta

        viewModel.login("juan@email.com", "12345678")

        val estado = viewModel.uiState.value

        assertTrue(estado.isAuthenticated)
        assertFalse(estado.isLoading)
        assertEquals("user-1", estado.userId)
        assertEquals("Juan Pérez", estado.userName)
        assertEquals("CLIENTE", estado.userRole)
        assertNull(estado.errorMessage)
    }

    @Test
    fun registrar_deberiaAutenticarUsuarioRegistrado() = runTest {
        coEvery {
            repository.registrar(
                nombre = "Juan",
                apellido = "Pérez",
                correo = "juan@email.com",
                telefono = "912345678",
                password = "12345678"
            )
        } returns respuesta

        viewModel.registrar(
            nombre = "Juan",
            apellido = "Pérez",
            correo = "juan@email.com",
            telefono = "912345678",
            password = "12345678"
        )

        val estado = viewModel.uiState.value

        assertTrue(estado.isAuthenticated)
        assertFalse(estado.isLoading)
        assertEquals("user-1", estado.userId)
        assertEquals("Juan Pérez", estado.userName)
        assertEquals("CLIENTE", estado.userRole)
        assertNull(estado.errorMessage)
    }

    @Test
    fun login_deberiaMostrarErrorCuandoNoHayConexion() = runTest {
        coEvery {
            repository.login(any(), any())
        } throws IOException()

        viewModel.login("juan@email.com", "12345678")

        val estado = viewModel.uiState.value

        assertFalse(estado.isAuthenticated)
        assertFalse(estado.isLoading)
        assertEquals(
            "No se pudo conectar con el servidor.",
            estado.errorMessage
        )
    }
}