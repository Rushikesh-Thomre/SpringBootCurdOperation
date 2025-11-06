package com.example.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

public class JwtUtil {

    // 🔐 Secret key (keep it private and safe)
    private static final Key secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // 🧾 Generate JWT token
    public static String generateToken(String username) {
        long expirationTime = 1000 * 60 * 60; // 1 hour

        return Jwts.builder()
                .setSubject(username) // username inside token
                .setIssuer("MyApp") // optional: who created token
                .setIssuedAt(new Date()) // current time
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime)) // expiry
                .signWith(secretKey) // sign using secret key
                .compact();
    }

    // ✅ Validate and get username from token
    public static String validateToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject(); // return username
    }
}
