package com.example.connectingyou.service.tenant.impl;

import com.example.connectingyou.config.TenantContext;
import com.example.connectingyou.constant.platform.InvitationStatus;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.request.RegenerateTenantAccessTokenRequest;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.request.RegisterTenantUserRequestDto;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.request.TenantLoginRequestDto;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.response.RegenerateTenantAccessTokenResponse;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.response.RegisterTenantUserResponseDto;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.response.TenantLoginResponseDto;
import com.example.connectingyou.entity.tenant.TenantInvitation;
import com.example.connectingyou.entity.tenant.TenantRefreshToken;
import com.example.connectingyou.entity.tenant.TenantUsers;
import com.example.connectingyou.exception.*;
import com.example.connectingyou.mappings.tenant.TenantAuthControllerMapping;
import com.example.connectingyou.repository.tenant.TenantInvitationRepository;
import com.example.connectingyou.repository.tenant.TenantRefreshTokenRepository;
import com.example.connectingyou.repository.tenant.TenantUsersRepository;
import com.example.connectingyou.service.tenant.TenantAuthService;
import com.example.connectingyou.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
@Transactional
public class TenantAuthServiceImpl implements TenantAuthService {

    private final TenantUsersRepository tenantUsersRepository;
    private final TenantInvitationRepository tenantInvitationRepository;
    private final PasswordEncoder passwordEncoder;
    private final TenantAuthControllerMapping tenantAuthControllerMapping;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final TenantRefreshTokenRepository tenantRefreshTokenRepository;

    @Override
    public RegisterTenantUserResponseDto registerUser(RegisterTenantUserRequestDto request) {

        if(!request.getPassword().equals(request.getConfirmPassword())){
            throw new IncorrectPasswordException(ExceptionMessages.PASSWORD_NOT_MATCHED);
        }

        request.setPassword(passwordEncoder.encode(request.getPassword()));

        TenantInvitation tenantInvitation = tenantInvitationRepository.findTenantInvitationByUniqueKey(request.getUniqueKey())
                .orElseThrow(() -> new InvalidInvitationException(ExceptionMessages.INVALID_INVITATION));

        if(!request.getEmail().equals(tenantInvitation.getEmail())){
            throw new InvalidInvitationException(ExceptionMessages.INVALID_INVITATION);
        }

        if(tenantInvitation.getExpiresAt().isBefore(LocalDateTime.now())){
            throw new InvalidInvitationException(ExceptionMessages.EXPIRED_INVITATION);
        }

        TenantUsers tenantUser  = tenantUsersRepository.save(tenantAuthControllerMapping.registerTenantUserToEntity(request, new ArrayList<>(tenantInvitation.getRoles())));

        tenantInvitation.setInvitationStatus(InvitationStatus.ACCEPTED);
        tenantInvitationRepository.save(tenantInvitation);

        return tenantAuthControllerMapping.registerTenantUserResponse(tenantUser);
    }

    @Override
    public TenantLoginResponseDto tenantLogin(TenantLoginRequestDto request) {
        Authentication authentication = null;

        try {
            authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();

            if(userDetails == null){
                throw new AuthenticationException(ExceptionMessages.AUTHENTICATION_EXCEPTION);
            }

        } catch (Exception e) {
            throw new AuthenticationException(ExceptionMessages.AUTHENTICATION_EXCEPTION);
        }

        TenantUsers user = (TenantUsers) authentication.getPrincipal();

        String accessToken = jwtUtil.generateTenantToken(user, TenantContext.getCurrentTenant());
        String refreshToken = jwtUtil.generateTenantRefreshToken(user);

        return tenantAuthControllerMapping.loginResponse(accessToken,refreshToken);
    }

    @Override
    public RegenerateTenantAccessTokenResponse regenerateAccessToken(RegenerateTenantAccessTokenRequest request) {
        TenantRefreshToken refreshToken = tenantRefreshTokenRepository.findByToken(request.getRefreshToken())
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.REFRESH_TOKEN_NOT_FOUND));

        if(jwtUtil.isTenantRefreshTokenValid(refreshToken)){
            TenantUsers user = refreshToken.getUser();
            String accessToken = jwtUtil.generateTenantToken(user, TenantContext.getCurrentTenant());

            return RegenerateTenantAccessTokenResponse.builder()
                    .accessToken(accessToken)
                    .refreshToken(refreshToken.getToken())
                    .build();
        }
        throw new NotFoundException(ExceptionMessages.REFRESH_TOKEN_EXPIRED);
    }
}
