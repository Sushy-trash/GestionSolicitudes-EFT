package com.gestionsolicitudes.solicitudes_service.service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.oauth2.jwt.Jwt;

import com.gestionsolicitudes.solicitudes_service.client.ClienteCatalogo;
import com.gestionsolicitudes.solicitudes_service.dto.SolicitudRequest;
import com.gestionsolicitudes.solicitudes_service.model.Solicitud;
import com.gestionsolicitudes.solicitudes_service.model.EstadoSolicitud;
import com.gestionsolicitudes.solicitudes_service.model.Prioridad;
import com.gestionsolicitudes.solicitudes_service.repository.SolicitudRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final HistorialService historialService;
    private final ClienteCatalogo clienteCatalogo;

    // CREAR SOLICITUD

    public Solicitud crear(
            SolicitudRequest request,
            Jwt jwt
    ) {

        if (!tieneRol(jwt, "CLIENTE")) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo los clientes pueden crear solicitudes"
            );
        }

        clienteCatalogo.validarCategoria(
                request.categoriaId(),
                jwt.getTokenValue()
        );

        clienteCatalogo.validarServicio(
                request.servicioId(),
                jwt.getTokenValue()
        );

        long fecha = System.currentTimeMillis();

        Solicitud solicitud = new Solicitud();

        solicitud.setCodigo(generarCodigo());
        solicitud.setTitulo(request.titulo().trim());
        solicitud.setDescripcion(request.descripcion().trim());

        solicitud.setCategoriaId(request.categoriaId());
        solicitud.setServicioId(request.servicioId());

        solicitud.setClienteId(jwt.getSubject());

        solicitud.setEstado(EstadoSolicitud.RECIBIDA);
        solicitud.setPrioridad(Prioridad.MEDIA);

        solicitud.setFechaCreacion(fecha);
        solicitud.setFechaActualizacion(fecha);

        Solicitud guardada =
                solicitudRepository.save(solicitud);

        historialService.registrar(
                guardada.getId(),
                jwt.getSubject(),
                "Solicitud creada por el cliente",
                null,
                EstadoSolicitud.RECIBIDA
        );

        return guardada;
    }

    // LISTAR SEGUN EL ROL

    public List<Solicitud> listar(Jwt jwt) {

        String usuarioId = jwt.getSubject();

        if (tieneRol(jwt, "ADMINISTRADOR")
                || tieneRol(jwt, "COORDINADOR")) {

            return solicitudRepository.findAll();
        }

        if (tieneRol(jwt, "TECNICO")) {

            return solicitudRepository
                    .findByTecnicoId(usuarioId);
        }

        if (tieneRol(jwt, "CLIENTE")) {

            return solicitudRepository
                    .findByClienteId(usuarioId);
        }

        throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Rol no autorizado"
        );
    }

    // BUSCAR POR ID

    public Solicitud obtenerPorId(
            String id,
            Jwt jwt
    ) {

        Solicitud solicitud = solicitudRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Solicitud no encontrada"
                        ));

        validarAcceso(solicitud, jwt);

        return solicitud;
    }

    // BUSCAR POR CODIGO

    public Solicitud obtenerPorCodigo(
            String codigo,
            Jwt jwt
    ) {

        Solicitud solicitud = solicitudRepository
                .findByCodigo(codigo)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Solicitud no encontrada"
                        ));

        validarAcceso(solicitud, jwt);

        return solicitud;
    }

    // VALIDAR PROPIETARIO Y ROL

    public void validarAcceso(
            Solicitud solicitud,
            Jwt jwt
    ) {

        String usuarioId = jwt.getSubject();

        if (tieneRol(jwt, "ADMINISTRADOR")
                || tieneRol(jwt, "COORDINADOR")) {

            return;
        }

        if (tieneRol(jwt, "CLIENTE")
                && usuarioId.equals(
                solicitud.getClienteId())) {

            return;
        }

        if (tieneRol(jwt, "TECNICO")
                && usuarioId.equals(
                solicitud.getTecnicoId())) {

            return;
        }

        throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "No tienes acceso a esta solicitud"
        );
    }

    // COMPROBAR ROL DEL TOKEN

    private boolean tieneRol(
            Jwt jwt,
            String rol
    ) {

        List<String> roles =
                jwt.getClaimAsStringList("roles");

        return roles != null && roles.contains(rol);
    }

    // GENERAR CODIGO UNICO

    private String generarCodigo() {

        String codigo;

        do {

            codigo = "SOL-" + UUID.randomUUID()
                    .toString()
                    .substring(0, 8)
                    .toUpperCase();

        } while (
                solicitudRepository
                        .findByCodigo(codigo)
                        .isPresent()
        );

        return codigo;
    }
}