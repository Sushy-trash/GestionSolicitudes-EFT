package com.gestionsolicitudes.auth.dto;

public record AuthResponse(

        String token,
        String tipo,
        UsuarioResponse usuario

) {}