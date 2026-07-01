package com.example.connectingyou.dto.platform.managementcontroller.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetTenantResponseDto {

    private Long tenantId;
    private String tenantName;
    private String address;
    private LocalDate onboardedOn;
    private Double platformFee;
    private String salesPocName;

}
