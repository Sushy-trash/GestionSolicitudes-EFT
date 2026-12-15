package com.gestionsolicitudes.auth.service;

import com.gestionsolicitudes.auth.dto.ActualizarPerfilRequest;
import com.gestionsolicitudes.auth.dto.UsuarioResponse;
import com.gestionsolicitudes.auth.model.Rol;
import com.gestionsolicitudes.auth.model.Usuario;
import com.gestionsolicitudes.auth.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    public List<UsuarioResponse> listarTecnicos() {

        return usuarioRepository
                .findByRolAndActivoTrue(Rol.TECNICO)
                .stream()
                .map(UsuarioResponse::desde)
                .toList();
    }

    private final UsuarioRepository usuarioRepository;

    public List<UsuarioResponse> listar() {

        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioResponse::desde)
                .toList();
    }

    public UsuarioResponse obtener(String id) {

        return UsuarioResponse.desde(buscarUsuario(id));
    }

    public UsuarioResponse actualizarPerfil(
            String id,
            ActualizarPerfilRequest request
    ) {

        Usuario usuario = buscarUsuario(id);

        usuario.setNombre(request.nombre().trim());
        usuario.setApellido(request.apellido().trim());
        usuario.setTelefono(request.telefono().trim());

        return UsuarioResponse.desde(
                usuarioRepository.save(usuario)
        );
    }

    public UsuarioResponse cambiarRol(
            String id,
            Rol rol
    ) {

        Usuario usuario = buscarUsuario(id);

        usuario.setRol(rol);

        return UsuarioResponse.desde(
                usuarioRepository.save(usuario)
        );
    }

    private Usuario buscarUsuario(String id) {

        return usuarioRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Usuario no encontrado"
                        )
                );
    }
}