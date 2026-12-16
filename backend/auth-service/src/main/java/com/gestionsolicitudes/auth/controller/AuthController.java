package com.gestionsolicitudes.auth.controller;

import com.gestionsolicitudes.auth.dto.*;
import com.gestionsolicitudes.auth.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // REGISTRAR USUARIO

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse registrar(
            @Valid @RequestBody RegisterRequest request
    ) {

        return authService.registrar(request);
    }

    // INICIAR SESION

    @PostMapping("/login")
    public AuthResponse login(
            @Valid @RequestBody LoginRequest request
    ) {

        return authService.login(request);
    }

    // RECUPERAR PASSWORD

    @PostMapping("/recuperar-password")
    public Map<String, String> recuperarPassword(
            @Valid @RequestBody RecuperarPasswordRequest request
    ) {

        authService.recuperarPassword(request);

        return Map.of(
                "mensaje",
                "Si existe una cuenta activa, se iniciara la recuperacion"
        );
    }

    // RESTABLECER PASSWORD

    @PostMapping("/restablecer-password")
    public Map<String, String> restablecerPassword(
            @Valid @RequestBody RestablecerPasswordRequest request
    ) {

        authService.restablecerPassword(request);

        return Map.of(
                "mensaje",
                "Password actualizada correctamente"
        );
    }
}