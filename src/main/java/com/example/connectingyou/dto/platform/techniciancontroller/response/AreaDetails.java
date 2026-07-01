package com.example.connectingyou.dto.platform.techniciancontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AreaDetails {

    private Long areaId;
    private String areaName;
    private Long cityId;
    private String cityName;
    private Long districtId;
    private String districtName;
    private Long stateId;
    private String stateName;
}
