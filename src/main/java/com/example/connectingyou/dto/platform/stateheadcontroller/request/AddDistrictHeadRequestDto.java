package com.example.connectingyou.dto.platform.stateheadcontroller.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddDistrictHeadRequestDto {

    @NotNull(message = "Should not be blank!")
    private Long districtHeadId;

}
