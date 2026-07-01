package com.example.connectingyou.controller.platform;

import com.example.connectingyou.dto.platform.managementcontroller.response.*;
import com.example.connectingyou.dto.platform.stateheadcontroller.request.AddDistrictHeadRequestDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.request.AddDistrictRequestDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.request.ChangeDistrictDetailsRequestDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.AddDistrictHeadResponseDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.AddDistrictResponseDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.GetDistrictDetailsResponseDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.GetDistrictResponseDto;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.platform.StateHeadService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/platform/state-head")
@RequiredArgsConstructor
public class StateHeadController {

  private final StateHeadService stateHeadService;

  @GetMapping("/states")
  public ResponseEntity<ApplicationResponse<Page<GetStateResponseDto>>> getAllStates(
      @AuthenticationPrincipal Users user,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetStateResponseDto> details = stateHeadService.getAllStates(user, page, size, search);

    ApplicationResponse<Page<GetStateResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched all states successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/states/{id}")
  public ResponseEntity<ApplicationResponse<GetStateDetailsResponseDto>> getStateDetails(
      @NotNull @PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails) {

    GetStateDetailsResponseDto state = stateHeadService.getStateDetails(id, userDetails);

    ApplicationResponse<GetStateDetailsResponseDto> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Fetched state Detail", state);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/states/{stateId}/district")
  public ResponseEntity<ApplicationResponse<AddDistrictResponseDto>> addDistrict(
      @NotNull @PathVariable Long stateId,
      @Valid @RequestBody AddDistrictRequestDto request,
      @AuthenticationPrincipal Users user) {

    AddDistrictResponseDto details = stateHeadService.addDistrict(stateId, request, user);

    ApplicationResponse<AddDistrictResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "District added successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @GetMapping("/states/{id}/district")
  public ResponseEntity<ApplicationResponse<Page<GetDistrictResponseDto>>> getAllDistricts(
      @NotNull @PathVariable Long id,
      @AuthenticationPrincipal UserDetails userDetails,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetDistrictResponseDto> stateList =
        stateHeadService.getAllDistricts(id, userDetails, page, size, search);

    ApplicationResponse<Page<GetDistrictResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched all the districts successfully", stateList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/states/{stateId}/district/{districtId}")
  public ResponseEntity<ApplicationResponse<GetDistrictDetailsResponseDto>> getDistrictDetails(
      @NotNull @PathVariable Long stateId,
      @NotNull @PathVariable Long districtId,
      @AuthenticationPrincipal Users user) {

    GetDistrictDetailsResponseDto stateList =
        stateHeadService.getDistrictDetails(stateId, districtId, user);

    ApplicationResponse<GetDistrictDetailsResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched all the districts successfully", stateList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/states/{stateId}/district/{districtId}/assign")
  public ResponseEntity<ApplicationResponse<AddDistrictHeadResponseDto>> addDistrictHead(
      @NotNull @PathVariable Long stateId,
      @NotNull @PathVariable Long districtId,
      @Valid @RequestBody AddDistrictHeadRequestDto request,
      @AuthenticationPrincipal Users user) {

    AddDistrictHeadResponseDto details =
        stateHeadService.addDistrictHead(stateId, districtId, request, user);

    ApplicationResponse<AddDistrictHeadResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "State Head Assigned Successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @GetMapping("/states/{id}/employees")
  public ResponseEntity<ApplicationResponse<Page<GetEmployeeResponse>>> getAllEmployees(
      @NotNull @PathVariable Long id,
      @RequestParam(required = false, defaultValue = "0") int page,
      @AuthenticationPrincipal Users user,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetEmployeeResponse> listEmployees =
        stateHeadService.getAllEmployees(id, user, page, size, search);

    ApplicationResponse<Page<GetEmployeeResponse>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched all the employees", listEmployees);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/states/{stateId}/employees/{employeeId}")
  public ResponseEntity<ApplicationResponse<GetEmployeeDetailsResponse>> getEmployeeDetails(
      @NotNull @PathVariable Long stateId,
      @NotNull @PathVariable Long employeeId,
      @AuthenticationPrincipal Users user) {

    GetEmployeeDetailsResponse employeeDetails =
        stateHeadService.getEmployeeDetails(stateId, employeeId, user);

    ApplicationResponse<GetEmployeeDetailsResponse> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched employee details", employeeDetails);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/states/{id}/district-heads")
  public ResponseEntity<ApplicationResponse<Page<GetEmployeeResponse>>> getAllDistrictHeads(
      @NotNull @PathVariable Long id,
      @RequestParam(required = false, defaultValue = "0") int page,
      @AuthenticationPrincipal Users user,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetEmployeeResponse> listEmployees =
        stateHeadService.getAllDistrictHeads(id, user, page, size, search);

    ApplicationResponse<Page<GetEmployeeResponse>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched all the DistrictHeads", listEmployees);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PatchMapping("/states/{stateId}/district/{districtId}")
  public ResponseEntity<ApplicationResponse<ChangeStateDetailsResponseDto>> changeDistrictDetails(
      @NotNull @PathVariable Long stateId,
      @NotNull @PathVariable Long districtId,
      @Valid @RequestBody ChangeDistrictDetailsRequestDto request,
      @AuthenticationPrincipal Users user) {

    ChangeStateDetailsResponseDto details =
        stateHeadService.changeDistrictDetails(stateId, districtId, request, user);

    ApplicationResponse<ChangeStateDetailsResponseDto> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Details changes successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }
}
