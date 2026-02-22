package ru.stroy1click.common.service.impl;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import ru.stroy1click.common.service.JwtService;

import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class JwtServiceImpl implements JwtService {

    private final String SECRET;

    public JwtServiceImpl(String SECRET) {
        this.SECRET = SECRET;
    }

    @Override
    public String generate(String subject, String role, Boolean isEmailConfirmed) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);
        claims.put("emailConfirmed", isEmailConfirmed);
        return createToken(claims, subject);
    }

    @Override
    public String extractEmail(String jwt) {
        return extractClaim(jwt, Claims::getSubject);
    }

    @Override
    public String extractRole(String jwt) {
        Map<String, Object> claims = extractAllClaims(jwt);
        return claims.get("role").toString();
    }

    @Override
    public Claims extractAllClaims(String jwt) {
        return Jwts
                .parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(jwt)
                .getBody();
    }

    @Override
    public Boolean isTokenExpired(String jwt) {
        try {
            Claims claims = extractAllClaims(jwt);
            return claims.getExpiration().before(new Date(System.currentTimeMillis() + 60000));
        }  catch (Exception e) {
            return true;
        }
    }

    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)))
                .signWith(getSignKey(), SignatureAlgorithm.HS256).compact();
    }

    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Key getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}