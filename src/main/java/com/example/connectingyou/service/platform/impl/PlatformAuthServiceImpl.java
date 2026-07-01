package com.example.connectingyou.service.platform.impl;

import com.example.connectingyou.config.TenantContext;
import com.example.connectingyou.constant.platform.InvitationStatus;
import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.dto.platform.platformauthcontroller.request.PlatformLoginRequestDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.request.RegenerateAccessTokenRequest;
import com.example.connectingyou.dto.platform.platformauthcontroller.request.RegisterCustomerRequestDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.request.RegisterUserRequestDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.PlatformLoginResponseDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.RegenerateAccessTokenResponse;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.RegisterCustomerResponseDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.RegisterUserResponseDto;
import com.example.connectingyou.entity.platform.*;
import com.example.connectingyou.exception.*;
import com.example.connectingyou.mappings.platform.AuthControllerMapping;
import com.example.connectingyou.repository.platform.*;
import com.example.connectingyou.service.platform.PlatformAuthService;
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
public class PlatformAuthServiceImpl implements PlatformAuthService {

  private final AuthenticationManager authenticationManager;
  private final JwtUtil jwtUtil;
  private final AuthControllerMapping authControllerMapping;
  private final UsersRepository usersRepository;
  private final PasswordEncoder passwordEncoder;
  private final InvitationRepository invitationRepository;
  private final PlatformRefreshTokenRepository platformRefreshTokenRepository;
  private final CustomerRepository customerRepository;
  private final AreaRepository areaRepository;

  @Override
  public PlatformLoginResponseDto platformLogin(PlatformLoginRequestDto request) {

    Authentication authentication = null;

    try {

      authentication =
          authenticationManager.authenticate(
              new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

      UserDetails userDetails = (UserDetails) authentication.getPrincipal();

      if (userDetails == null) {
        throw new AuthenticationException(ExceptionMessages.AUTHENTICATION_EXCEPTION);
      }

    } catch (Exception e) {
      throw new AuthenticationException(ExceptionMessages.AUTHENTICATION_EXCEPTION);
    }

    Users users = findUserByEmail(request.getEmail());

    String accessToken = jwtUtil.generatePlatformToken(users);
    String refreshToken = jwtUtil.generatePlatformRefreshToken(users);

    return authControllerMapping.loginResponse(accessToken, refreshToken);
  }

  @Override
  public RegisterUserResponseDto registerUser(RegisterUserRequestDto request) {

    if (!request.getPassword().equals(request.getConfirmPassword())) {
      throw new IncorrectPasswordException(ExceptionMessages.PASSWORD_NOT_MATCHED);
    }

    request.setPassword(passwordEncoder.encode(request.getPassword()));

    Invitation invitation =
        invitationRepository
            .findByUniqueKey(request.getUniqueKey())
            .orElseThrow(
                () -> new InvalidInvitationException(ExceptionMessages.INVALID_INVITATION));

    if (invitation.getRoles().contains(Role.CUSTOMER)) {
      throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
    }

    if (!request.getEmail().equals(invitation.getEmail())) {
      throw new InvalidInvitationException(ExceptionMessages.INVALID_INVITATION);
    }

    if (invitation.getExpiresAt().isBefore(LocalDateTime.now())) {
      throw new InvalidInvitationException(ExceptionMessages.EXPIRED_INVITATION);
    }

    Users user =
        usersRepository.save(
            authControllerMapping.registerUserToEntity(
                request, new ArrayList<>(invitation.getRoles())));

    invitation.setInvitationStatus(InvitationStatus.ACCEPTED);
    invitationRepository.save(invitation);

    return authControllerMapping.registerUserToDto(user);
  }

  @Override
  public RegenerateAccessTokenResponse regenerateAccessToken(RegenerateAccessTokenRequest request) {

    PlatformRefreshToken refreshToken =
        platformRefreshTokenRepository
            .findByToken(request.getRefreshToken())
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.REFRESH_TOKEN_NOT_FOUND));

    if (jwtUtil.isPlatformRefreshTokenValid(refreshToken)) {
      Users user = refreshToken.getUser();
      String accessToken = jwtUtil.generatePlatformToken(user);

      return RegenerateAccessTokenResponse.builder()
          .accessToken(accessToken)
          .refreshToken(refreshToken.getToken())
          .build();
    }
    throw new NotFoundException(ExceptionMessages.REFRESH_TOKEN_EXPIRED);
  }

  @Override
  public RegisterCustomerResponseDto registerCustomer(RegisterCustomerRequestDto request) {

    if (!request.getPassword().equals(request.getConfirmPassword())) {
      throw new IncorrectPasswordException(ExceptionMessages.PASSWORD_NOT_MATCHED);
    }

    request.setPassword(passwordEncoder.encode(request.getPassword()));

    Invitation invitation =
        invitationRepository
            .findByUniqueKey(request.getUniqueKey())
            .orElseThrow(
                () -> new InvalidInvitationException(ExceptionMessages.INVALID_INVITATION));

    if (!invitation.getRoles().contains(Role.CUSTOMER)) {
      throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
    }

    if (!request.getEmail().equals(invitation.getEmail())) {
      throw new InvalidInvitationException(ExceptionMessages.INVALID_INVITATION);
    }

    if (invitation.getExpiresAt().isBefore(LocalDateTime.now())) {
      throw new InvalidInvitationException(ExceptionMessages.EXPIRED_INVITATION);
    }

    Area area =
        areaRepository
            .findById(request.getAreaId())
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.AREA_NOT_FOUND));

    Users user =
        usersRepository.save(
            Users.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(request.getPassword())
                .roles(new ArrayList<>(invitation.getRoles()))
                .isActive(true)
                .build());

    Customer customer =
        customerRepository.save(
            Customer.builder()
                .address(request.getAddress())
                .mobileNo(request.getMobileNo())
                .user(user)
                .area(area)
                .build());

    invitation.setInvitationStatus(InvitationStatus.ACCEPTED);
    invitationRepository.save(invitation);

    return authControllerMapping.registerCustomerToDto(user, customer, area);
  }

  private Users findUserByEmail(String email) {
    return usersRepository
        .findByEmail(email)
        .orElseThrow(() -> new UserNotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));
  }
}
