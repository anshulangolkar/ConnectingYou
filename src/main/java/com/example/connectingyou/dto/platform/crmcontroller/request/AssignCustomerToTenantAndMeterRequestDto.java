package com.example.connectingyou.dto.platform.crmcontroller.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssignCustomerToTenantAndMeterRequestDto {

    private Long tenantId;
    private Long meterId;

}
