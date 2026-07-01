package com.example.connectingyou.dto.tenant.tenantoperationscontroller.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddMeterDetailsRequestDto {

    @NotBlank(message = "Cannot be blank")
    private String meterName;

    @NotNull(message = "required")
    private Float ratePerUnit;

    @NotNull(message = "required")
    private Integer numberOfPhotos;

    @NotNull(message = "required")
    private Integer photoUploadInterval;

}
