package com.example.connectingyou.service.platform;

import com.example.connectingyou.dto.platform.districtheadcontroller.request.AddCityHeadRequestDto;
import com.example.connectingyou.dto.platform.districtheadcontroller.request.AddCityRequestDto;
import com.example.connectingyou.dto.platform.districtheadcontroller.request.ChangeCityDetailsRequestDto;
import com.example.connectingyou.dto.platform.districtheadcontroller.response.*;
import com.example.connectingyou.entity.platform.Users;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PathVariable;

public interface DistrictHeadService {
  AddCityResponseDto addCity(Long districtId, @Valid AddCityRequestDto request, Users user);

  Page<GetCityResponseDto> getAllCities(
      Long districtId, Users user, int page, int size, String search);

  AddCityHeadResponseDto addCityHead(
      Long districtId, Long cityId, @Valid AddCityHeadRequestDto request, UserDetails userDetails);

  GetCityDetailsResponseDto getCityDetails(
      @NotNull Long districtId, @NotNull Long cityId, Users user);

  Page<GetEmployeeDetailsResponseDto> getEmployeeDetails(
      @NotNull Long districtId, Users user, int page, int size, String search);

  GetDistrictDetailsResponseDto getDistrictDetails(@NotNull Long districtId, Users user);

  ChangeCityDetailsResponseDto changeCityDetails(
      @NotNull Long districtId,
      @NotNull Long cityId,
      @Valid ChangeCityDetailsRequestDto request,
      Users user);
}
