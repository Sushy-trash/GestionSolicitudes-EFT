package com.example.gestionsolicitudes.viewmodel

import com.example.gestionsolicitudes.data.repository.UsuarioRepository
import com.example.gestionsolicitudes.model.Rol
import com.example.gestionsolicitudes.model.Usuario
import io.mockk.coEvery
import io.mockk.coVerify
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

@OptIn(ExperimentalCoroutinesApi::class)
class UsuarioViewModelTest {

    private lateinit var repository: UsuarioRepository
    private lateinit var viewModel: UsuarioViewModel

    private val usuario = Usuario(
        id = "user-1",
        nombre = "Juan",
        apellido = "Pérez",
        correo = "juan@email.com",
        telefono = "912345678",
        rol = Rol.TECNICO,
        activo = true
    )

    @Before
    fun configurar() {
        Dispatchers.setMain(UnconfinedTestDispatcher())

        repository = mockk()
        viewModel = UsuarioViewModel(repository)
    }

    @After
    fun finalizar() {
        Dispatchers.resetMain()
    }

    @Test
    fun cargarTecnicos_deberiaActualizarListaCorrectamente() = runTest {
        coEvery {
            repository.listarTecnicos()
        } returns listOf(usuario)

        viewModel.cargarTecnicos()

        val estado = viewModel.uiState.value

        assertEquals(1, estado.tecnicos.size)
        assertEquals("Juan", estado.tecnicos.first().nombre)
        assertFalse(estado.isLoading)
        assertNull(estado.errorMessage)

        coVerify { repository.listarTecnicos() }
    }

    @Test
    fun cargarTecnicos_deberiaMostrarErrorCuandoFalla() = runTest {
        coEvery {
            repository.listarTecnicos()
        } throws Exception("Error al cargar técnicos")

        viewModel.cargarTecnicos()

        val estado = viewModel.uiState.value

        assertTrue(estado.tecnicos.isEmpty())
        assertFalse(estado.isLoading)
        assertEquals("Error al cargar técnicos", estado.errorMessage)
    }

    @Test
    fun cargarPerfil_deberiaGuardarDatosDelUsuario() = runTest {
        coEvery {
            repository.obtenerPerfil()
        } returns usuario

        viewModel.cargarPerfil()

        val estado = viewModel.uiState.value

        assertNotNull(estado.usuario)
        assertEquals("user-1", estado.usuario?.id)
        assertEquals("Juan", estado.usuario?.nombre)
        assertFalse(estado.isLoading)
        assertNull(estado.errorMessage)
    }

    @Test
    fun cargarPerfil_deberiaMostrarErrorCuandoFalla() = runTest {
        coEvery {
            repository.obtenerPerfil()
        } throws Exception("Error al obtener perfil")

        viewModel.cargarPerfil()

        val estado = viewModel.uiState.value

        assertNull(estado.usuario)
        assertFalse(estado.isLoading)
        assertEquals("Error al obtener perfil", estado.errorMessage)
    }

    @Test
    fun actualizarPerfil_deberiaGuardarDatosYMostrarExito() = runTest {
        val actualizado = usuario.copy(
            nombre = "Pedro",
            apellido = "González",
            telefono = "987654321"
        )

        coEvery {
            repository.actualizarPerfil(
                nombre = "Pedro",
                apellido = "González",
                telefono = "987654321"
            )
        } returns actualizado

        viewModel.actualizarPerfil(
            "Pedro",
            "González",
            "987654321"
        )

        val estado = viewModel.uiState.value

        assertEquals("Pedro", estado.usuario?.nombre)
        assertEquals("González", estado.usuario?.apellido)
        assertEquals("987654321", estado.usuario?.telefono)
        assertFalse(estado.isLoading)
        assertEquals(
            "Perfil actualizado correctamente.",
            estado.successMessage
        )
        assertNull(estado.errorMessage)
    }

    @Test
    fun actualizarPerfil_deberiaRechazarCamposVacios() {
        viewModel.actualizarPerfil(
            "",
            "Pérez",
            "912345678"
        )

        val estado = viewModel.uiState.value

        assertEquals(
            "Todos los campos son obligatorios.",
            estado.errorMessage
        )
        assertNull(estado.successMessage)

        coVerify(exactly = 0) {
            repository.actualizarPerfil(any(), any(), any())
        }
    }

    @Test
    fun actualizarPerfil_deberiaEliminarEspaciosDeLosCampos() = runTest {
        coEvery {
            repository.actualizarPerfil(
                nombre = "Pedro",
                apellido = "González",
                telefono = "987654321"
            )
        } returns usuario

        viewModel.actualizarPerfil(
            " Pedro ",
            " González ",
            " 987654321 "
        )

        coVerify {
            repository.actualizarPerfil(
                nombre = "Pedro",
                apellido = "González",
                telefono = "987654321"
            )
        }
    }

    @Test
    fun actualizarPerfil_deberiaMostrarErrorCuandoFalla() = runTest {
        coEvery {
            repository.actualizarPerfil(any(), any(), any())
        } throws Exception("No se pudo actualizar")

        viewModel.actualizarPerfil(
            "Pedro",
            "González",
            "987654321"
        )

        val estado = viewModel.uiState.value

        assertFalse(estado.isLoading)
        assertEquals("No se pudo actualizar", estado.errorMessage)
        assertNull(estado.successMessage)
    }

    @Test
    fun limpiarMensajes_deberiaEliminarMensajesDeErrorYExito() {
        viewModel.limpiarMensajes()

        val estado = viewModel.uiState.value

        assertNull(estado.errorMessage)
        assertNull(estado.successMessage)
    }
}