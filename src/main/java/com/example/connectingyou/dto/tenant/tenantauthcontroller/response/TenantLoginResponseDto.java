package com.example.connectingyou.dto.tenant.tenantauthcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TenantLoginResponseDto {

    private String accessToken;
    private String refreshToken;

}
