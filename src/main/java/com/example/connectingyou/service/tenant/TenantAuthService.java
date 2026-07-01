package com.example.connectingyou.service.tenant;

import com.example.connectingyou.dto.tenant.tenantauthcontroller.request.RegenerateTenantAccessTokenRequest;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.request.RegisterTenantUserRequestDto;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.request.TenantLoginRequestDto;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.response.RegenerateTenantAccessTokenResponse;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.response.RegisterTenantUserResponseDto;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.response.TenantLoginResponseDto;
import jakarta.validation.Valid;

public interface TenantAuthService {
    RegisterTenantUserResponseDto registerUser(@Valid RegisterTenantUserRequestDto request);

    TenantLoginResponseDto tenantLogin(@Valid TenantLoginRequestDto request);

    RegenerateTenantAccessTokenResponse regenerateAccessToken(@Valid RegenerateTenantAccessTokenRequest request);
}
