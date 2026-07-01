package com.nums.nexusums.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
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
        long thirtyMinutesInMillis = 30L * 60L * 1000L;
        return Jwts
                .builder()
                .claims(claims)
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + thirtyMinutesInMillis))
                .signWith(getSigningKey())
                .compact();
    }

    public String generateToken(String email) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, email);
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        return getSubject(token).equals(userDetails.getUsername())
                && parseToken(token).getExpiration().after(new Date());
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
            e.printStackTrace();
            throw new RuntimeException("Invalid jwt Token");
        }

    }

    public String getSubject(String token) {
        return parseToken(token).getSubject();
    }
}
