package com.example.connectingyou.mappings.platform;

import com.example.connectingyou.dto.platform.billercontroller.response.GetCustomerMetersResponseDto;
import com.example.connectingyou.dto.platform.billercontroller.response.MeterDetailsDto;
import com.example.connectingyou.dto.platform.crmcontroller.response.GetCustomerResponseDto;
import com.example.connectingyou.entity.platform.TenantCustomer;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BillerControllerMapping {

  public MeterDetailsDto meterDetails(TenantCustomer tenantCustomer) {
    return MeterDetailsDto.builder()
        .tenantId(tenantCustomer.getTenant().getTenantId())
        .tenantName(tenantCustomer.getTenant().getTenantName())
        .meterId(tenantCustomer.getMeterId())
        .meterName(tenantCustomer.getMeterName())
        .build();
  }

  public List<MeterDetailsDto> allMeterDetails(List<TenantCustomer> tenantCustomers) {
    return tenantCustomers.stream().map(this::meterDetails).toList();
  }

  public GetCustomerMetersResponseDto getCustomerMetersResponse(
      GetCustomerResponseDto customerResponse, List<TenantCustomer> tenantCustomers) {
    return GetCustomerMetersResponseDto.builder()
        .customerDetails(customerResponse)
        .meterDetails(allMeterDetails(tenantCustomers))
        .build();
  }
}
