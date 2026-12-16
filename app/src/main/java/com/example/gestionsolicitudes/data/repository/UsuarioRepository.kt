package com.example.gestionsolicitudes.data.repository

import com.example.gestionsolicitudes.data.remote.api.UsuarioApiService
import com.example.gestionsolicitudes.model.Rol
import com.example.gestionsolicitudes.model.Usuario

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
}