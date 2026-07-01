package com.example.connectingyou.dto.platform.cityheadcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetAreaResponseDto {

    private Long areaId;
    private String areaName;
    private boolean activeStatus;

}
