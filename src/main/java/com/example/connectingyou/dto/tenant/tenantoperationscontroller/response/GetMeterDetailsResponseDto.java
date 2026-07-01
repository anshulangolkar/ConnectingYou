package com.example.connectingyou.dto.tenant.tenantoperationscontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetMeterDetailsResponseDto {

    private Long meterId;
    private String meterName;
    private Float ratePerUnit;
    private Integer requiredNumberOfPhotos;
    private Integer requiredPhotoUploadInterval;
    private boolean isActive;

}
