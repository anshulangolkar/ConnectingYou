package com.example.connectingyou.dto.tenant.tenantoperationscontroller.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetDistrictAndCitiesResponseDto {

    GetDistrictResponseDto districtDetails;
    List<GetCityResponseDto> cityList;


}
