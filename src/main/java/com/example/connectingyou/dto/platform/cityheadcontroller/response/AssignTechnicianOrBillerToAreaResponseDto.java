package com.example.connectingyou.dto.platform.cityheadcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssignTechnicianOrBillerToAreaResponseDto {

    private Long employeeId;
    private String employeeName;
    private CityDetailsResponseDto cityDetails;
    private GetAreaResponseDto areaDetails;

}
