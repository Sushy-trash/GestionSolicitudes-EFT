package com.example.gestionsolicitudes.data.remote

import com.example.gestionsolicitudes.security.AuthInterceptor
import com.example.gestionsolicitudes.utils.Constants
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.gestionsolicitudes.data.remote.api.AuthApiService
import com.example.gestionsolicitudes.data.remote.api.CatalogoApiService
import com.example.gestionsolicitudes.data.remote.api.SolicitudApiService
import com.example.gestionsolicitudes.data.remote.api.UsuarioApiService
import com.example.gestionsolicitudes.data.remote.api.EvidenciaApiService

import java.util.concurrent.TimeUnit

object RetrofitClient {

    private val loggingInterceptor =
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }

    private fun createClient(
        tokenProvider: (() -> String?)? = null
    ): OkHttpClient {

        return OkHttpClient.Builder().apply {

            connectTimeout(30, TimeUnit.SECONDS)
            readTimeout(45, TimeUnit.SECONDS)
            writeTimeout(30, TimeUnit.SECONDS)

            addInterceptor(loggingInterceptor)

            if (tokenProvider != null) {
                addInterceptor(AuthInterceptor(tokenProvider))
            }

        }.build()
    }

    private fun createRetrofit(
        baseUrl: String,
        tokenProvider: (() -> String?)? = null
    ): Retrofit {

        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(createClient(tokenProvider))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // Microservicio de autenticación
    fun authService(): AuthApiService {
        return createRetrofit(Constants.AUTH_BASE_URL)
            .create(AuthApiService::class.java)
    }

    // Servicio de usuarios con autenticación
    fun usuarioApiService(
        tokenProvider: () -> String?
    ): UsuarioApiService {
        return createRetrofit(
            Constants.AUTH_BASE_URL,
            tokenProvider
        ).create(UsuarioApiService::class.java)
    }

    // Microservicio de solicitudes
    fun solicitudesService(
        tokenProvider: () -> String?
    ): Retrofit {
        return createRetrofit(
            Constants.SOLICITUDES_BASE_URL,
            tokenProvider
        )
    }

    // Microservicio de catálogo
    fun catalogoService(
        tokenProvider: () -> String?
    ): Retrofit {
        return createRetrofit(
            Constants.CATALOGO_BASE_URL,
            tokenProvider
        )
    }

    fun catalogoApiService(
        tokenProvider: () -> String?
    ): CatalogoApiService {
        return catalogoService(tokenProvider)
            .create(CatalogoApiService::class.java)
    }

    fun solicitudApiService(
        tokenProvider: () -> String?
    ): SolicitudApiService {
        return solicitudesService(tokenProvider)
            .create(SolicitudApiService::class.java)
    }

    // Servicio de evidencias
    fun evidenciaApiService(
        tokenProvider: () -> String?
    ): EvidenciaApiService {
        return solicitudesService(tokenProvider)
            .create(EvidenciaApiService::class.java)
    }
}