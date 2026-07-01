package com.example.connectingyou.dto.customertenant.response;

import com.example.connectingyou.constant.tenant.BillStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetAllMeterBillsResponseDto {

  private Long billId;
  private LocalDate billDate;
  private Float unitsConsumed;
  private Float ratePerUnit;
  private Float amountDue;
  private LocalDate dueDate;
  private BillStatus paymentStatus;
  private MeterDetailsResponseDto meterDetails;
  private CustomerDetailsResponseDto customerDetails;
}
