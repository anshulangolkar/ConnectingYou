package com.example.connectingyou.dto.tenant.tenantoperationscontroller.response;

import com.example.connectingyou.constant.tenant.BillStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GenerateCustomerMeterBillResponseDto {

  private Long customerBillId;
  private LocalDate billDate;
  private Float unitsConsumed;
  private Float ratePerUnit;
  private Float amountDue;
  private LocalDate dueDate;
  private BillStatus paymentStatus;
  private CustomerDetails customerDetails;
  private MeterDetails meterDetails;

  @Getter
  @Setter
  @AllArgsConstructor
  @NoArgsConstructor
  @Builder
  public static class CustomerDetails {

    private Long customerId;
    private String customerName;
    private String email;
  }

  @Getter
  @Setter
  @AllArgsConstructor
  @NoArgsConstructor
  @Builder
  public static class MeterDetails {

    private Long meterId;
    private String meterName;
  }
}
