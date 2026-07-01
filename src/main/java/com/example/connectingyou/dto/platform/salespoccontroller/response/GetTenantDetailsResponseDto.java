package com.example.connectingyou.dto.platform.salespoccontroller.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetTenantDetailsResponseDto {

    private Long tenantId;
    private String tenantName;
    private String tenantSchemaName;
    private String tenantAddress;
    private String billingCycle;
    private LocalDate onBoardedOn;
    private String platformFees;
    private String salesPocName;

}
