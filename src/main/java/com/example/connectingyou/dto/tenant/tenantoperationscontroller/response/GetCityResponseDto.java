package com.example.connectingyou.dto.tenant.tenantoperationscontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetCityResponseDto {

    private Long cityId;
    private String cityName;

}
