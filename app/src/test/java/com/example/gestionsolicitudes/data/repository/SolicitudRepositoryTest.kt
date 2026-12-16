package com.example.gestionsolicitudes.data.repository

import com.example.gestionsolicitudes.data.remote.api.SolicitudApiService
import com.example.gestionsolicitudes.data.remote.dto.*
import com.example.gestionsolicitudes.model.*
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class SolicitudRepositoryTest {

    private lateinit var api: SolicitudApiService
    private lateinit var repository: SolicitudRepository

    private val respuesta = SolicitudResponse(
        id = "sol-1",
        codigo = "SOL-001",
        titulo = "Problema de conexión",
        descripcion = "No funciona internet",
        categoriaId = "cat-1",
        servicioId = "serv-1",
        clienteId = "cli-1",
        coordinadorId = "coord-1",
        tecnicoId = "tec-1",
        estado = EstadoSolicitud.EN_PROCESO,
        prioridad = Prioridad.ALTA,
        fechaCreacion = 1000L,
        fechaActualizacion = 2000L
    )

    @Before
    fun configurar() {
        api = mockk()
        repository = SolicitudRepository(api)
    }

    @Test
    fun crearSolicitud_deberiaEnviarRequestYRetornarModelo() = runTest {
        coEvery { api.crearSolicitud(any()) } returns respuesta

        val resultado = repository.crearSolicitud(
            "Problema de conexión",
            "No funciona internet",
            "cat-1",
            "serv-1"
        )

        assertEquals("sol-1", resultado.id)
        assertEquals("SOL-001", resultado.codigo)
        assertEquals("Problema de conexión", resultado.titulo)

        coVerify {
            api.crearSolicitud(
                SolicitudRequest(
                    titulo = "Problema de conexión",
                    descripcion = "No funciona internet",
                    categoriaId = "cat-1",
                    servicioId = "serv-1"
                )
            )
        }
    }

    @Test
    fun listarSolicitudes_deberiaRetornarListaDeModelos() = runTest {
        coEvery { api.listarSolicitudes() } returns listOf(respuesta)

        val resultado = repository.listarSolicitudes()

        assertEquals(1, resultado.size)
        assertEquals("sol-1", resultado.first().id)
        assertEquals("SOL-001", resultado.first().codigo)

        coVerify { api.listarSolicitudes() }
    }

    @Test
    fun obtenerSolicitud_deberiaRetornarSolicitudPorId() = runTest {
        coEvery { api.obtenerSolicitud("sol-1") } returns respuesta

        val resultado = repository.obtenerSolicitud("sol-1")

        assertEquals("sol-1", resultado.id)
        assertEquals("Problema de conexión", resultado.titulo)

        coVerify { api.obtenerSolicitud("sol-1") }
    }

    @Test
    fun obtenerSolicitudPorCodigo_deberiaRetornarSolicitud() = runTest {
        coEvery {
            api.obtenerSolicitudPorCodigo("SOL-001")
        } returns respuesta

        val resultado = repository.obtenerSolicitudPorCodigo("SOL-001")

        assertEquals("SOL-001", resultado.codigo)
        assertEquals("sol-1", resultado.id)

        coVerify { api.obtenerSolicitudPorCodigo("SOL-001") }
    }

    @Test
    fun listarHistorial_deberiaRetornarHistorialDeSolicitud() = runTest {
        val historial = listOf(
            Historial(
                id = "hist-1",
                solicitudId = "sol-1",
                usuarioId = "tec-1",
                comentario = "Solicitud revisada",
                estadoAnterior = EstadoSolicitud.ASIGNADA,
                estadoNuevo = EstadoSolicitud.EN_PROCESO,
                fecha = 3000L
            )
        )

        coEvery { api.listarHistorial("sol-1") } returns historial

        val resultado = repository.listarHistorial("sol-1")

        assertEquals(1, resultado.size)
        assertEquals("Solicitud revisada", resultado.first().comentario)
        assertEquals(EstadoSolicitud.EN_PROCESO, resultado.first().estadoNuevo)

        coVerify { api.listarHistorial("sol-1") }
    }

    @Test
    fun asignarTecnico_deberiaEnviarTecnicoYRetornarSolicitud() = runTest {
        coEvery {
            api.asignarTecnico("sol-1", any())
        } returns respuesta

        val resultado = repository.asignarTecnico("sol-1", "tec-1")

        assertEquals("sol-1", resultado.id)

        coVerify {
            api.asignarTecnico(
                "sol-1",
                AsignarTecnicoRequest(tecnicoId = "tec-1")
            )
        }
    }

    @Test
    fun actualizarPrioridad_deberiaEnviarNuevaPrioridad() = runTest {
        coEvery {
            api.actualizarPrioridad("sol-1", any())
        } returns respuesta

        val resultado = repository.actualizarPrioridad(
            "sol-1",
            Prioridad.URGENTE
        )

        assertEquals("sol-1", resultado.id)

        coVerify {
            api.actualizarPrioridad(
                "sol-1",
                ActualizarPrioridadRequest(
                    prioridad = Prioridad.URGENTE
                )
            )
        }
    }

    @Test
    fun actualizarEstado_deberiaEnviarEstadoYComentario() = runTest {
        coEvery {
            api.actualizarEstado("sol-1", any())
        } returns respuesta

        val resultado = repository.actualizarEstado(
            "sol-1",
            EstadoSolicitud.RESUELTA,
            "Problema solucionado"
        )

        assertEquals("sol-1", resultado.id)

        coVerify {
            api.actualizarEstado(
                "sol-1",
                ActualizarEstadoRequest(
                    estado = EstadoSolicitud.RESUELTA,
                    comentario = "Problema solucionado"
                )
            )
        }
    }

    @Test
    fun registrarAvance_deberiaEnviarComentario() = runTest {
        coEvery {
            api.registrarAvance("sol-1", any())
        } returns respuesta

        val resultado = repository.registrarAvance(
            "sol-1",
            "Se revisó la conexión"
        )

        assertEquals("sol-1", resultado.id)

        coVerify {
            api.registrarAvance(
                "sol-1",
                RegistrarAvanceRequest(
                    comentario = "Se revisó la conexión"
                )
            )
        }
    }

    @Test
    fun convertirRespuesta_deberiaUsarCeroCuandoLasFechasSonNulas() = runTest {
        val respuestaSinFechas = respuesta.copy(
            fechaCreacion = null,
            fechaActualizacion = null
        )

        coEvery {
            api.obtenerSolicitud("sol-1")
        } returns respuestaSinFechas

        val resultado = repository.obtenerSolicitud("sol-1")

        assertEquals(0L, resultado.fechaCreacion)
        assertEquals(0L, resultado.fechaActualizacion)
    }
}