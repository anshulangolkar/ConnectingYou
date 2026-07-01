package com.example.connectingyou.service.platform;

import com.example.connectingyou.dto.platform.managementcontroller.response.*;
import com.example.connectingyou.dto.platform.stateheadcontroller.request.AddDistrictHeadRequestDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.request.AddDistrictRequestDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.request.ChangeDistrictDetailsRequestDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.AddDistrictHeadResponseDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.AddDistrictResponseDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.GetDistrictDetailsResponseDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.GetDistrictResponseDto;
import com.example.connectingyou.entity.platform.Users;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.security.core.userdetails.UserDetails;

public interface StateHeadService {
  AddDistrictResponseDto addDistrict(
      Long stateId, @Valid AddDistrictRequestDto request, Users user);

  Page<GetDistrictResponseDto> getAllDistricts(
      Long id, UserDetails userDetails, int page, int size, String search);

  AddDistrictHeadResponseDto addDistrictHead(
      Long stateId, Long districtId, @Valid AddDistrictHeadRequestDto request, Users user);

  Page<GetStateResponseDto> getAllStates(Users user, int page, int size, String search);

  GetStateDetailsResponseDto getStateDetails(@NotNull Long id, UserDetails userDetails);

  GetDistrictDetailsResponseDto getDistrictDetails(
      @NotNull Long stateId, @NotNull Long districtId, Users user);

  Page<GetEmployeeResponse> getAllEmployees(
      @NotNull Long id, Users user, int page, int size, String search);

  GetEmployeeDetailsResponse getEmployeeDetails(
      @NotNull Long stateId, @NotNull Long employeeId, Users user);

  Page<GetEmployeeResponse> getAllDistrictHeads(
      @NotNull Long id, Users user, int page, int size, String search);

  ChangeStateDetailsResponseDto changeDistrictDetails(
      @NotNull Long stateId,
      @NotNull Long districtId,
      @Valid ChangeDistrictDetailsRequestDto request,
      Users user);
}
