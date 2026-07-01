package com.example.connectingyou.dto.platform.managementcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddStateHeadResponseDto {

    private Long stateId;
    private String stateName;
    private Long stateHeadId;
    private String stateHeadName;

}
