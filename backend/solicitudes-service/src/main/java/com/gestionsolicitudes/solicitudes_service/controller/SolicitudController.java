package com.gestionsolicitudes.solicitudes_service.controller;

import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;

import com.gestionsolicitudes.solicitudes_service.dto.SolicitudRequest;
import com.gestionsolicitudes.solicitudes_service.dto.AsignarTecnicoRequest;
import com.gestionsolicitudes.solicitudes_service.dto.ActualizarEstadoRequest;
import com.gestionsolicitudes.solicitudes_service.dto.ActualizarPrioridadRequest;
import com.gestionsolicitudes.solicitudes_service.dto.RegistrarAvanceRequest;

import com.gestionsolicitudes.solicitudes_service.model.Solicitud;
import com.gestionsolicitudes.solicitudes_service.service.SolicitudService;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
@RequiredArgsConstructor
public class SolicitudController {

    private final SolicitudService solicitudService;

    // CREAR SOLICITUD

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CLIENTE')")
    public Solicitud crear(
            @Valid @RequestBody SolicitudRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        return solicitudService.crear(request, jwt);
    }

    // LISTAR SOLICITUDES

    @GetMapping
    @PreAuthorize(
            "hasAnyRole('CLIENTE','TECNICO','COORDINADOR','ADMINISTRADOR')"
    )
    public List<Solicitud> listar(
            @AuthenticationPrincipal Jwt jwt
    ) {
        return solicitudService.listar(jwt);
    }

    // BUSCAR POR ID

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

    // BUSCAR POR CODIGO

    @GetMapping("/codigo/{codigo}")
    @PreAuthorize(
            "hasAnyRole('CLIENTE','TECNICO','COORDINADOR','ADMINISTRADOR')"
    )
    public Solicitud obtenerPorCodigo(
            @PathVariable String codigo,
            @AuthenticationPrincipal Jwt jwt
    ) {
        return solicitudService.obtenerPorCodigo(codigo, jwt);
    }

    // ASIGNAR TECNICO

    @PatchMapping("/{id}/asignar")
    @PreAuthorize("hasRole('COORDINADOR')")
    public Solicitud asignarTecnico(
            @PathVariable String id,
            @Valid @RequestBody AsignarTecnicoRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        return solicitudService.asignarTecnico(id, request, jwt);
    }

    // ACTUALIZAR PRIORIDAD

    @PatchMapping("/{id}/prioridad")
    @PreAuthorize("hasRole('COORDINADOR')")
    public Solicitud actualizarPrioridad(
            @PathVariable String id,
            @Valid @RequestBody ActualizarPrioridadRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        return solicitudService.actualizarPrioridad(id, request, jwt);
    }

    // ACTUALIZAR ESTADO

    @PatchMapping("/{id}/estado")
    @PreAuthorize(
            "hasAnyRole('CLIENTE','COORDINADOR','TECNICO')"
    )
    public Solicitud actualizarEstado(
            @PathVariable String id,
            @Valid @RequestBody ActualizarEstadoRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        return solicitudService.actualizarEstado(id, request, jwt);
    }

    // REGISTRAR AVANCE

    @PostMapping("/{id}/avances")
    @PreAuthorize("hasRole('TECNICO')")
    public Solicitud registrarAvance(
            @PathVariable String id,
            @Valid @RequestBody RegistrarAvanceRequest request,
            @AuthenticationPrincipal Jwt jwt
    ) {
        return solicitudService.registrarAvance(id, request, jwt);
    }

}