package com.example.gestionsolicitudes.data.repository

import com.example.gestionsolicitudes.data.remote.api.UsuarioApiService
import com.example.gestionsolicitudes.data.remote.dto.ActualizarPerfilRequest
import com.example.gestionsolicitudes.data.remote.dto.UsuarioResponse
import com.example.gestionsolicitudes.model.Rol
import com.example.gestionsolicitudes.model.Usuario

class UsuarioRepository(
    private val api: UsuarioApiService
) {

    suspend fun listarUsuarios(): List<Usuario> {
        return api.listarUsuarios().map { convertirUsuario(it) }
    }

    suspend fun obtenerUsuario(id: String): Usuario {
        return convertirUsuario(api.obtenerUsuario(id))
    }

    suspend fun cambiarRol(
        id: String,
        rol: Rol
    ): Usuario {
        return convertirUsuario(
            api.cambiarRol(id, rol.name)
        )
    }

    suspend fun listarTecnicos(): List<Usuario> {
        return api.listarTecnicos().map {
            convertirUsuario(it)
        }
    }

    suspend fun obtenerPerfil(): Usuario {
        return convertirUsuario(api.obtenerPerfil())
    }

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