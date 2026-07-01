package com.example.connectingyou.dto.platform.platformauthcontroller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PlatformLoginRequestDto {

    @NotBlank(message = "Enter a valid email")
    private String email;

    @NotBlank(message = "Enter a valid password")
    private String password;


}
