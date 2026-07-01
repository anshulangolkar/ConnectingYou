package com.example.connectingyou.dto.platform.crmcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetMetersResponseDto {

    private Long meterId;
    private String meterName;
    private Float ratePerUnit;

}
