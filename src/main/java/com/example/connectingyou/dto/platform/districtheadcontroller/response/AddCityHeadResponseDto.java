package com.example.connectingyou.dto.platform.districtheadcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddCityHeadResponseDto {

    private Long cityId;
    private String cityName;
    private Long cityHeadId;
    private String cityHeadName;

}
