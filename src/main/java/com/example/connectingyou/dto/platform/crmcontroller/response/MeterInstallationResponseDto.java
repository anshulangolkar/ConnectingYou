package com.example.connectingyou.dto.platform.crmcontroller.response;

import com.example.connectingyou.constant.platform.MeterInstallationStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MeterInstallationResponseDto {

    private Long installationId;
    private String customerName;
    private Long tenantId;
    private String tenantName;
    private Long meterId;
    private String meterName;
    private MeterInstallationStatus status;
    private Long technicianId;
    private String technicianName;

}
