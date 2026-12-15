package com.gestionsolicitudes.auth.service;

import com.gestionsolicitudes.auth.dto.*;
import com.gestionsolicitudes.auth.model.Rol;
import com.gestionsolicitudes.auth.model.Usuario;
import com.gestionsolicitudes.auth.repository.UsuarioRepository;
import com.gestionsolicitudes.auth.security.JwtService;

import lombok.RequiredArgsConstructor;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthResponse registrar(RegisterRequest request) {

        String correo = request.correo()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (usuarioRepository.existsByCorreo(correo)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El correo ya está registrado"
            );
        }

        if (request.password().getBytes(
                java.nio.charset.StandardCharsets.UTF_8
        ).length > 72) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La contraseña es demasiado larga"
            );
        }

        Usuario usuario = new Usuario();

        usuario.setNombre(request.nombre().trim());
        usuario.setApellido(request.apellido().trim());
        usuario.setCorreo(correo);
        usuario.setTelefono(request.telefono().trim());

        usuario.setPassword(
                passwordEncoder.encode(request.password())
        );

        usuario.setRol(Rol.CLIENTE);
        usuario.setActivo(true);

        try {

            usuario = usuarioRepository.save(usuario);

        } catch (DuplicateKeyException e) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El correo ya está registrado"
            );
        }

        return crearRespuesta(usuario);
    }

    public AuthResponse login(LoginRequest request) {

        String correo = request.correo()
                .trim()
                .toLowerCase(Locale.ROOT);

        Usuario usuario = usuarioRepository
                .findByCorreo(correo)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "Credenciales incorrectas"
                        )
                );

        if (!usuario.isActivo()
                || !passwordEncoder.matches(
                request.password(),
                usuario.getPassword()
        )) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Credenciales incorrectas"
            );
        }

        return crearRespuesta(usuario);
    }

    private AuthResponse crearRespuesta(Usuario usuario) {

        return new AuthResponse(
                jwtService.generarToken(usuario),
                "Bearer",
                UsuarioResponse.desde(usuario)
        );
    }
}