package com.example.connectingyou.mappings.platform;

import com.example.connectingyou.dto.platform.customercontroller.response.DashboardResponseDto;
import com.example.connectingyou.dto.platform.customercontroller.response.GetCustomersTenantMetersResponseDto;
import com.example.connectingyou.entity.platform.Customer;
import com.example.connectingyou.entity.platform.TenantCustomer;
import com.example.connectingyou.entity.platform.Users;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerControllerMapping {

  public DashboardResponseDto dashboardResponse(
      List<TenantCustomer> customerTenants, Customer customer, Users user) {
    return DashboardResponseDto.builder()
        .customerId(customer.getCustomerId())
        .customerName(user.getFirstName() + " " + user.getLastName())
        .tenantDetails(getAllTenants(customerTenants))
        .build();
  }

  public DashboardResponseDto.TenantDetails tenantDetails(TenantCustomer tenantCustomer) {
    return DashboardResponseDto.TenantDetails.builder()
        .tenantId(tenantCustomer.getTenant().getTenantId())
        .tenantName(tenantCustomer.getTenant().getTenantName())
        .build();
  }

  public List<DashboardResponseDto.TenantDetails> getAllTenants(
      List<TenantCustomer> tenantCustomerList) {
    return tenantCustomerList.stream().map(this::tenantDetails).toList();
  }

  public GetCustomersTenantMetersResponseDto getCustomersTenantMetersResponse(
      TenantCustomer details) {
    return GetCustomersTenantMetersResponseDto.builder()
        .meterId(details.getMeterId())
        .meterName(details.getMeterName())
        .build();
  }

  public List<GetCustomersTenantMetersResponseDto> getAllMeters(List<TenantCustomer> meters) {
    return meters.stream().map(this::getCustomersTenantMetersResponse).toList();
  }
}
