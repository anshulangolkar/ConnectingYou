package com.example.connectingyou.dto.platform.stateheadcontroller.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetDistrictDetailsResponseDto {

    private Long id;
    private String name;
    private boolean status;
    private String state;
    private String districtHead;
    private List<String> cities;

}
