package com.example.connectingyou.dto.platform.salespoccontroller.response;


import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OnBoardTenantResponseDto {

    private Long tenantId;
    private String tenantName;
    private String tenantAddress;
    private Long billingCycle;
    private LocalDate onBoardedOn;
    private Double platformFees;
    private String salesPocName;

}
