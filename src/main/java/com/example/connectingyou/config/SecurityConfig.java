package com.example.connectingyou.config;

import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.constant.tenant.TenantRoles;
import com.example.connectingyou.filters.JwtFilter;
import com.example.connectingyou.filters.TenantFilter;
import com.example.connectingyou.service.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutFilter;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {

  private final JwtFilter jwtFilter;
  private final TenantFilter tenantFilter;

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) {

    final String[] PUBLIC_URLS = {
      "/platform/auth/login",
      "/platform/auth/register",
      "/platform/auth/refresh",
      "/tenant/auth/register",
      "/tenant/auth/login",
      "/tenant/auth/refresh",
      "/platform/auth/register/customers",
      "/v3/api-docs/**",
      "/swagger-ui/**",
      "/swagger-ui.html"
    };

    http.csrf(csrf -> csrf.disable());

    http.authorizeHttpRequests(
        auth ->
            auth.requestMatchers(PUBLIC_URLS)
                .permitAll()
                .requestMatchers("/platform/city-head/**")
                .hasAnyRole(Role.CITY_HEAD.name(), Role.ADMIN.name(), Role.MANAGEMENT.name())
                .requestMatchers("/platform/crm/**")
                .hasAnyRole(Role.CRM.name(), Role.ADMIN.name(), Role.MANAGEMENT.name())
                .requestMatchers("/platform/district-head/**")
                .hasAnyRole(Role.DISTRICT_HEAD.name(), Role.ADMIN.name(), Role.MANAGEMENT.name())
                .requestMatchers("/platform/invitations/**")
                .hasAnyRole(
                    Role.ADMIN.name(),
                    Role.MANAGEMENT.name(),
                    Role.STATE_HEAD.name(),
                    Role.DISTRICT_HEAD.name(),
                    Role.CITY_HEAD.name(),
                    Role.SALES_POC.name(),
                    Role.CRM.name())
                .requestMatchers("/platform/management/**")
                .hasAnyRole(Role.ADMIN.name(), Role.MANAGEMENT.name())
                .requestMatchers("/platform/sales-poc/**", "/platform/sales-poc")
                .hasAnyRole(Role.ADMIN.name(), Role.MANAGEMENT.name(), Role.SALES_POC.name())
                .requestMatchers("/platform/state-head/**")
                .hasAnyRole(Role.ADMIN.name(), Role.MANAGEMENT.name(), Role.STATE_HEAD.name())
                .requestMatchers("/platform/crm/**")
                .hasAnyRole(Role.ADMIN.name(), Role.MANAGEMENT.name(), Role.CRM.name())
                .requestMatchers("/platform/technician/**")
                .hasAnyRole(Role.ADMIN.name(), Role.MANAGEMENT.name(), Role.TECHNICIAN.name())
                .requestMatchers("/platform/biller/**")
                .hasAnyRole(Role.ADMIN.name(), Role.MANAGEMENT.name(), Role.BILLER.name())
                .requestMatchers("/tenant/invitation/**")
                .hasAnyRole(TenantRoles.OPERATION.name(), Role.TENANT_POC.name())
                .requestMatchers("/tenant/operations/**")
                .hasAnyRole(TenantRoles.OPERATION.name())
                .requestMatchers("/customers/**")
                .hasRole(Role.CUSTOMER.name())
                .anyRequest()
                .authenticated());

    http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    http.addFilterBefore(tenantFilter, JwtFilter.class);

    return http.build();
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public AuthenticationManager authenticationManager(
      CustomUserDetailsService customUserDetailsService, PasswordEncoder passwordEncoder) {

    DaoAuthenticationProvider daoAuthenticationProvider =
        new DaoAuthenticationProvider(customUserDetailsService);
    daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);

    return new ProviderManager(daoAuthenticationProvider);
  }
}
