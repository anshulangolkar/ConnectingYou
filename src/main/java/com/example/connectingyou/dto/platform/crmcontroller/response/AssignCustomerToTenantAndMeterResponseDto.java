package com.example.connectingyou.dto.platform.crmcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssignCustomerToTenantAndMeterResponseDto {

    private Long tenantCustomerId;
    private String firstName;
    private String lastName;
    private Long tenantId;
    private String tenantName;
    private Long meterId;
    private String meterName;
    private Long areaId;
    private String areaName;


}
