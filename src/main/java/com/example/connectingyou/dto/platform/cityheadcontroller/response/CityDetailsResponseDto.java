package com.example.connectingyou.dto.platform.cityheadcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CityDetailsResponseDto {

    private Long cityId;
    private String cityName;
    private boolean isActive;

}
