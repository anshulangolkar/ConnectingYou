package com.example.connectingyou.dto.platform.salespoccontroller.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InviteTenantPocRequestDto {

    @NotBlank(message = "Field cannot be empty")
    private String name;

    @NotBlank(message = "Field cannot be blank")
    @Email(message = "Enter a valid email Id")
    private String emailId;

}
