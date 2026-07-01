package com.example.connectingyou.dto.platform.cityheadcontroller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddAreaRequestDto {

    @NotBlank(message = "Should not be blank")
    private String areaName;


}
