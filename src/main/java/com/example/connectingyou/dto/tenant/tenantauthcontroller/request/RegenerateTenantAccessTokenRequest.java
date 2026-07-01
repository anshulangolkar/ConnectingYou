package com.example.connectingyou.dto.tenant.tenantauthcontroller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegenerateTenantAccessTokenRequest {

    @NotBlank(message = "Cannot be null")
    private String refreshToken;

}
