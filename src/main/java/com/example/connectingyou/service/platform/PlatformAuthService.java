package com.example.connectingyou.service.platform;

import com.example.connectingyou.dto.platform.platformauthcontroller.request.PlatformLoginRequestDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.request.RegenerateAccessTokenRequest;
import com.example.connectingyou.dto.platform.platformauthcontroller.request.RegisterCustomerRequestDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.request.RegisterUserRequestDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.PlatformLoginResponseDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.RegenerateAccessTokenResponse;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.RegisterCustomerResponseDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.RegisterUserResponseDto;
import jakarta.validation.Valid;
import org.springframework.security.core.userdetails.UserDetails;

public interface PlatformAuthService {
  PlatformLoginResponseDto platformLogin(@Valid PlatformLoginRequestDto request);

  RegisterUserResponseDto registerUser(@Valid RegisterUserRequestDto request);

  RegenerateAccessTokenResponse regenerateAccessToken(@Valid RegenerateAccessTokenRequest request);

  RegisterCustomerResponseDto registerCustomer(@Valid RegisterCustomerRequestDto request);
}
