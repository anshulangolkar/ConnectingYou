package com.example.connectingyou.dto.platform.districtheadcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddCityResponseDto {

    private Long cityId;
    private String cityName;
    private Long districtId;
    private String districtName;

}
