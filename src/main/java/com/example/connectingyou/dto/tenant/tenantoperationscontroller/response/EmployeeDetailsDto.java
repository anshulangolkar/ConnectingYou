package com.example.connectingyou.dto.tenant.tenantoperationscontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeDetailsDto {

    private Long employeeId;
    private String firstName;
    private String lastName;

}
