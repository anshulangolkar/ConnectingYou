package com.example.connectingyou.dto.platform.techniciancontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TenantAndMeterDetails {

    private Long tenantId;
    private String tenantName;
    private Long meterId;
    private String meterName;

}
