package com.example.connectingyou.service.platform;

import com.example.connectingyou.dto.platform.crmcontroller.request.AssignCustomerToTenantAndMeterRequestDto;
import com.example.connectingyou.dto.platform.crmcontroller.request.MeterInstallationRequestDto;
import com.example.connectingyou.dto.platform.crmcontroller.response.*;
import com.example.connectingyou.entity.platform.Users;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;

public interface CrmService {
  Page<GetTenantsResponseDto> getAllTenants(int page, int size, String search);

  Page<GetMetersResponseDto> getAllMeters(Long tenantId, int page, int size, String search);

  AssignCustomerToTenantAndMeterResponseDto assignTenantAndMeterToCustomer(
      Long customerId, @Valid AssignCustomerToTenantAndMeterRequestDto request, Users user);

  Page<GetCustomerResponseDto> getAllCustomers(
      Long areaId, int page, int size, String search, Users user);

  GetCustomerDetailsResponseDto getCustomerDetails(
      @NotNull Long areaId,
      @NotNull Long customerId,
      int page,
      int size,
      String search,
      Users user);

  MeterInstallationResponseDto assignTechnicianForMeterInstallation(
      @NotNull Long installationId, MeterInstallationRequestDto request, Users user);

  Page<MeterInstallationResponseDto> getAllMeterInstallations(
      @NotNull Long areaId, Users user, int page, int size, String search);
}
