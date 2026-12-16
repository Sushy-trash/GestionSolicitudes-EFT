package com.example.gestionsolicitudes.data.remote.api

import com.example.gestionsolicitudes.model.ExternalPost
import retrofit2.http.GET

interface ExternalApiService {

    @GET("posts")
    suspend fun obtenerPosts(): List<ExternalPost>
}