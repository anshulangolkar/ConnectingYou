package com.example.connectingyou.service.platform;

import com.example.connectingyou.dto.platform.cityheadcontroller.request.AddAreaRequestDto;
import com.example.connectingyou.dto.platform.cityheadcontroller.request.AssignTechnicianOrBillerToAreaRequestDto;
import com.example.connectingyou.dto.platform.cityheadcontroller.response.*;
import com.example.connectingyou.dto.platform.managementcontroller.response.GetEmployeeDetailsResponse;
import com.example.connectingyou.dto.platform.managementcontroller.response.GetEmployeeResponse;
import com.example.connectingyou.entity.platform.Users;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;

public interface CityHeadService {
  GetCityInfoResponseDto getCityDetails(Users user);

  AddAreaResponseDto addArea(Long cityId, @Valid AddAreaRequestDto request, Users user);

  Page<GetAreaResponseDto> getAllAreas(Long cityId, Users user, int page, int size, String search);

  GetAreaDetailsResponseDto getAreaDetails(@NotNull Long cityId, @NotNull Long areaId, Users user);

  Page<GetEmployeeResponse> getAllEmployees(
      @NotNull Long cityId, Users user, int page, int size, String search);

  AssignTechnicianOrBillerToAreaResponseDto assignTechnicianOrBiller(
      @NotNull Long cityId,
      @NotNull Long areaId,
      @Valid AssignTechnicianOrBillerToAreaRequestDto request,
      Users user);
}
