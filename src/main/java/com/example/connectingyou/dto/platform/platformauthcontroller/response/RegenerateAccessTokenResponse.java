package com.example.connectingyou.dto.platform.platformauthcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegenerateAccessTokenResponse {

    private String accessToken;
    private String refreshToken;

}
