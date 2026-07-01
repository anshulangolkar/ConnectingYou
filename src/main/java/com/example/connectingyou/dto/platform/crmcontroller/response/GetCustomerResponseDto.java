package com.example.connectingyou.dto.platform.crmcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GetCustomerResponseDto {

    private Long customerId;
    private String firstName;
    private String lastName;
    private String email;
    private boolean isActive;

}
