package com.example.connectingyou.controller.platform;

import com.example.connectingyou.dto.platform.districtheadcontroller.request.AddCityHeadRequestDto;
import com.example.connectingyou.dto.platform.districtheadcontroller.request.AddCityRequestDto;
import com.example.connectingyou.dto.platform.districtheadcontroller.request.ChangeCityDetailsRequestDto;
import com.example.connectingyou.dto.platform.districtheadcontroller.response.*;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.platform.DistrictHeadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/platform/district-head")
@Tag(name = "District Head related API's")
public class DistrictHeadController {

  private final DistrictHeadService districtHeadService;

  @PostMapping("/districts/{districtId}/city")
  @Operation(
      summary = "Add a new City",
      description = "This will allow the 'ADMIN', 'STATE HEAD' & 'DISTRICT HEAD' to add a new city")
  public ResponseEntity<ApplicationResponse<AddCityResponseDto>> addCity(
      @NotNull @PathVariable Long districtId,
      @Valid @RequestBody AddCityRequestDto request,
      @AuthenticationPrincipal Users user) {

    AddCityResponseDto details = districtHeadService.addCity(districtId, request, user);

    ApplicationResponse<AddCityResponseDto> response =
        new ApplicationResponse<>(HttpStatus.CREATED.value(), "City added successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @GetMapping("/districts/{districtId}/city")
  @Operation(
      summary = "Get a list of city",
      description =
          "This will allow the 'ADMIN', 'STATE HEAD' & 'DISTRICT HEAD' to get the list of cities whom they provide services to."
              + "This also includes pagination, sizing & searching.")
  public ResponseEntity<ApplicationResponse<Page<GetCityResponseDto>>> getAllCities(
      @NotNull @PathVariable Long districtId,
      @AuthenticationPrincipal Users user,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetCityResponseDto> stateList =
        districtHeadService.getAllCities(districtId, user, page, size, search);

    ApplicationResponse<Page<GetCityResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched all the cities successfully", stateList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/districts/{districtId}")
  public ResponseEntity<ApplicationResponse<GetDistrictDetailsResponseDto>> getDistrictDetails(
      @NotNull @PathVariable Long districtId, @AuthenticationPrincipal Users user) {

    GetDistrictDetailsResponseDto details =
        districtHeadService.getDistrictDetails(districtId, user);

    ApplicationResponse<GetDistrictDetailsResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "District Details retrieved successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/districts/{districtId}/city/{cityId}/assign")
  public ResponseEntity<ApplicationResponse<AddCityHeadResponseDto>> addCityHead(
      @NotNull @PathVariable Long districtId,
      @NotNull @PathVariable Long cityId,
      @Valid @RequestBody AddCityHeadRequestDto request,
      @AuthenticationPrincipal Users user) {

    AddCityHeadResponseDto details =
        districtHeadService.addCityHead(districtId, cityId, request, user);

    ApplicationResponse<AddCityHeadResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "State Head Assigned Successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @PatchMapping("/districts/{districtId}/city/{cityId}")
  public ResponseEntity<ApplicationResponse<ChangeCityDetailsResponseDto>> changeCityDetails(
      @NotNull @PathVariable Long districtId,
      @NotNull @PathVariable Long cityId,
      @Valid @RequestBody ChangeCityDetailsRequestDto request,
      @AuthenticationPrincipal Users user) {

    ChangeCityDetailsResponseDto details =
        districtHeadService.changeCityDetails(districtId, cityId, request, user);

    ApplicationResponse<ChangeCityDetailsResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "City details updated successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @GetMapping("/districts/{districtId}/city/{cityId}")
  public ResponseEntity<ApplicationResponse<GetCityDetailsResponseDto>> getCityDetails(
      @NotNull @PathVariable Long districtId,
      @NotNull @PathVariable Long cityId,
      @AuthenticationPrincipal Users user) {

    GetCityDetailsResponseDto details =
        districtHeadService.getCityDetails(districtId, cityId, user);

    ApplicationResponse<GetCityDetailsResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "City Details fetched successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/districts/{districtId}/employees")
  public ResponseEntity<ApplicationResponse<Page<GetEmployeeDetailsResponseDto>>>
      getEmployeeDetails(
          @NotNull @PathVariable Long districtId,
          @AuthenticationPrincipal Users user,
          @RequestParam(required = false, defaultValue = "0") int page,
          @RequestParam(required = false, defaultValue = "8") int size,
          @RequestParam(required = false) String search) {

    Page<GetEmployeeDetailsResponseDto> details =
        districtHeadService.getEmployeeDetails(districtId, user, page, size, search);

    ApplicationResponse<Page<GetEmployeeDetailsResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "City Details fetched successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }
}
