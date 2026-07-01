package com.example.connectingyou.dto.platform.managementcontroller.response;

import com.example.connectingyou.entity.platform.District;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddStateResponseDto {

    private Long stateId;
    private String stateName;
    private String stateHead;
    private List<District> districts;


}
