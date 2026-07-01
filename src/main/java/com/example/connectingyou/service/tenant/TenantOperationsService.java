package com.example.connectingyou.service.tenant;

import com.example.connectingyou.dto.platform.crmcontroller.response.GetMetersResponseDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.AddMeterDetailsRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.AssignEmployeeToBpoRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.CreateBpoRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.GenerateCustomerMeterBillRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.response.*;
import com.example.connectingyou.entity.tenant.TenantUsers;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TenantOperationsService {
  List<GetStateResponseDto> getAllStates();

  CreateBpoResponseDto createBpo(CreateBpoRequestDto request, TenantUsers user);

  AddMeterDetailsResponseDto addMeter(@Valid AddMeterDetailsRequestDto request, TenantUsers user);

  Page<GetBpoResponseDto> getAllBpoList(TenantUsers user, int page, int size, String search);

  GetStateAndDistrictResponseDto getAllDistricts(Long stateId);

  GetDistrictAndCitiesResponseDto getAllCities(@NotNull Long stateId, @NotNull Long districtId);

  AssignEmployeeToBpoResponseDto assignEmployeeToBpo(
      @NotNull Long bpoId, AssignEmployeeToBpoRequestDto request, TenantUsers user);

  GetBpoDetailsResponseDto getBpoDetails(@NotNull Long bpoId);

  Page<GetMetersResponseDto> getAllMeters(int page, int size, String search);

  GetMeterDetailsResponseDto getMeterDetails(@NotNull Long meterId);

  GenerateCustomerMeterBillResponseDto generateCustomerBill(
      @NotNull Long meterReadingId, @Valid GenerateCustomerMeterBillRequestDto request);
}
