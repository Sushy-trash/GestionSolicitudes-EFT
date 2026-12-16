package com.example.gestionsolicitudes.data.repository

import com.example.gestionsolicitudes.data.remote.api.CatalogoApiService
import com.example.gestionsolicitudes.data.remote.dto.CatalogoRequest
import com.example.gestionsolicitudes.model.Categoria
import com.example.gestionsolicitudes.model.Servicio
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class CatalogoRepositoryTest {

    private val api = mockk<CatalogoApiService>()
    private val repository = CatalogoRepository(api)

    private val categoria = Categoria(
        id = "1",
        nombre = "Hardware",
        descripcion = "Problemas de equipos",
        activo = true
    )

    private val servicio = Servicio(
        id = "1",
        nombre = "Soporte técnico",
        descripcion = "Asistencia técnica",
        activo = true
    )

    // CATEGORÍAS

    @Test
    fun listarCategoriasDebeRetornarLista() = runTest {
        coEvery { api.listarCategorias() } returns listOf(categoria)

        val resultado = repository.listarCategorias()

        assertEquals(listOf(categoria), resultado)
    }

    @Test
    fun listarTodasLasCategoriasDebeRetornarLista() = runTest {
        coEvery { api.listarTodasLasCategorias() } returns listOf(categoria)

        val resultado = repository.listarTodasLasCategorias()

        assertEquals(listOf(categoria), resultado)
    }

    @Test
    fun obtenerCategoriaDebeRetornarCategoria() = runTest {
        coEvery { api.obtenerCategoria("1") } returns categoria

        val resultado = repository.obtenerCategoria("1")

        assertEquals(categoria, resultado)
    }

    @Test
    fun crearCategoriaDebeEnviarRequestCorrecto() = runTest {
        coEvery { api.crearCategoria(any()) } returns categoria

        val resultado = repository.crearCategoria(
            "Hardware",
            "Problemas de equipos"
        )

        assertEquals(categoria, resultado)

        coVerify {
            api.crearCategoria(
                CatalogoRequest(
                    nombre = "Hardware",
                    descripcion = "Problemas de equipos"
                )
            )
        }
    }

    @Test
    fun actualizarCategoriaDebeEnviarRequestCorrecto() = runTest {
        coEvery {
            api.actualizarCategoria("1", any())
        } returns categoria

        val resultado = repository.actualizarCategoria(
            "1",
            "Hardware",
            "Problemas de equipos"
        )

        assertEquals(categoria, resultado)

        coVerify {
            api.actualizarCategoria(
                "1",
                CatalogoRequest(
                    nombre = "Hardware",
                    descripcion = "Problemas de equipos"
                )
            )
        }
    }

    @Test
    fun eliminarCategoriaDebeLlamarApi() = runTest {
        coEvery { api.eliminarCategoria("1") } returns Unit

        repository.eliminarCategoria("1")

        coVerify(exactly = 1) {
            api.eliminarCategoria("1")
        }
    }

    @Test
    fun activarCategoriaDebeRetornarCategoria() = runTest {
        coEvery { api.activarCategoria("1") } returns categoria

        val resultado = repository.activarCategoria("1")

        assertEquals(categoria, resultado)
    }

    // SERVICIOS

    @Test
    fun listarServiciosDebeRetornarLista() = runTest {
        coEvery { api.listarServicios() } returns listOf(servicio)

        val resultado = repository.listarServicios()

        assertEquals(listOf(servicio), resultado)
    }

    @Test
    fun listarTodosLosServiciosDebeRetornarLista() = runTest {
        coEvery { api.listarTodosLosServicios() } returns listOf(servicio)

        val resultado = repository.listarTodosLosServicios()

        assertEquals(listOf(servicio), resultado)
    }

    @Test
    fun obtenerServicioDebeRetornarServicio() = runTest {
        coEvery { api.obtenerServicio("1") } returns servicio

        val resultado = repository.obtenerServicio("1")

        assertEquals(servicio, resultado)
    }

    @Test
    fun crearServicioDebeEnviarRequestCorrecto() = runTest {
        coEvery { api.crearServicio(any()) } returns servicio

        val resultado = repository.crearServicio(
            "Soporte técnico",
            "Asistencia técnica"
        )

        assertEquals(servicio, resultado)

        coVerify {
            api.crearServicio(
                CatalogoRequest(
                    nombre = "Soporte técnico",
                    descripcion = "Asistencia técnica"
                )
            )
        }
    }

    @Test
    fun actualizarServicioDebeEnviarRequestCorrecto() = runTest {
        coEvery {
            api.actualizarServicio("1", any())
        } returns servicio

        val resultado = repository.actualizarServicio(
            "1",
            "Soporte técnico",
            "Asistencia técnica"
        )

        assertEquals(servicio, resultado)

        coVerify {
            api.actualizarServicio(
                "1",
                CatalogoRequest(
                    nombre = "Soporte técnico",
                    descripcion = "Asistencia técnica"
                )
            )
        }
    }

    @Test
    fun eliminarServicioDebeLlamarApi() = runTest {
        coEvery { api.eliminarServicio("1") } returns Unit

        repository.eliminarServicio("1")

        coVerify(exactly = 1) {
            api.eliminarServicio("1")
        }
    }

    @Test
    fun activarServicioDebeRetornarServicio() = runTest {
        coEvery { api.activarServicio("1") } returns servicio

        val resultado = repository.activarServicio("1")

        assertEquals(servicio, resultado)
    }
}