package com.example.connectingyou.dto.platform.districtheadcontroller.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddCityHeadRequestDto {

    @NotNull(message = "Should not be blank!")
    private Long cityHeadId;

}
