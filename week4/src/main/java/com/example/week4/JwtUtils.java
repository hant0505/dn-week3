package com.example.week4;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.security.Key;

@Component
public class JwtUtils {
  @Value("${app.jwt.secret}") private String secret;
  @Value("${app.jwt.expiration-ms}") private long exp;

  private Key getSigningKey() {
    return Keys.hmacShaKeyFor(secret.getBytes());
  }

  public String generateToken(String username, String role) {
    return Jwts.builder()
      .setSubject(username)
      .claim("role", role)
      .setIssuedAt(new Date())
      .setExpiration(new Date(System.currentTimeMillis() + exp))
      .signWith(getSigningKey(), SignatureAlgorithm.HS256)
      .compact();
  }

  public String getUsername(String token){
    return Jwts.parserBuilder()
      .setSigningKey(getSigningKey())
      .build()
      .parseClaimsJws(token)
      .getBody()
      .getSubject();
  }

  public String getRole(String token) {
    Claims claims = Jwts.parserBuilder()
                        .setSigningKey(getSigningKey()) // dùng method đã có
                        .build()
                        .parseClaimsJws(token)
                        .getBody();
    return claims.get("role", String.class); // trả về "ROLE_ADMIN" hoặc "ROLE_USER"
  }

}
