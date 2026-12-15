package com.gestionsolicitudes.solicitudes_service.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;

import com.gestionsolicitudes.solicitudes_service.model.Historial;
import com.gestionsolicitudes.solicitudes_service.service.HistorialService;
import com.gestionsolicitudes.solicitudes_service.service.SolicitudService;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes/{solicitudId}/historial")
@RequiredArgsConstructor
public class HistorialController {

    private final HistorialService historialService;
    private final SolicitudService solicitudService;

    @GetMapping
    @PreAuthorize(
            "hasAnyRole('CLIENTE','TECNICO','COORDINADOR','ADMINISTRADOR')"
    )
    public List<Historial> listar(
            @PathVariable String solicitudId,
            @AuthenticationPrincipal Jwt jwt
    ) {

        solicitudService.obtenerPorId(
                solicitudId,
                jwt
        );

        return historialService
                .listarPorSolicitud(solicitudId);
    }
}