package com.example.gestionsolicitudes.security

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SessionManager(context: Context) {

    private val appContext = context.applicationContext

    companion object {
        private val USER_ID_KEY = stringPreferencesKey("user_id")
        private val USER_NAME_KEY = stringPreferencesKey("user_name")
        private val USER_EMAIL_KEY = stringPreferencesKey("user_email")
        private val USER_ROLE_KEY = stringPreferencesKey("user_role")
    }

    // Guardar información del usuario
    suspend fun guardarSesion(
        userId: String,
        nombre: String,
        correo: String,
        rol: String
    ) {
        appContext.sessionDataStore.edit { preferences ->

            preferences[USER_ID_KEY] = userId
            preferences[USER_NAME_KEY] = nombre
            preferences[USER_EMAIL_KEY] = correo
            preferences[USER_ROLE_KEY] = rol

        }
    }

    // Obtener información de la sesión
    val userId: Flow<String?> =
        appContext.sessionDataStore.data.map {
            it[USER_ID_KEY]
        }

    val nombre: Flow<String?> =
        appContext.sessionDataStore.data.map {
            it[USER_NAME_KEY]
        }

    val correo: Flow<String?> =
        appContext.sessionDataStore.data.map {
            it[USER_EMAIL_KEY]
        }

    val rol: Flow<String?> =
        appContext.sessionDataStore.data.map {
            it[USER_ROLE_KEY]
        }

    // Cerrar sesión y eliminar los datos del usuario
    suspend fun cerrarSesion() {
        appContext.sessionDataStore.edit { preferences ->

            preferences.remove(USER_ID_KEY)
            preferences.remove(USER_NAME_KEY)
            preferences.remove(USER_EMAIL_KEY)
            preferences.remove(USER_ROLE_KEY)

        }
    }
}