package com.example.connectingyou.dto.tenant.tenantoperationscontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetBpoDetailsResponseDto {

    private GetBpoResponseDto bpoDetails;
    private EmployeeDetailsDto createdBy;
    private Long numberOfEmployees;

}
