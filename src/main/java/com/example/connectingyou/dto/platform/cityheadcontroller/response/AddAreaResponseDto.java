package com.example.connectingyou.dto.platform.cityheadcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddAreaResponseDto {

    private Long areaId;
    private String areaName;
    private boolean activeStatus;
    private Long cityId;
    private String cityName;

}
