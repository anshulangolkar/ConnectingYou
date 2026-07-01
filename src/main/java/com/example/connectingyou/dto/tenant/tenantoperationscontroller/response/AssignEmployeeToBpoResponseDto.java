package com.example.connectingyou.dto.tenant.tenantoperationscontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssignEmployeeToBpoResponseDto {

    private Long bpoId;
    private String bpoName;
    private EmployeeDetailsDto employeeDetails;
    private GetStateResponseDto stateDetails;
    private EmployeeDetailsDto bpoCreatedBy;

}
