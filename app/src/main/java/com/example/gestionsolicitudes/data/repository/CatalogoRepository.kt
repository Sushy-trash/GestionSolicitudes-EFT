package com.example.gestionsolicitudes.data.repository

import com.example.gestionsolicitudes.data.remote.api.CatalogoApiService
import com.example.gestionsolicitudes.data.remote.dto.CatalogoRequest
import com.example.gestionsolicitudes.model.Categoria
import com.example.gestionsolicitudes.model.Servicio

class CatalogoRepository(
    private val api: CatalogoApiService
) {

    // -------------------------
    // CATEGORÍAS
    // -------------------------

    suspend fun listarCategorias(): List<Categoria> {
        return api.listarCategorias()
    }

    suspend fun listarTodasLasCategorias(): List<Categoria> {
        return api.listarTodasLasCategorias()
    }

    suspend fun obtenerCategoria(id: String): Categoria {
        return api.obtenerCategoria(id)
    }

    suspend fun crearCategoria(
        nombre: String,
        descripcion: String
    ): Categoria {
        val request = CatalogoRequest(
            nombre = nombre,
            descripcion = descripcion
        )

        return api.crearCategoria(request)
    }

    suspend fun actualizarCategoria(
        id: String,
        nombre: String,
        descripcion: String
    ): Categoria {
        val request = CatalogoRequest(
            nombre = nombre,
            descripcion = descripcion
        )

        return api.actualizarCategoria(id, request)
    }

    suspend fun eliminarCategoria(id: String) {
        api.eliminarCategoria(id)
    }

    suspend fun activarCategoria(id: String): Categoria {
        return api.activarCategoria(id)
    }


    // -------------------------
    // SERVICIOS
    // -------------------------

    suspend fun listarServicios(): List<Servicio> {
        return api.listarServicios()
    }

    suspend fun listarTodosLosServicios(): List<Servicio> {
        return api.listarTodosLosServicios()
    }

    suspend fun obtenerServicio(id: String): Servicio {
        return api.obtenerServicio(id)
    }

    suspend fun crearServicio(
        nombre: String,
        descripcion: String
    ): Servicio {
        val request = CatalogoRequest(
            nombre = nombre,
            descripcion = descripcion
        )

        return api.crearServicio(request)
    }

    suspend fun actualizarServicio(
        id: String,
        nombre: String,
        descripcion: String
    ): Servicio {
        val request = CatalogoRequest(
            nombre = nombre,
            descripcion = descripcion
        )

        return api.actualizarServicio(id, request)
    }

    suspend fun eliminarServicio(id: String) {
        api.eliminarServicio(id)
    }

    suspend fun activarServicio(id: String): Servicio {
        return api.activarServicio(id)
    }
}