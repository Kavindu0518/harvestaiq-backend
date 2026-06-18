package com.harvestaiq.backend.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private static final String SECRET =
            "harvestaiqsecretkeyharvestaiqsecretkey123456";

    private static final long EXPIRATION =
            86400000;

    public String generateToken(
            String email) {

        Key key =
                Keys.hmacShaKeyFor(
                        SECRET.getBytes());

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(
                        new Date())
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + EXPIRATION))
                .signWith(key)
                .compact();
    }

    public String extractEmail(
            String token) {

        Key key =
                Keys.hmacShaKeyFor(
                        SECRET.getBytes());

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}