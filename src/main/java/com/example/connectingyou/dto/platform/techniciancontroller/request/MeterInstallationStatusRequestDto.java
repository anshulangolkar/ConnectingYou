package com.example.connectingyou.dto.platform.techniciancontroller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MeterInstallationStatusRequestDto {

    @NotBlank(message = "Should not be blank")
    private String status;

}
