package com.example.connectingyou.dto.tenant.tenantoperationscontroller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GenerateCustomerMeterBillRequestDto {

  @NotBlank(message = "Should not be blank")
  private String status;
}
