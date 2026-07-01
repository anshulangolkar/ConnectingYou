package com.example.connectingyou.dto.platform.platformauthcontroller.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RegisterCustomerRequestDto {

    @NotBlank(message = "Cannot be blank")
    private String firstName;

    @NotBlank(message = "Cannot be blank")
    private String lastName;

    @NotBlank(message = "Cannot be blank")
    @Email(message = "enter a valid email")
    private String email;

    @NotBlank(message = "Cannot be blank")
    private String address;

    @NotBlank(message = "Cannot be blank")
    private String mobileNo;

    @NotNull(message = "Cannot be null")
    private Long areaId;

    @NotBlank(message = "Cannot be blank")
    private String password;

    @NotBlank(message = "Cannot be blank")
    private String confirmPassword;

    @NotBlank(message = "Cannot be blank")
    private String uniqueKey;

}
