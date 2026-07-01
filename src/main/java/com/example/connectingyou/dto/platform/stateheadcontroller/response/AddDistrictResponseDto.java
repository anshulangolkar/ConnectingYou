package com.example.connectingyou.dto.platform.stateheadcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddDistrictResponseDto {

    private Long districtId;
    private String districtName;
    private Long stateId;
    private String stateName;

}
