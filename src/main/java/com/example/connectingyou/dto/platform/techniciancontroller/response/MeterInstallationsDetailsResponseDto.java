package com.example.connectingyou.dto.platform.techniciancontroller.response;

import com.example.connectingyou.constant.platform.MeterInstallationStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MeterInstallationsDetailsResponseDto {

    private Long installationId;
    private MeterInstallationStatus installationStatus;
    private CustomerDetails customerDetails;
    private AreaDetails areaDetails;
    private TenantAndMeterDetails tenantAndMeterDetails;
    private CrmDetails crmDetails;

}
