package com.example.connectingyou.dto.platform.districtheadcontroller.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetCityDetailsResponseDto {

    private Long cityId;
    private String cityName;
    private Long cityHeadId;
    private String cityHeadName;
    private List<String> areas;

}
