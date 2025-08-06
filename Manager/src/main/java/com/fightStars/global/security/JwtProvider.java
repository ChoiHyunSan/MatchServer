package com.fightStars.global.security;

import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtProvider {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.access-exp-min}")
    private long accessExpireMin;

    @Value("${jwt.refresh-exp-day}")
    private long refreshExpireDay;

    private Key key() { return Keys.hmacShaKeyFor(secret.getBytes()); }

    public String createServerTokens() {
        return Jwts.builder()
            .claim(JwtConstant.role, "Server")
            .setIssuedAt(new Date())
            .setExpiration(Date.from(Instant.now().plus(accessExpireMin, ChronoUnit.MINUTES)))
            .signWith(key(), SignatureAlgorithm.HS512)
            .compact();
    }

    public Jws<Claims> parse(String token) {
        return Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token);
    }
    public Long userId(Jws<Claims> jws) { return Long.parseLong(jws.getBody().getSubject()); }
    public String role(Jws<Claims> jws)  { return jws.getBody().get(JwtConstant.role, String.class); }
}
