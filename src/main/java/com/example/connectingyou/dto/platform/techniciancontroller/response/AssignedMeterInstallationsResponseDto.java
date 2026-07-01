package com.example.connectingyou.dto.platform.techniciancontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssignedMeterInstallationsResponseDto {

    private Long customerId;
    private String customerName;
    private String mobileNo;
    private Long areaId;
    private String areaName;

}
