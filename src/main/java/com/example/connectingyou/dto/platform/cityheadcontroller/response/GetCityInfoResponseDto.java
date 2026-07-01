package com.example.connectingyou.dto.platform.cityheadcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetCityInfoResponseDto {

    private Long cityId;
    private String cityName;
    private boolean activeStatus;
    private Long districtId;
    private String districtName;
    private Long cityHeadId;
    private String cityHeadName;

}
