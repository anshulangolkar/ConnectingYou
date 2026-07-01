package com.example.connectingyou.service.platform;

import com.example.connectingyou.dto.customertenant.response.GetAllMeterBillsResponseDto;
import com.example.connectingyou.dto.platform.customercontroller.response.DashboardResponseDto;
import com.example.connectingyou.dto.platform.customercontroller.response.GetCustomersTenantMetersResponseDto;
import com.example.connectingyou.entity.platform.Users;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CustomerService {
  DashboardResponseDto dashboard(Users user);

  List<GetCustomersTenantMetersResponseDto> getTenantMeters(@NotNull Long tenantId, Users user);

  Page<GetAllMeterBillsResponseDto> getAllMeterBills(
      @NotNull Long tenantId, Long meterId, Users user, int page, int size);
}
