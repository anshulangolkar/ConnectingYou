package com.example.connectingyou.dto.platform.customercontroller.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DashboardResponseDto {

  private Long customerId;
  private String customerName;
  private List<TenantDetails> tenantDetails;

  @Getter
  @Setter
  @AllArgsConstructor
  @NoArgsConstructor
  @Builder
  public static class TenantDetails {

    private Long tenantId;
    private String tenantName;
  }
}
