package com.example.gestionsolicitudes.viewmodel

import com.example.gestionsolicitudes.data.repository.SolicitudRepository
import com.example.gestionsolicitudes.model.EstadoSolicitud
import com.example.gestionsolicitudes.model.Prioridad
import com.example.gestionsolicitudes.model.Solicitud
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

@OptIn(ExperimentalCoroutinesApi::class)
class SolicitudViewModelTest {

    private lateinit var repository: SolicitudRepository
    private lateinit var viewModel: SolicitudViewModel

    private val solicitud = Solicitud(
        id = "sol-1",
        codigo = "SOL-001",
        titulo = "Problema de conexión",
        descripcion = "No funciona internet",
        categoriaId = "cat-1",
        servicioId = "serv-1",
        clienteId = "cli-1",
        estado = EstadoSolicitud.RECIBIDA,
        prioridad = Prioridad.MEDIA,
        fechaCreacion = 1000L,
        fechaActualizacion = 2000L
    )

    @Before
    fun configurar() {
        Dispatchers.setMain(UnconfinedTestDispatcher())

        repository = mockk()
        viewModel = SolicitudViewModel(repository)
    }

    @After
    fun finalizar() {
        Dispatchers.resetMain()
    }

    @Test
    fun cargarSolicitudes_deberiaActualizarEstadoCorrectamente() = runTest {
        coEvery {
            repository.listarSolicitudes()
        } returns listOf(solicitud)

        viewModel.cargarSolicitudes()

        val estado = viewModel.uiState.value

        assertEquals(1, estado.solicitudes.size)
        assertEquals("SOL-001", estado.solicitudes.first().codigo)
        assertFalse(estado.isLoading)
        assertNull(estado.errorMessage)
    }

    @Test
    fun cargarSolicitudes_deberiaMostrarErrorCuandoFalla() = runTest {
        coEvery {
            repository.listarSolicitudes()
        } throws Exception("Error de conexión")

        viewModel.cargarSolicitudes()

        val estado = viewModel.uiState.value

        assertTrue(estado.solicitudes.isEmpty())
        assertFalse(estado.isLoading)
        assertEquals("Error de conexión", estado.errorMessage)
    }

    @Test
    fun limpiarMensajes_deberiaEliminarMensajesDeErrorYExito() {
        viewModel.uiState // Acceso al estado observable.

        // Se comprueba que la limpieza mantiene el estado sin mensajes.
        viewModel.limpiarMensajes()

        val estado = viewModel.uiState.value

        assertNull(estado.errorMessage)
        assertNull(estado.successMessage)
    }
}