package com.nums.nexusums.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {
    @Value("${jwt.secret}")
    private String SECRET;

    public Key getSigningKey() {
        byte[] keyBytes = Base64.getDecoder().decode(SECRET);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String createToken(Map<String, Object> claims, String email) {
        long currentTimeMillis = System.currentTimeMillis();
        // 30 minutes
        long thirtyMinutesInMillis = 30L * 60L;
        return Jwts
                .builder()
                .claims(claims)
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(thirtyMinutesInMillis))
                .signWith(getSigningKey())
                .compact();
    }

    public String generateToken(String email) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, email);
    }

    public Boolean isTokenValid(String token) {
        return parseToken(token).getExpiration().before(new Date());
    }

    public Claims parseToken(String token) {
        try {
            return Jwts
                    .parser()
                    .verifyWith((SecretKey) getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        }catch (JwtException e) {
            throw new RuntimeException("Invalid jwt Token");
        }

    }

    public String getSubject(String token) {
        return parseToken(token).getSubject();
    }
}
