package com.example.connectingyou.dto.platform.stateheadcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddDistrictHeadResponseDto {

    private Long districtId;
    private String districtName;
    private Long districtHeadId;
    private String districtHeadName;

}
