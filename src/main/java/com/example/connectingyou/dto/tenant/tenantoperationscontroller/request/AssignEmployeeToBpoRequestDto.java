package com.example.connectingyou.dto.tenant.tenantoperationscontroller.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssignEmployeeToBpoRequestDto {

    @NotNull(message = "Should not be blank")
    private Long employeeId;

    @NotNull(message = "Should not be blank")
    private Long stateId;

    @NotNull(message = "Should not be blank")
    private Long districtId;

    @NotNull(message = "Should not be blank")
    private Long cityId;

}
