package org.example.ticksy.security;



import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.example.ticksy.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
@Service
public class JwtService {
    private final SecretKey signinKey;
    private final long expirationMs;

    public JwtService(
            @Value("${app.jwt.secret}") String secretKey,
            @Value("${app.jwt.expiration-ms}") long expirationMs) {
        this.signinKey = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        this.expirationMs = expirationMs;
    }
    public String generateToken(User user){
        Date now = new Date();
        Date expiry = new Date(now.getTime() + expirationMs);
        return Jwts.builder()
                .subject(user.getEmail())
                .claim("userId",user.getId())
                .claim("role",user.getRole())
                .expiration(expiry)
                .issuedAt(now)
                .signWith(signinKey)
                .compact();
    }
    public String extractEmail(String token){
        return extractAllClaims(token).getSubject();
    }
    public boolean isTokenValid(String token, String expectedEmail){
        Claims claims = extractAllClaims(token);
        String email = claims.getSubject();
        Date expiration = claims.getExpiration();
        return email.equalsIgnoreCase(expectedEmail) && expiration.after(new Date());
    }
    private Claims extractAllClaims(String token){
        return Jwts.parser()
                .verifyWith(signinKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
