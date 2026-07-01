package com.example.connectingyou.dto.platform.stateheadcontroller.response;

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
