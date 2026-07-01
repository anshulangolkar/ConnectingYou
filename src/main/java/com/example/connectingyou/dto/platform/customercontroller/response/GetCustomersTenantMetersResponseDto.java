package com.example.connectingyou.dto.platform.customercontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetCustomersTenantMetersResponseDto {

  private Long meterId;
  private String meterName;
}
