package com.gestionsolicitudes.catalogo_service.controller;

import com.gestionsolicitudes.catalogo_service.dto.CatalogoRequest;
import com.gestionsolicitudes.catalogo_service.model.Servicio;
import com.gestionsolicitudes.catalogo_service.service.ServicioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servicios")
@RequiredArgsConstructor
public class ServicioController {

    private final ServicioService service;

    @GetMapping
    public List<Servicio> listar() {
        return service.listarActivos();
    }

    @GetMapping("/todos")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public List<Servicio> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Servicio obtener(@PathVariable String id) {
        return service.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Servicio crear(
            @Valid @RequestBody CatalogoRequest request
    ) {
        return service.crear(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Servicio actualizar(
            @PathVariable String id,
            @Valid @RequestBody CatalogoRequest request
    ) {
        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public void eliminar(@PathVariable String id) {
        service.desactivar(id);
    }

    @PatchMapping("/{id}/activar")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Servicio activar(@PathVariable String id) {
        return service.activar(id);
    }
}