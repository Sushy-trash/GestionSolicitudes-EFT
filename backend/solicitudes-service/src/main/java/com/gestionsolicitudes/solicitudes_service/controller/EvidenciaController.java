package com.gestionsolicitudes.solicitudes_service.controller;

import com.gestionsolicitudes.solicitudes_service.model.Evidencia;
import com.gestionsolicitudes.solicitudes_service.service.EvidenciaService;

import lombok.RequiredArgsConstructor;

import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes/{solicitudId}/evidencias")
@RequiredArgsConstructor
public class EvidenciaController {

    private final EvidenciaService evidenciaService;

    // REGISTRAR EVIDENCIA

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('CLIENTE','TECNICO')")
    public Evidencia registrar(

            @PathVariable String solicitudId,

            @RequestPart("archivo")
            MultipartFile archivo,

            @RequestParam(
                    value = "descripcion",
                    required = false
            )
            String descripcion,

            @AuthenticationPrincipal Jwt jwt

    ) {

        return evidenciaService.registrar(
                solicitudId,
                archivo,
                descripcion,
                jwt
        );
    }

    // LISTAR EVIDENCIAS

    @GetMapping
    @PreAuthorize(
            "hasAnyRole('CLIENTE','TECNICO','COORDINADOR','ADMINISTRADOR')"
    )
    public List<Evidencia> listar(

            @PathVariable String solicitudId,

            @AuthenticationPrincipal Jwt jwt

    ) {

        return evidenciaService.listar(
                solicitudId,
                jwt
        );
    }

    // OBTENER EVIDENCIA POR ID

    @GetMapping("/{evidenciaId}")
    @PreAuthorize(
            "hasAnyRole('CLIENTE','TECNICO','COORDINADOR','ADMINISTRADOR')"
    )
    public Evidencia obtenerPorId(

            @PathVariable String solicitudId,

            @PathVariable String evidenciaId,

            @AuthenticationPrincipal Jwt jwt

    ) {

        return evidenciaService.obtenerPorId(
                solicitudId,
                evidenciaId,
                jwt
        );
    }

    // DESCARGAR IMAGEN

    @GetMapping("/{evidenciaId}/archivo")
    @PreAuthorize(
            "hasAnyRole('CLIENTE','TECNICO','COORDINADOR','ADMINISTRADOR')"
    )
    public ResponseEntity<Resource> descargar(

            @PathVariable String solicitudId,

            @PathVariable String evidenciaId,

            @AuthenticationPrincipal Jwt jwt

    ) {

        Resource archivo = evidenciaService.descargar(
                solicitudId,
                evidenciaId,
                jwt
        );

        String nombre = archivo.getFilename();

        MediaType tipo =
                nombre != null && nombre.endsWith(".png")
                        ? MediaType.IMAGE_PNG
                        : MediaType.IMAGE_JPEG;

        return ResponseEntity.ok()
                .contentType(tipo)
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + nombre + "\""
                )
                .header("X-Content-Type-Options", "nosniff")
                .header(HttpHeaders.CACHE_CONTROL, "no-store")
                .body(archivo);
    }
}