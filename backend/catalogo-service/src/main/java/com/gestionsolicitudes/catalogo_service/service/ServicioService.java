package com.gestionsolicitudes.catalogo_service.service;

import com.gestionsolicitudes.catalogo_service.dto.CatalogoRequest;
import com.gestionsolicitudes.catalogo_service.model.Servicio;
import com.gestionsolicitudes.catalogo_service.repository.ServicioRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicioService {

    private final ServicioRepository repository;

    public List<Servicio> listarActivos() {
        return repository.findByActivoTrue();
    }

    public List<Servicio> listarTodos() {
        return repository.findAll();
    }

    public Servicio obtenerPorId(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Servicio no encontrado"
                ));
    }

    public Servicio crear(CatalogoRequest request) {

        String nombre = request.nombre().trim();

        if (repository.existsByNombreIgnoreCase(nombre)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El servicio ya existe"
            );
        }

        Servicio servicio = new Servicio();

        servicio.setNombre(nombre);
        servicio.setDescripcion(request.descripcion().trim());
        servicio.setActivo(true);

        return repository.save(servicio);
    }

    public Servicio actualizar(
            String id,
            CatalogoRequest request
    ) {

        Servicio servicio = obtenerPorId(id);

        String nombre = request.nombre().trim();

        if (!servicio.getNombre().equalsIgnoreCase(nombre)
                && repository.existsByNombreIgnoreCase(nombre)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El servicio ya existe"
            );
        }

        servicio.setNombre(nombre);
        servicio.setDescripcion(request.descripcion().trim());

        return repository.save(servicio);
    }

    public void desactivar(String id) {

        Servicio servicio = obtenerPorId(id);

        servicio.setActivo(false);

        repository.save(servicio);
    }

    public Servicio activar(String id) {

        Servicio servicio = obtenerPorId(id);

        servicio.setActivo(true);

        return repository.save(servicio);
    }
}