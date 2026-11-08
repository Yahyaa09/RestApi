package com.engineeringdigest.RestApi.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
  @Value("${spring.jwt.secret}")
  private String secretKey;

  @Value("${spring.jwt.expiration}")
  private long expirationTime;

  public String generateToken(UserDetails userDetails) {
    Date now = new Date();
    Date expiry = new Date(now.getTime() + expirationTime);

    return Jwts.builder()
        .subject(userDetails.getUsername())
        .issuedAt(now)
        .expiration(expiry)
        .signWith(signingKey(), Jwts.SIG.HS256)
        .compact();
  }

  public String extractUsername(String token) {
    Claims claims =
        Jwts.parser().verifyWith(signingKey()).build().parseSignedClaims(token).getPayload();

    return claims.getSubject();
  }

  private SecretKey signingKey() {
    return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
  }
}
