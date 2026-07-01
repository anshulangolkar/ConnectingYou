package com.example.connectingyou.dto.platform.managementcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetStateResponseDto {

    private Long stateId;
    private String stateName;

}
