package com.example.gestionsolicitudes.security

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.firstOrNull

internal val Context.sessionDataStore by preferencesDataStore(
    name = "gestion_solicitudes_session"
)

class TokenManager(context: Context) {

    private val appContext = context.applicationContext

    companion object {
        private val TOKEN_KEY = stringPreferencesKey("jwt_token")
    }

    // Guardar el token JWT
    suspend fun guardarToken(token: String) {
        appContext.sessionDataStore.edit { preferences ->
            preferences[TOKEN_KEY] = token
        }
    }

    // Obtener el token JWT
    suspend fun obtenerToken(): String? {
        return appContext.sessionDataStore.data.map { preferences ->
            preferences[TOKEN_KEY]
        }.firstOrNull()
    }

    // Observar cambios del token
    val tokenFlow: Flow<String?> =
        appContext.sessionDataStore.data.map { preferences ->
            preferences[TOKEN_KEY]
        }

    // Eliminar el token al cerrar sesión
    suspend fun eliminarToken() {
        appContext.sessionDataStore.edit { preferences ->
            preferences.remove(TOKEN_KEY)
        }
    }
}