package com.example.gestionsolicitudes.data.repository

import com.example.gestionsolicitudes.data.remote.api.UsuarioApiService
import com.example.gestionsolicitudes.model.Rol
import com.example.gestionsolicitudes.model.Usuario
import com.example.gestionsolicitudes.data.remote.dto.ActualizarPerfilRequest
import com.example.gestionsolicitudes.data.remote.dto.UsuarioResponse
class UsuarioRepository(
    private val api: UsuarioApiService
) {

    suspend fun listarTecnicos(): List<Usuario> {

        return api.listarTecnicos().map { response ->

            Usuario(
                id = response.id,
                nombre = response.nombre,
                apellido = response.apellido,
                correo = response.correo,
                telefono = response.telefono,
                rol = Rol.valueOf(response.rol),
                activo = response.activo
            )
        }
    }

    // OBTENER PERFIL

    suspend fun obtenerPerfil(): Usuario {
        return convertirUsuario(api.obtenerPerfil())
    }

    // ACTUALIZAR PERFIL

    suspend fun actualizarPerfil(
        nombre: String,
        apellido: String,
        telefono: String
    ): Usuario {

        val request = ActualizarPerfilRequest(
            nombre = nombre,
            apellido = apellido,
            telefono = telefono
        )

        return convertirUsuario(
            api.actualizarPerfil(request)
        )
    }

    // CONVERTIR RESPUESTA DEL BACKEND

    private fun convertirUsuario(
        response: UsuarioResponse
    ): Usuario {

        return Usuario(
            id = response.id,
            nombre = response.nombre,
            apellido = response.apellido,
            correo = response.correo,
            telefono = response.telefono,
            rol = Rol.valueOf(response.rol),
            activo = response.activo
        )
    }
}