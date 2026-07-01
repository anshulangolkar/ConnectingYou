package com.example.connectingyou.dto.platform.managementcontroller.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddStateHeadRequestDto {

    @NotNull(message = "Should not be blank")
    private Long stateHeadId;

}
