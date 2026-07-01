package com.example.connectingyou.dto.platform.stateheadcontroller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChangeDistrictDetailsRequestDto {

    @NotBlank(message = "Should Not be blank")
    private String districtName;

}
