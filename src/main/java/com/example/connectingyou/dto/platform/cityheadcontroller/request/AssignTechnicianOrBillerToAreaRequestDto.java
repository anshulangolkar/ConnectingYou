package com.example.connectingyou.dto.platform.cityheadcontroller.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssignTechnicianOrBillerToAreaRequestDto {

    @NotNull
    private Long employeeId;

}
