package com.example.connectingyou.dto.platform.districtheadcontroller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChangeCityDetailsRequestDto {

    @NotBlank(message = "Should Not be blank")
    private String cityName;

}
