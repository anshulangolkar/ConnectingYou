package com.example.connectingyou.dto.platform.managementcontroller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChangeStateDetailsRequest {

    @NotBlank(message = "Should not be blank")
    private String stateName;

}
