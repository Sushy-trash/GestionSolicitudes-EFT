package com.gestionsolicitudes.auth.security;

import com.gestionsolicitudes.auth.model.Usuario;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.List;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiration}")
    private long expiration;

    public String generarToken(Usuario usuario) {

        try {

            Instant ahora = Instant.now();

            JWTClaimsSet claims = new JWTClaimsSet.Builder()
                    .issuer("gestion-solicitudes")
                    .subject(usuario.getId())
                    .claim("correo", usuario.getCorreo())
                    .claim("roles", List.of(usuario.getRol().name()))
                    .issueTime(Date.from(ahora))
                    .expirationTime(
                            Date.from(ahora.plusSeconds(expiration))
                    )
                    .build();

            SignedJWT jwt = new SignedJWT(
                    new JWSHeader(JWSAlgorithm.HS256),
                    claims
            );

            jwt.sign(
                    new MACSigner(
                            secret.getBytes(StandardCharsets.UTF_8)
                    )
            );

            return jwt.serialize();

        } catch (Exception e) {

            throw new IllegalStateException(
                    "No se pudo generar el token JWT", e
            );
        }
    }
}