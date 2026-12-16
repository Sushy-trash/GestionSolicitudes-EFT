package com.example.gestionsolicitudes.data.repository

import com.example.gestionsolicitudes.data.remote.api.ExternalApiService
import com.example.gestionsolicitudes.model.ExternalPost

class ExternalRepository(
    private val api: ExternalApiService
) {

    suspend fun obtenerPosts(): List<ExternalPost> {
        return api.obtenerPosts()
    }
}