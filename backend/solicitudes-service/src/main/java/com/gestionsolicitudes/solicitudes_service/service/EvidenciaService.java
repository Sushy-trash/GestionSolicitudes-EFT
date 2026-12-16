package com.gestionsolicitudes.solicitudes_service.service;

import com.gestionsolicitudes.solicitudes_service.model.Evidencia;
import com.gestionsolicitudes.solicitudes_service.model.Solicitud;
import com.gestionsolicitudes.solicitudes_service.model.EstadoSolicitud;
import com.gestionsolicitudes.solicitudes_service.repository.EvidenciaRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EvidenciaService {

    private final EvidenciaRepository evidenciaRepository;
    private final SolicitudService solicitudService;

    private final Path carpetaEvidencias =
            Path.of("uploads", "evidencias")
                    .toAbsolutePath()
                    .normalize();

    // REGISTRAR EVIDENCIA

    public Evidencia registrar(
            String solicitudId,
            MultipartFile archivo,
            String descripcion,
            Jwt jwt
    ) {

        Solicitud solicitud =
                solicitudService.obtenerPorId(solicitudId, jwt);

        List<String> roles =
                jwt.getClaimAsStringList("roles");

        if (roles == null ||
                (!roles.contains("CLIENTE")
                        && !roles.contains("TECNICO"))) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Rol no autorizado para subir evidencias"
            );
        }

        if (solicitud.getEstado() == EstadoSolicitud.CERRADA
                || solicitud.getEstado() == EstadoSolicitud.CANCELADA) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "La solicitud ya esta finalizada"
            );
        }

        if (archivo == null || archivo.isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debe adjuntar un archivo"
            );
        }

        if (archivo.getSize() > 1024 * 1024) {

            throw new ResponseStatusException(
                    HttpStatus.PAYLOAD_TOO_LARGE,
                    "El archivo no puede superar 1 MB"
            );
        }

        if (descripcion != null && descripcion.length() > 1000) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La descripcion no puede superar 1000 caracteres"
            );
        }

        String tipo = archivo.getContentType();
        String extension;

        if ("image/jpeg".equals(tipo)) {

            extension = ".jpg";

        } else if ("image/png".equals(tipo)) {

            extension = ".png";

        } else {

            throw new ResponseStatusException(
                    HttpStatus.UNSUPPORTED_MEDIA_TYPE,
                    "Solo se permiten imagenes JPG y PNG"
            );
        }

        String evidenciaId = UUID.randomUUID().toString();
        String nombreArchivo = evidenciaId + extension;

        Path destino = carpetaEvidencias
                .resolve(nombreArchivo)
                .normalize();

        try {

            byte[] contenido = archivo.getBytes();

            if (!imagenValida(contenido, extension)) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "El contenido del archivo no corresponde a una imagen valida"
                );
            }

            Files.createDirectories(carpetaEvidencias);
            Files.write(
                    destino,
                    contenido,
                    java.nio.file.StandardOpenOption.CREATE_NEW
            );

        } catch (IOException e) {

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "No fue posible guardar la evidencia"
            );
        }

        Evidencia evidencia = new Evidencia();

        evidencia.setId(evidenciaId);
        evidencia.setSolicitudId(solicitudId);
        evidencia.setUsuarioId(jwt.getSubject());
        evidencia.setNombreArchivo(nombreArchivo);

        evidencia.setUrl(
                "/api/solicitudes/"
                        + solicitudId
                        + "/evidencias/"
                        + evidenciaId
                        + "/archivo"
        );

        evidencia.setDescripcion(
                descripcion == null ? "" : descripcion.trim()
        );

        evidencia.setFecha(System.currentTimeMillis());

        try {

            return evidenciaRepository.save(evidencia);

        } catch (RuntimeException e) {

            try {
                Files.deleteIfExists(destino);
            } catch (IOException ignored) {
                // Evitar ocultar el error original de persistencia.
            }

            throw e;
        }
    }

    // LISTAR EVIDENCIAS DE UNA SOLICITUD

    public List<Evidencia> listar(
            String solicitudId,
            Jwt jwt
    ) {

        solicitudService.obtenerPorId(solicitudId, jwt);

        return evidenciaRepository
                .findBySolicitudId(solicitudId);
    }

    // OBTENER EVIDENCIA POR ID

    public Evidencia obtenerPorId(
            String solicitudId,
            String evidenciaId,
            Jwt jwt
    ) {

        solicitudService.obtenerPorId(solicitudId, jwt);

        Evidencia evidencia = evidenciaRepository
                .findById(evidenciaId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Evidencia no encontrada"
                        )
                );

        if (!solicitudId.equals(evidencia.getSolicitudId())) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "La evidencia no pertenece a esta solicitud"
            );
        }

        return evidencia;
    }

    // DESCARGAR ARCHIVO

    public Resource descargar(
            String solicitudId,
            String evidenciaId,
            Jwt jwt
    ) {

        Evidencia evidencia =
                obtenerPorId(solicitudId, evidenciaId, jwt);

        try {

            Path ruta = carpetaEvidencias
                    .resolve(evidencia.getNombreArchivo())
                    .normalize();

            if (!ruta.startsWith(carpetaEvidencias)) {

                throw new ResponseStatusException(
                        HttpStatus.FORBIDDEN,
                        "Ruta de archivo no permitida"
                );
            }

            Resource recurso =
                    new UrlResource(ruta.toUri());

            if (!Files.isRegularFile(ruta)
                    || !recurso.isReadable()) {

                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Archivo no encontrado"
                );
            }

            return recurso;

        } catch (IOException e) {

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "No fue posible obtener el archivo"
            );
        }
    }

    // COMPROBAR FIRMA DEL ARCHIVO

    private boolean imagenValida(
            byte[] datos,
            String extension
    ) {

        if (".jpg".equals(extension)) {

            return datos.length >= 3
                    && (datos[0] & 0xFF) == 0xFF
                    && (datos[1] & 0xFF) == 0xD8
                    && (datos[2] & 0xFF) == 0xFF;
        }

        byte[] firmaPng = {
                (byte) 0x89, 0x50, 0x4E, 0x47,
                0x0D, 0x0A, 0x1A, 0x0A
        };

        if (datos.length < firmaPng.length) {
            return false;
        }

        for (int i = 0; i < firmaPng.length; i++) {

            if (datos[i] != firmaPng[i]) {
                return false;
            }
        }

        return true;
    }
}