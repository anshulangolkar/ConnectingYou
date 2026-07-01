package com.example.connectingyou.dto.platform.platformauthcontroller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegenerateAccessTokenRequest {

    @NotBlank(message = "Cannot be null")
    private String refreshToken;

}
