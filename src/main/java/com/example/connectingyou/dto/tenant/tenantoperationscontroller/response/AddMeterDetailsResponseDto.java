package com.example.connectingyou.dto.tenant.tenantoperationscontroller.response;

import jakarta.persistence.Column;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddMeterDetailsResponseDto {

    private Long meterId;
    private String meterName;
    private Float ratePerUnit;
    private Integer numberOfPhotos;
    private Integer photoUploadInterval;
    private boolean isActive;

}
