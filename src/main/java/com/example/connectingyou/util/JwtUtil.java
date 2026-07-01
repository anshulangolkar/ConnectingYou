package com.example.connectingyou.util;

import com.example.connectingyou.entity.platform.PlatformRefreshToken;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.entity.tenant.TenantRefreshToken;
import com.example.connectingyou.entity.tenant.TenantUsers;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.RefreshTokenExpiredException;
import com.example.connectingyou.repository.platform.PlatformRefreshTokenRepository;
import com.example.connectingyou.repository.tenant.TenantRefreshTokenRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

@Component
public class JwtUtil {

  private static final Long REFRESH_TOKEN_EXPIRY = 30L; // days
  private static final Long EXPIRATION_TIME = 1000L * 60L * 10L; // 10 mins
  private final Key key;
  @Autowired private PlatformRefreshTokenRepository platformRefreshTokenRepository;
  @Autowired private TenantRefreshTokenRepository tenantRefreshTokenRepository;
  private String secretKey;

  public JwtUtil(@Value("${JWT_SECRET_KEY}") String secretKey) {
    key = Keys.hmacShaKeyFor(secretKey.getBytes());
    this.secretKey = secretKey;
  }

  public String generatePlatformToken(Users user) {

    return Jwts.builder()
        .setSubject(user.getEmail())
        .claim("userId", user.getUserId())
        .claim("tenantId", null)
        .claim("schema", "public")
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public String generateTenantToken(TenantUsers user, String schemaName) {

    return Jwts.builder()
        .setSubject(user.getEmail())
        .claim("userId", user.getTenantUserId())
        .claim("schema", schemaName)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public Claims extractClaims(String token) {

    return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
  }

  public String extractUsername(String token) {
    return extractClaims(token).getSubject();
  }

  public Long extractUserId(String token) {

    Object userId = extractClaims(token).get("userId");

    if (userId == null) {
      return null;
    }

    return Long.valueOf(userId.toString());
  }

  public Long extractTenantId(String token) {

    Object tenantId = extractClaims(token).get("tenantId");

    if (tenantId == null) {
      return null;
    }

    return Long.valueOf(tenantId.toString());
  }

  public String extractSchema(String token) {

    return extractClaims(token).get("schema", String.class);
  }

  public boolean isTokenExpired(String token) {

    return extractClaims(token).getExpiration().before(new Date());
  }

  public boolean isValidToken(String token, String username) {
    if (extractUsername(token).equals(username) && !isTokenExpired(token)) {
      return true;
    } else {
      throw new JwtException(ExceptionMessages.JWT_TOKEN_EXPIRED);
    }
  }

  public String generatePlatformRefreshToken(Users user) {

    String token = UUID.randomUUID().toString();

    PlatformRefreshToken refreshToken =
        PlatformRefreshToken.builder()
            .token(token)
            .expiresAt(LocalDateTime.now().plusDays(REFRESH_TOKEN_EXPIRY))
            .user(user)
            .build();

    return platformRefreshTokenRepository.save(refreshToken).getToken();
  }

  public String generateTenantRefreshToken(TenantUsers user) {

    String token = UUID.randomUUID().toString();

    TenantRefreshToken refreshToken =
        TenantRefreshToken.builder()
            .token(token)
            .expiresAt(LocalDateTime.now().plusDays(REFRESH_TOKEN_EXPIRY))
            .user(user)
            .build();

    return tenantRefreshTokenRepository.save(refreshToken).getToken();
  }

  public boolean isPlatformRefreshTokenValid(PlatformRefreshToken refreshToken) {
    if (refreshToken.getExpiresAt().isBefore(LocalDateTime.now())) {
      throw new RefreshTokenExpiredException(ExceptionMessages.REFRESH_TOKEN_EXPIRED);
    }
    return true;
  }

  public boolean isTenantRefreshTokenValid(TenantRefreshToken refreshToken) {

    if (refreshToken.getExpiresAt().isBefore(LocalDateTime.now())) {

      throw new RefreshTokenExpiredException(ExceptionMessages.REFRESH_TOKEN_EXPIRED);
    }

    return true;
  }
}
