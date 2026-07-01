package com.example.connectingyou.dto.platform.stateheadcontroller.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddDistrictRequestDto {

    @NotBlank(message = "Should not be blank")
    private String districtName;

}
