package com.example.sghss.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.Collection;
import java.util.Date;
import java.util.List;

@Component
public class TokenService {

    private static final String HMAC_ALG = "HmacSHA256";

    @Value("${app.security.jwt-secret:sghss-secret}")
    private String secret;

    @Value("${app.security.jwt-expiration-seconds:3600}")
    private long expirationSeconds;

    public String gerarToken(UserDetails user) {
        long exp = Instant.now().plusSeconds(expirationSeconds).toEpochMilli();
        String role = extrairPrimeiraRole(user.getAuthorities());
        String payload = user.getUsername() + ";" + role + ";" + exp;
        String assinatura = assinar(payload);
        String payloadB64 = Base64.getUrlEncoder().withoutPadding()
                .encodeToString(payload.getBytes(StandardCharsets.UTF_8));
        return payloadB64 + "." + assinatura;
    }

    public DadosToken validar(String token) {
        if (token == null || !token.contains(".")) return null;
        String[] partes = token.split("\\.", 2);
        String payloadB64 = partes[0];
        String assinatura = partes[1];

        String payload = new String(Base64.getUrlDecoder().decode(payloadB64), StandardCharsets.UTF_8);
        if (!assinar(payload).equals(assinatura)) return null;

        String[] dados = payload.split(";", 3);
        if (dados.length != 3) return null;

        String username = dados[0];
        String role = dados[1];
        long exp = Long.parseLong(dados[2]);

        if (exp < new Date().getTime()) return null;

        return new DadosToken(username, role, exp);
    }

    private String extrairPrimeiraRole(Collection<? extends GrantedAuthority> authorities) {
        return authorities.stream()
                .findFirst()
                .map(GrantedAuthority::getAuthority)
                .orElse("ROLE_USER");
    }

    private String assinar(String payload) {
        try {
            Mac mac = Mac.getInstance(HMAC_ALG);
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), HMAC_ALG));
            byte[] raw = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(raw);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao assinar token", e);
        }
    }

    public record DadosToken(String username, String role, long expMillis) {}
}
