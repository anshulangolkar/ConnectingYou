package com.example.connectingyou.dto.platform.invitationcontroller.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OnboardEmployeeRequestDto {

    @NotBlank(message = "Field cannot be empty")
    private String name;

    @NotBlank(message = "Field cannot be blank")
    @Email(message = "Enter a valid email Id")
    private String emailId;

    @NotNull(message = "enter valid roles")
    private List<String> roles;

}
