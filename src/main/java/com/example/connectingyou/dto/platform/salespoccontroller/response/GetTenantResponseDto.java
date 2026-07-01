package com.example.connectingyou.dto.platform.salespoccontroller.response;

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
    private LocalDate onBoardedOn;
    private String salesPocName;

}
