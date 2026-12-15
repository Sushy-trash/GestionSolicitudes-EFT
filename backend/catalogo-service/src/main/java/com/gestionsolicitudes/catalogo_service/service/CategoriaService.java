package com.gestionsolicitudes.catalogo_service.service;

import com.gestionsolicitudes.catalogo_service.dto.CatalogoRequest;
import com.gestionsolicitudes.catalogo_service.model.Categoria;
import com.gestionsolicitudes.catalogo_service.repository.CategoriaRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository repository;

    public List<Categoria> listarActivas() {
        return repository.findByActivoTrue();
    }

    public List<Categoria> listarTodas() {
        return repository.findAll();
    }

    public Categoria obtenerPorId(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Categoria no encontrada"
                ));
    }

    public Categoria crear(CatalogoRequest request) {

        String nombre = request.nombre().trim();

        if (repository.existsByNombreIgnoreCase(nombre)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "La categoria ya existe"
            );
        }

        Categoria categoria = new Categoria();

        categoria.setNombre(nombre);
        categoria.setDescripcion(request.descripcion().trim());
        categoria.setActivo(true);

        return repository.save(categoria);
    }

    public Categoria actualizar(
            String id,
            CatalogoRequest request
    ) {

        Categoria categoria = obtenerPorId(id);

        String nombre = request.nombre().trim();

        if (!categoria.getNombre().equalsIgnoreCase(nombre)
                && repository.existsByNombreIgnoreCase(nombre)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "La categoria ya existe"
            );
        }

        categoria.setNombre(nombre);
        categoria.setDescripcion(request.descripcion().trim());

        return repository.save(categoria);
    }

    public void desactivar(String id) {

        Categoria categoria = obtenerPorId(id);

        categoria.setActivo(false);

        repository.save(categoria);
    }

    public Categoria activar(String id) {

        Categoria categoria = obtenerPorId(id);

        categoria.setActivo(true);

        return repository.save(categoria);
    }
}