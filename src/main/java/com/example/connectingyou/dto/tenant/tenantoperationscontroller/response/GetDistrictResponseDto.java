package com.example.connectingyou.dto.tenant.tenantoperationscontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetDistrictResponseDto {

    private Long districtId;
    private String districtName;

}
