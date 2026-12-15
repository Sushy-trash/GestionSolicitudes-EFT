package com.gestionsolicitudes.auth.dto;

import com.gestionsolicitudes.auth.model.Rol;
import com.gestionsolicitudes.auth.model.Usuario;

public record UsuarioResponse(

        String id,
        String nombre,
        String apellido,
        String correo,
        String telefono,
        Rol rol,
        boolean activo

) {

    public static UsuarioResponse desde(Usuario usuario) {

        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getCorreo(),
                usuario.getTelefono(),
                usuario.getRol(),
                usuario.isActivo()
        );
    }
}