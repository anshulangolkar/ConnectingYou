package com.example.connectingyou.dto.platform.crmcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetTenantsResponseDto {

    private Long tenantId;
    private String tenantName;

}
