package com.fightStars.global.security;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtProvider jwt;
    private final JwtAuthEntryPoint jwtAuthEntryPoint;

    @Override protected void doFilterInternal(
            HttpServletRequest req,
            HttpServletResponse res,
            FilterChain chain
    ) throws ServletException, IOException {

        String path = req.getRequestURI();
        if (path.startsWith("/swagger-ui") ||
                path.startsWith("/v3/api-docs") ||
                path.startsWith("/swagger-resources"))
        {
            chain.doFilter(req, res);
            return;
        }

        String bearer = req.getHeader("Authorization");
        if (bearer != null && bearer.startsWith("Bearer ")) {
            try {
                String token = bearer.substring(7);
                var jws   = jwt.parse(token);
                Long id   = jwt.userId(jws);
                String role = jwt.role(jws);

                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                id,          // principal: ID만 넣음
                                null,
                                List.of(() -> "ROLE_" + role) // 권한 정보
                        );
                SecurityContextHolder.getContext().setAuthentication(auth);

            } catch (JwtException | IllegalArgumentException e) {
                jwtAuthEntryPoint.commence(
                        req, res,
                        new InsufficientAuthenticationException("Invalid JWT", e)
                );
                return;
            }
        }
        chain.doFilter(req, res);
    }
}
