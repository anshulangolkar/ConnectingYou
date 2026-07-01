package com.example.connectingyou.dto.platform.platformauthcontroller.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterUserRequestDto {

    @NotBlank(message = "Cannot be blank")
    private String firstName;

    @NotBlank(message = "Cannot be blank")
    private String lastName;

    @NotBlank(message = "Cannot be blank")
    @Email(message = "enter a valid email")
    private String email;

    @NotBlank(message = "Cannot be blank")
    private String password;

    @NotBlank(message = "Cannot be blank")
    private String confirmPassword;

    @NotBlank(message = "Cannot be blank")
    private String uniqueKey;

}
