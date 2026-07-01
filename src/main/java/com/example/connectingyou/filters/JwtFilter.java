package com.example.connectingyou.filters;

import com.example.connectingyou.config.TenantContext;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.response.ErrorResponse;
import com.example.connectingyou.service.CustomUserDetailsService;
import com.example.connectingyou.util.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService customUserDetailsService;
    private final ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {

            final String header = request.getHeader("Authorization");

            if (header == null || !header.startsWith("Bearer ")) {
                filterChain.doFilter(request, response);
                return;
            }

                String token = header.substring(7);
                String username;
            try {
                username = jwtUtil.extractUsername(token);
            }catch (JwtException e){
                response.setStatus(401);
                response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                ErrorResponse errorResponse=new ErrorResponse(401, ExceptionMessages.JWT_TOKEN_EXPIRED, LocalDateTime.now());
                ApplicationResponse<List<ErrorResponse>> applicationResponse=new ApplicationResponse<>(List.of(errorResponse));
                response.getWriter().write(objectMapper.writeValueAsString(applicationResponse));
                return;
            }

            String schema = jwtUtil.extractSchema(token);

            if (schema != null && !schema.isBlank()) {
                TenantContext.setCurrentTenant(schema);
            } else {
                TenantContext.setCurrentTenant("public");
            }

            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                UserDetails user = customUserDetailsService.loadUserByUsername(username);

                if (jwtUtil.isValidToken(token, username)) {

                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(
                                    user,
                                    null,
                                    user.getAuthorities()
                            );

                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request)
                    );

                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }

            filterChain.doFilter(request, response);
            //TenantContext.clear();

        } catch (JwtException e) {
            throw new JwtException(ExceptionMessages.JWT_TOKEN_EXPIRED);
        }
    }
}
