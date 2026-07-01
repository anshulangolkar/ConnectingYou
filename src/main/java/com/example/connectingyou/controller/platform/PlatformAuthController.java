package com.example.connectingyou.controller.platform;

import com.example.connectingyou.dto.platform.platformauthcontroller.request.PlatformLoginRequestDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.request.RegenerateAccessTokenRequest;
import com.example.connectingyou.dto.platform.platformauthcontroller.request.RegisterCustomerRequestDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.request.RegisterUserRequestDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.PlatformLoginResponseDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.RegenerateAccessTokenResponse;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.RegisterCustomerResponseDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.RegisterUserResponseDto;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.platform.PlatformAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/platform/auth/")
@RequiredArgsConstructor
public class PlatformAuthController {

  private final PlatformAuthService platformAuthService;

  @PostMapping("/login")
  public ResponseEntity<ApplicationResponse<PlatformLoginResponseDto>> platformLogin(
      @Valid @RequestBody PlatformLoginRequestDto request) {

    PlatformLoginResponseDto details = platformAuthService.platformLogin(request);

    ApplicationResponse<PlatformLoginResponseDto> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Logged in successfully", details);

    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/register")
  public ResponseEntity<ApplicationResponse<RegisterUserResponseDto>> registerUser(
      @Valid @RequestBody RegisterUserRequestDto request) {

    RegisterUserResponseDto details = platformAuthService.registerUser(request);

    ApplicationResponse<RegisterUserResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "User Registered Successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @PostMapping("/refresh")
  public ResponseEntity<ApplicationResponse<RegenerateAccessTokenResponse>> regenerateAccessToken(
      @Valid @RequestBody RegenerateAccessTokenRequest request) {

    RegenerateAccessTokenResponse details = platformAuthService.regenerateAccessToken(request);

    ApplicationResponse<RegenerateAccessTokenResponse> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Access Token Generated Successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/register/customers")
  ResponseEntity<ApplicationResponse<RegisterCustomerResponseDto>> registerCustomer(
      @Valid @RequestBody RegisterCustomerRequestDto request) {

    RegisterCustomerResponseDto details = platformAuthService.registerCustomer(request);

    ApplicationResponse<RegisterCustomerResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "Customer registered successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }
}
