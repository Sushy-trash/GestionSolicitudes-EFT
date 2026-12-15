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
import com.gestionsolicitudes.solicitudes_service.client.ClienteAuth;
import com.gestionsolicitudes.solicitudes_service.dto.AsignarTecnicoRequest;
import com.gestionsolicitudes.solicitudes_service.dto.ActualizarEstadoRequest;
import com.gestionsolicitudes.solicitudes_service.dto.ActualizarPrioridadRequest;
import com.gestionsolicitudes.solicitudes_service.dto.RegistrarAvanceRequest;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final HistorialService historialService;
    private final ClienteCatalogo clienteCatalogo;
    private final ClienteAuth clienteAuth;

    private final EstadoSolicitudService estadoSolicitudService;

    private void validarNoFinalizada(
            Solicitud solicitud
    ) {

        if (solicitud.getEstado() == EstadoSolicitud.CERRADA
                || solicitud.getEstado() == EstadoSolicitud.CANCELADA) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "La solicitud ya esta finalizada"
            );
        }
    }
    private String obtenerRol(Jwt jwt) {

        List<String> roles =
                jwt.getClaimAsStringList("roles");

        if (roles == null || roles.size() != 1) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Rol de usuario no valido"
            );
        }

        return roles.get(0);
    }

    private void exigirRol(
            Jwt jwt,
            String rol
    ) {

        if (!tieneRol(jwt, rol)) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Rol no autorizado"
            );
        }
    }


    public Solicitud registrarAvance(
            String id,
            RegistrarAvanceRequest request,
            Jwt jwt
    ) {

        exigirRol(jwt, "TECNICO");

        Solicitud solicitud = obtenerPorId(id, jwt);

        if (solicitud.getEstado() != EstadoSolicitud.EN_PROCESO) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "La solicitud debe estar en proceso"
            );
        }

        solicitud.setFechaActualizacion(System.currentTimeMillis());

        Solicitud guardada = solicitudRepository.save(solicitud);

        historialService.registrar(
                guardada.getId(),
                jwt.getSubject(),
                request.comentario().trim(),
                guardada.getEstado(),
                guardada.getEstado()
        );

        return guardada;
    }


    public Solicitud actualizarEstado(
            String id,
            ActualizarEstadoRequest request,
            Jwt jwt
    ) {

        Solicitud solicitud = obtenerPorId(id, jwt);

        String rol = obtenerRol(jwt);

        EstadoSolicitud estadoAnterior = solicitud.getEstado();

        estadoSolicitudService.validarTransicion(
                estadoAnterior,
                request.estado(),
                rol
        );

        if ("COORDINADOR".equals(rol)) {

            solicitud.setCoordinadorId(jwt.getSubject());
        }

        solicitud.setEstado(request.estado());
        solicitud.setFechaActualizacion(System.currentTimeMillis());

        Solicitud guardada = solicitudRepository.save(solicitud);

        String comentario = request.comentario();

        if (comentario == null || comentario.isBlank()) {

            comentario = "Estado modificado de "
                    + estadoAnterior
                    + " a "
                    + request.estado();
        }

        historialService.registrar(
                guardada.getId(),
                jwt.getSubject(),
                comentario,
                estadoAnterior,
                request.estado()
        );

        return guardada;
    }
    public Solicitud actualizarPrioridad(
            String id,
            ActualizarPrioridadRequest request,
            Jwt jwt
    ) {

        exigirRol(jwt, "COORDINADOR");

        Solicitud solicitud = obtenerPorId(id, jwt);

        validarNoFinalizada(solicitud);

        Prioridad prioridadAnterior = solicitud.getPrioridad();

        solicitud.setPrioridad(request.prioridad());
        solicitud.setCoordinadorId(jwt.getSubject());
        solicitud.setFechaActualizacion(System.currentTimeMillis());

        Solicitud guardada = solicitudRepository.save(solicitud);

        historialService.registrar(
                guardada.getId(),
                jwt.getSubject(),
                "Prioridad modificada de "
                        + prioridadAnterior
                        + " a "
                        + request.prioridad(),
                guardada.getEstado(),
                guardada.getEstado()
        );

        return guardada;
    }

    public Solicitud asignarTecnico(
            String id,
            AsignarTecnicoRequest request,
            Jwt jwt
    ) {

        exigirRol(jwt, "COORDINADOR");

        Solicitud solicitud = obtenerPorId(id, jwt);

        if (solicitud.getEstado() != EstadoSolicitud.EN_REVISION
                && solicitud.getEstado() != EstadoSolicitud.ASIGNADA) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "La solicitud debe estar en revision o asignada"
            );
        }

        clienteAuth.validarTecnico(
                request.tecnicoId(),
                jwt.getTokenValue()
        );

        EstadoSolicitud estadoAnterior = solicitud.getEstado();

        solicitud.setTecnicoId(request.tecnicoId());
        solicitud.setCoordinadorId(jwt.getSubject());
        solicitud.setEstado(EstadoSolicitud.ASIGNADA);
        solicitud.setFechaActualizacion(System.currentTimeMillis());

        Solicitud guardada = solicitudRepository.save(solicitud);

        historialService.registrar(
                guardada.getId(),
                jwt.getSubject(),
                "Tecnico asignado: " + request.tecnicoId(),
                estadoAnterior,
                EstadoSolicitud.ASIGNADA
        );

        return guardada;
    }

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