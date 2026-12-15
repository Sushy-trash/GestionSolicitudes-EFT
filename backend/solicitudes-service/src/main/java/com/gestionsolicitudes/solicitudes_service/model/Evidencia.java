package com.gestionsolicitudes.solicitudes_service.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@Document(collection = "evidencias")
public class Evidencia {

    @Id
    private String id;

    private String solicitudId;
    private String usuarioId;

    private String nombreArchivo;
    private String url;
    private String descripcion;

    private Long fecha;
}