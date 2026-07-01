package com.example.connectingyou.mappings.tenant;

import com.example.connectingyou.constant.tenant.TenantRoles;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.request.RegisterTenantUserRequestDto;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.response.RegisterTenantUserResponseDto;
import com.example.connectingyou.dto.tenant.tenantauthcontroller.response.TenantLoginResponseDto;
import com.example.connectingyou.entity.tenant.TenantUsers;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class TenantAuthControllerMapping {

    public TenantUsers registerTenantUserToEntity(RegisterTenantUserRequestDto request, List<TenantRoles> roles){

        return TenantUsers.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(request.getPassword())
                .roles(roles)
                .joinedDate(LocalDate.now())
                .isActive(true)
                .build();
    }


    public RegisterTenantUserResponseDto registerTenantUserResponse(TenantUsers user){

        return RegisterTenantUserResponseDto.builder()
                .id(user.getTenantUserId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .emailId(user.getEmail())
                .roles(user.getRoles())
                .joinedDate(user.getJoinedDate())
                .build();
    }

    public TenantLoginResponseDto loginResponse(String accessToken, String refreshToken){

        return TenantLoginResponseDto.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

}
