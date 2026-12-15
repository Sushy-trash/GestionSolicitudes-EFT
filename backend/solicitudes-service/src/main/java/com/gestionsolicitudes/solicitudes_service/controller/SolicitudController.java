package com.gestionsolicitudes.solicitudes_service.controller;

import lombok.RequiredArgsConstructor;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;

import com.gestionsolicitudes.solicitudes_service.dto.SolicitudRequest;
import com.gestionsolicitudes.solicitudes_service.model.Solicitud;
import com.gestionsolicitudes.solicitudes_service.service.SolicitudService;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
@RequiredArgsConstructor
public class SolicitudController {

    private final SolicitudService solicitudService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CLIENTE')")
    public Solicitud crear(
            @Valid @RequestBody SolicitudRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {

        return solicitudService.crear(request, jwt);
    }

    @GetMapping
    @PreAuthorize(
            "hasAnyRole('CLIENTE','TECNICO','COORDINADOR','ADMINISTRADOR')"
    )
    public List<Solicitud> listar(
            @AuthenticationPrincipal Jwt jwt
    ) {

        return solicitudService.listar(jwt);
    }

    @GetMapping("/{id}")
    @PreAuthorize(
            "hasAnyRole('CLIENTE','TECNICO','COORDINADOR','ADMINISTRADOR')"
    )
    public Solicitud obtenerPorId(
            @PathVariable String id,
            @AuthenticationPrincipal Jwt jwt
    ) {

        return solicitudService.obtenerPorId(id, jwt);
    }

    @GetMapping("/codigo/{codigo}")
    @PreAuthorize(
            "hasAnyRole('CLIENTE','TECNICO','COORDINADOR','ADMINISTRADOR')"
    )
    public Solicitud obtenerPorCodigo(
            @PathVariable String codigo,
            @AuthenticationPrincipal Jwt jwt
    ) {

        return solicitudService.obtenerPorCodigo(
                codigo,
                jwt
        );
    }
}