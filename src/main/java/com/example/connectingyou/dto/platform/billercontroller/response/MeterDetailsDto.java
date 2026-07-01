package com.example.connectingyou.dto.platform.billercontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MeterDetailsDto {

    private Long meterId;
    private String meterName;
    private Long tenantId;
    private String tenantName;
}
