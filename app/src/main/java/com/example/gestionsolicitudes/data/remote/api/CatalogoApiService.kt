package com.example.gestionsolicitudes.data.remote.api

import com.example.gestionsolicitudes.data.remote.dto.CatalogoRequest
import com.example.gestionsolicitudes.model.Categoria
import com.example.gestionsolicitudes.model.Servicio

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.PATCH
import retrofit2.http.Path

interface CatalogoApiService {

    // CATEGORÍAS

    @GET("api/categorias")
    suspend fun listarCategorias(): List<Categoria>

    @GET("api/categorias/todas")
    suspend fun listarTodasLasCategorias(): List<Categoria>

    @GET("api/categorias/{id}")
    suspend fun obtenerCategoria(
        @Path("id") id: String
    ): Categoria

    @POST("api/categorias")
    suspend fun crearCategoria(
        @Body request: CatalogoRequest
    ): Categoria

    @PUT("api/categorias/{id}")
    suspend fun actualizarCategoria(
        @Path("id") id: String,
        @Body request: CatalogoRequest
    ): Categoria

    @DELETE("api/categorias/{id}")
    suspend fun eliminarCategoria(
        @Path("id") id: String
    )

    @PATCH("api/categorias/{id}/activar")
    suspend fun activarCategoria(
        @Path("id") id: String
    ): Categoria


    // SERVICIOS

    @GET("api/servicios")
    suspend fun listarServicios(): List<Servicio>

    @GET("api/servicios/todos")
    suspend fun listarTodosLosServicios(): List<Servicio>

    @GET("api/servicios/{id}")
    suspend fun obtenerServicio(
        @Path("id") id: String
    ): Servicio

    @POST("api/servicios")
    suspend fun crearServicio(
        @Body request: CatalogoRequest
    ): Servicio

    @PUT("api/servicios/{id}")
    suspend fun actualizarServicio(
        @Path("id") id: String,
        @Body request: CatalogoRequest
    ): Servicio

    @DELETE("api/servicios/{id}")
    suspend fun eliminarServicio(
        @Path("id") id: String
    )

    @PATCH("api/servicios/{id}/activar")
    suspend fun activarServicio(
        @Path("id") id: String
    ): Servicio
}