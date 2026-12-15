package com.gestionsolicitudes.solicitudes_service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Component
public class ClienteAuth {

    private final RestClient restClient;

    public ClienteAuth(
            @Value("${app.services.auth-url}") String url
    ) {

        this.restClient = RestClient.builder()
                .baseUrl(url)
                .build();
    }

    public void validarTecnico(
            String tecnicoId,
            String token
    ) {

        try {

            TecnicoResponse tecnico = restClient.get()
                    .uri("/api/usuarios/tecnicos/{id}", tecnicoId)
                    .headers(headers ->
                            headers.setBearerAuth(token))
                    .retrieve()
                    .body(TecnicoResponse.class);

            if (tecnico == null
                    || !tecnico.activo()
                    || !"TECNICO".equals(tecnico.rol())) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "El usuario no es un tecnico activo"
                );
            }

        } catch (RestClientResponseException e) {

            if (e.getStatusCode().value() == 404) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Tecnico no encontrado"
                );
            }

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Error al consultar Auth Service"
            );

        } catch (ResourceAccessException e) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Auth Service no esta disponible"
            );
        }
    }

    public record TecnicoResponse(
            String id,
            String nombre,
            String apellido,
            String rol,
            boolean activo
    ) {
    }
}