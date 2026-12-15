package com.gestionsolicitudes.auth.controller;

import com.gestionsolicitudes.auth.dto.ActualizarPerfilRequest;
import com.gestionsolicitudes.auth.dto.UsuarioResponse;
import com.gestionsolicitudes.auth.model.Rol;
import com.gestionsolicitudes.auth.service.UsuarioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public List<UsuarioResponse> listar() {

        return usuarioService.listar();
    }

    @GetMapping("/perfil")
    public UsuarioResponse perfil(
            @AuthenticationPrincipal Jwt jwt
    ) {

        return usuarioService.obtener(jwt.getSubject());
    }

    @PutMapping("/perfil")
    public UsuarioResponse actualizarPerfil(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody ActualizarPerfilRequest request
    ) {

        return usuarioService.actualizarPerfil(
                jwt.getSubject(),
                request
        );
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public UsuarioResponse obtener(
            @PathVariable String id
    ) {

        return usuarioService.obtener(id);
    }

    @PutMapping("/{id}/rol")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public UsuarioResponse cambiarRol(
            @PathVariable String id,
            @RequestParam Rol rol
    ) {

        return usuarioService.cambiarRol(id, rol);
    }
}