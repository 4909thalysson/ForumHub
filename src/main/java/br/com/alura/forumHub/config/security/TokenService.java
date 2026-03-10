package br.com.alura.forumHub.config.security;

import br.com.alura.forumHub.model.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    private final String segredo = "12345678"; // chave fixa para teste

    public String gerarToken(Usuario usuario) {
        try {
            var algoritmo = Algorithm.HMAC256(segredo);
            return JWT.create()
                    .withIssuer("ForumHubAPI")
                    .withSubject(usuario.getEmail()) // login por email
                    .withExpiresAt(dataExpiracao())
                    .sign(algoritmo);
        } catch (JWTCreationException exception){
            throw new RuntimeException("Erro ao gerar token JWT", exception);
        }
    }

    private Instant dataExpiracao() {
        return LocalDateTime.now().plusDays(7) // expiração de 7 dias
                .toInstant(ZoneOffset.of("-03:00"));
    }

    public boolean validarToken(String token) {
        try {
            JWTVerifier verifier = JWT.require(Algorithm.HMAC256(segredo))
                    .withIssuer("ForumHubAPI")
                    .build();
            verifier.verify(token);
            return true;
        } catch (JWTVerificationException e) {
            return false;
        }
    }

    public String getUsuario(String token) {
        JWTVerifier verifier = JWT.require(Algorithm.HMAC256(segredo))
                .withIssuer("ForumHubAPI")
                .build();
        DecodedJWT decodedJWT = verifier.verify(token);
        return decodedJWT.getSubject();
    }
}