package com.example.connectingyou.dto.platform.cityheadcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetAreaDetailsResponseDto {

    private Long areaId;
    private String areName;
    private boolean activeStatus;
    private Long cityId;
    private String cityName;
    private Long billerId;
    private String billerName;
    private Long technicianId;
    private String technicianName;


}
