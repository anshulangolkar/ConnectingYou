package com.example.connectingyou.dto.platform.managementcontroller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddStateRequestDto {

    @NotBlank(message = "Should not be blank")
    private String stateName;

}
