package com.example.connectingyou.controller.platform;

import com.example.connectingyou.dto.platform.cityheadcontroller.request.AddAreaRequestDto;
import com.example.connectingyou.dto.platform.cityheadcontroller.request.AssignTechnicianOrBillerToAreaRequestDto;
import com.example.connectingyou.dto.platform.cityheadcontroller.response.*;
import com.example.connectingyou.dto.platform.managementcontroller.response.GetEmployeeResponse;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.platform.CityHeadService;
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
@RequestMapping("/platform/city-head")
public class CityHeadController {

  private final CityHeadService cityHeadService;

  @GetMapping("/city")
  public ResponseEntity<ApplicationResponse<GetCityInfoResponseDto>> getCityDetails(
      @AuthenticationPrincipal Users user) {

    GetCityInfoResponseDto details = cityHeadService.getCityDetails(user);

    ApplicationResponse<GetCityInfoResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched City Details Successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/city/{cityId}/area")
  public ResponseEntity<ApplicationResponse<AddAreaResponseDto>> addArea(
      @PathVariable Long cityId,
      @Valid @RequestBody AddAreaRequestDto request,
      @AuthenticationPrincipal Users user) {

    AddAreaResponseDto details = cityHeadService.addArea(cityId, request, user);

    ApplicationResponse<AddAreaResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "New Area added successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @GetMapping("/city/{cityId}/area")
  public ResponseEntity<ApplicationResponse<Page<GetAreaResponseDto>>> getAllAreas(
      @PathVariable Long cityId,
      @AuthenticationPrincipal Users user,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetAreaResponseDto> details =
        cityHeadService.getAllAreas(cityId, user, page, size, search);

    ApplicationResponse<Page<GetAreaResponseDto>> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "New Area added successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/city/{cityId}/area/{areaId}")
  public ResponseEntity<ApplicationResponse<GetAreaDetailsResponseDto>> getAreaDetails(
      @NotNull @PathVariable Long cityId,
      @NotNull @PathVariable Long areaId,
      @AuthenticationPrincipal Users user) {

    GetAreaDetailsResponseDto details = cityHeadService.getAreaDetails(cityId, areaId, user);

    ApplicationResponse<GetAreaDetailsResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Area details retrieved successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/city/{cityId}/employees")
  public ResponseEntity<ApplicationResponse<Page<GetEmployeeResponse>>> getAllEmployees(
      @NotNull @PathVariable Long cityId,
      @AuthenticationPrincipal Users user,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetEmployeeResponse> details =
        cityHeadService.getAllEmployees(cityId, user, page, size, search);

    ApplicationResponse<Page<GetEmployeeResponse>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Area details retrieved successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/city/{cityId}/areas/{areaId}")
  public ResponseEntity<ApplicationResponse<AssignTechnicianOrBillerToAreaResponseDto>>
      assignTechnicianOrBiller(
          @NotNull @PathVariable Long cityId,
          @NotNull @PathVariable Long areaId,
          @Valid @RequestBody AssignTechnicianOrBillerToAreaRequestDto request,
          @AuthenticationPrincipal Users user) {

    AssignTechnicianOrBillerToAreaResponseDto details =
        cityHeadService.assignTechnicianOrBiller(cityId, areaId, request, user);

    ApplicationResponse<AssignTechnicianOrBillerToAreaResponseDto> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Assigned Successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }
}
