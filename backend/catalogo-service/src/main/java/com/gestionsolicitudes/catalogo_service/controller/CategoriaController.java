package com.gestionsolicitudes.catalogo_service.controller;

import com.gestionsolicitudes.catalogo_service.dto.CatalogoRequest;
import com.gestionsolicitudes.catalogo_service.model.Categoria;
import com.gestionsolicitudes.catalogo_service.service.CategoriaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService service;

    @GetMapping
    public List<Categoria> listar() {
        return service.listarActivas();
    }

    @GetMapping("/todas")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public List<Categoria> listarTodas() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public Categoria obtener(@PathVariable String id) {
        return service.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Categoria crear(
            @Valid @RequestBody CatalogoRequest request
    ) {
        return service.crear(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Categoria actualizar(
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
    public Categoria activar(@PathVariable String id) {
        return service.activar(id);
    }
}