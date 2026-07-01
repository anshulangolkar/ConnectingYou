package com.example.connectingyou.dto.platform.crmcontroller.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MeterInstallationRequestDto {

    @NotNull(message = "Should Not be blank")
    private Long technicianId;

}
