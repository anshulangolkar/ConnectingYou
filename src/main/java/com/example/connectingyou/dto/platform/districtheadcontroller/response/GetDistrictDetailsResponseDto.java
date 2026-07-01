package com.example.connectingyou.dto.platform.districtheadcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetDistrictDetailsResponseDto {

    private Long districtId;
    private String districtName;
    private boolean activeStatus;
    private Long stateId;
    private String stateName;
    private Long districtHeadId;
    private String districtHeadName;


}
