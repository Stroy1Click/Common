package ru.stroy1click.common.service;


import io.jsonwebtoken.Claims;

public interface JwtService {

    String extractEmail(String jwt);

    String generate(String subject, String role, Boolean isEmailConfirmed);

    String extractRole(String jwt);

    Claims extractAllClaims(String jwt);

    Boolean isTokenExpired(String jwt);
}
