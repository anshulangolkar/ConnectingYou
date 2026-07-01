package com.example.connectingyou.filters;

import com.example.connectingyou.config.TenantContext;
import com.example.connectingyou.config.TenantSchemaResolver;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Objects;

@Component
@RequiredArgsConstructor
@Slf4j
public class TenantFilter extends OncePerRequestFilter {

    public static final String TENANT_HEADER = "X-TenantID";

    private final TenantSchemaResolver tenantSchemaResolver;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String tenantHeader = request.getHeader(TENANT_HEADER);


        String schema = tenantSchemaResolver.getTenantSchema(tenantHeader);
        log.info(schema);
        TenantContext.setCurrentTenant(Objects.requireNonNullElse(schema, "public"));
        log.info("From TenantFilter: {}", TenantContext.getCurrentTenant());
        filterChain.doFilter(request, response);

    }
}

