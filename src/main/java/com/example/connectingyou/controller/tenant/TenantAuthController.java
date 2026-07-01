package com.example.connectingyou.controller.tenant;

import com.example.connectingyou.dto.tenant.tenantauthcontroller.request.RegenerateTenantAccessTokenRequest;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.request.RegisterTenantUserRequestDto;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.request.TenantLoginRequestDto;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.response.RegenerateTenantAccessTokenResponse;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.response.RegisterTenantUserResponseDto;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.response.TenantLoginResponseDto;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.tenant.TenantAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tenant/auth")
@RequiredArgsConstructor
public class TenantAuthController {

    private final TenantAuthService tenantAuthService;

    @PostMapping("/register")
    public ResponseEntity<ApplicationResponse<RegisterTenantUserResponseDto>> registerUser(
            @Valid @RequestBody RegisterTenantUserRequestDto request) {

        RegisterTenantUserResponseDto details = tenantAuthService.registerUser(request);

        ApplicationResponse<RegisterTenantUserResponseDto> response = new ApplicationResponse<>(HttpStatus.CREATED.value(),
                "User Registered Successfully",
                details);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<ApplicationResponse<TenantLoginResponseDto>> tenantLogin(
            @Valid @RequestBody TenantLoginRequestDto request) {

        TenantLoginResponseDto details = tenantAuthService.tenantLogin(request);

        ApplicationResponse<TenantLoginResponseDto> response = new ApplicationResponse<>(HttpStatus.OK.value(),
                "Logged in successfully",
                details);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApplicationResponse<RegenerateTenantAccessTokenResponse>> regenerateAccessToken(
            @Valid @RequestBody RegenerateTenantAccessTokenRequest request) {

        RegenerateTenantAccessTokenResponse details = tenantAuthService.regenerateAccessToken(request);

        ApplicationResponse<RegenerateTenantAccessTokenResponse> response = new ApplicationResponse<>(HttpStatus.OK.value(),
                "Access Token Generated Successfully",
                details);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
