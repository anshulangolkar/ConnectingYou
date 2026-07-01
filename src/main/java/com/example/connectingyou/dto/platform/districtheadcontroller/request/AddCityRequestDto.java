package com.example.connectingyou.dto.platform.districtheadcontroller.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddCityRequestDto {

    @NotBlank(message = "Should Not Be Blank")
    private String cityName;

}
