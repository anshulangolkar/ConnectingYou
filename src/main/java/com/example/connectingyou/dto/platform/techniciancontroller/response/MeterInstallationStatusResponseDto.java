package com.example.connectingyou.dto.platform.techniciancontroller.response;

import com.example.connectingyou.constant.platform.MeterInstallationStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MeterInstallationStatusResponseDto {

    private Long installationId;
    private MeterInstallationStatus status;
    private CustomerDetails customerDetails;
    private TenantAndMeterDetails tenantAndMeterDetails;

}
