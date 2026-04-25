package com.authsphere.authserver.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;

public class JwtUtil {
    private static final String SECRET = "my-super-secret-key-that-is-very-smart-very-beautify-cold-welcome-32";

    private static final SecretKey SECRET_KEY =
            Keys.hmacShaKeyFor(SECRET.getBytes());


    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1小时

    // create token
    public static String generateToken(String username, String clientId, List<String> authorities) {
        return Jwts.builder()
                .setSubject(username)
                .claim("authorities",authorities)
                .claim("client_id",clientId)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SECRET_KEY)
                .compact();
    }

    //parsing token
    public static String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public static String extractClientId(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .get("client_id", String.class);
    }

    //parsing Claims
    public static List<String> extractAuthorities(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .get("authorities", List.class);
    }
}
