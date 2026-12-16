package com.example.gestionsolicitudes.utils

object Constants {

    // Microservicios del backend mediante ADB Reverse

    const val AUTH_BASE_URL = "http://127.0.0.1:8081/"

    const val SOLICITUDES_BASE_URL = "http://127.0.0.1:8082/"

    const val CATALOGO_BASE_URL = "http://127.0.0.1:8083/"

    // Preferencias de sesión

    const val SESSION_PREFERENCES = "gestion_solicitudes_session"

    const val TOKEN_KEY = "jwt_token"

    const val USER_ID_KEY = "user_id"

    const val USER_ROLE_KEY = "user_role"
}