package com.example.connectingyou.controller.tenant;

import com.example.connectingyou.dto.platform.crmcontroller.response.GetMetersResponseDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.AddMeterDetailsRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.AssignEmployeeToBpoRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.CreateBpoRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.GenerateCustomerMeterBillRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.response.*;
import com.example.connectingyou.entity.tenant.TenantUsers;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.tenant.TenantOperationsService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tenant/operations")
public class TenantOperationsController {

  private final TenantOperationsService tenantOperationsService;

  @PostMapping("/bpo")
  public ResponseEntity<ApplicationResponse<CreateBpoResponseDto>> createBpo(
      @Valid @RequestBody CreateBpoRequestDto request, @AuthenticationPrincipal TenantUsers user) {

    CreateBpoResponseDto details = tenantOperationsService.createBpo(request, user);

    ApplicationResponse<CreateBpoResponseDto> response =
        new ApplicationResponse<>(HttpStatus.CREATED.value(), "BPO Created Successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @PostMapping("/bpo/{bpoId}/assign")
  public ResponseEntity<ApplicationResponse<AssignEmployeeToBpoResponseDto>> assignEmployeeToBpo(
      @NotNull @PathVariable Long bpoId,
      @RequestBody AssignEmployeeToBpoRequestDto request,
      @AuthenticationPrincipal TenantUsers user) {

    AssignEmployeeToBpoResponseDto details =
        tenantOperationsService.assignEmployeeToBpo(bpoId, request, user);

    ApplicationResponse<AssignEmployeeToBpoResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "Assigned employee to BPO successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @GetMapping("/states")
  public ResponseEntity<ApplicationResponse<List<GetStateResponseDto>>> getAllStates() {

    List<GetStateResponseDto> stateList = tenantOperationsService.getAllStates();

    ApplicationResponse<List<GetStateResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched All the states successfully", stateList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/meters")
  public ResponseEntity<ApplicationResponse<AddMeterDetailsResponseDto>> addMeter(
      @Valid @RequestBody AddMeterDetailsRequestDto request,
      @AuthenticationPrincipal TenantUsers user) {

    AddMeterDetailsResponseDto details = tenantOperationsService.addMeter(request, user);

    ApplicationResponse<AddMeterDetailsResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "Meter details added successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @GetMapping("/meters")
  public ResponseEntity<ApplicationResponse<Page<GetMetersResponseDto>>> getAllMeters(
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetMetersResponseDto> details = tenantOperationsService.getAllMeters(page, size, search);

    ApplicationResponse<Page<GetMetersResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "All meters fetched successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/meters/{meterId}")
  public ResponseEntity<ApplicationResponse<GetMeterDetailsResponseDto>> getMeterDetails(
      @NotNull @PathVariable Long meterId) {

    GetMeterDetailsResponseDto details = tenantOperationsService.getMeterDetails(meterId);

    ApplicationResponse<GetMeterDetailsResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched meter details successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/bpo")
  public ResponseEntity<ApplicationResponse<Page<GetBpoResponseDto>>> getAllBpoList(
      @AuthenticationPrincipal TenantUsers user,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetBpoResponseDto> details =
        tenantOperationsService.getAllBpoList(user, page, size, search);

    ApplicationResponse<Page<GetBpoResponseDto>> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "BPO list fetched successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/bpo/{bpoId}")
  public ResponseEntity<ApplicationResponse<GetBpoDetailsResponseDto>> getBpoDetails(
      @NotNull @PathVariable Long bpoId) {

    GetBpoDetailsResponseDto details = tenantOperationsService.getBpoDetails(bpoId);

    ApplicationResponse<GetBpoDetailsResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "BPO details fetched successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/states/{stateId}/districts")
  public ResponseEntity<ApplicationResponse<GetStateAndDistrictResponseDto>> getAllDistricts(
      @NotNull @PathVariable Long stateId) {

    GetStateAndDistrictResponseDto districtDetails =
        tenantOperationsService.getAllDistricts(stateId);

    ApplicationResponse<GetStateAndDistrictResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched All the Districts Successfully", districtDetails);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/states/{stateId}/districts/{districtId}/cities")
  public ResponseEntity<ApplicationResponse<GetDistrictAndCitiesResponseDto>> getAllCities(
      @NotNull @PathVariable Long stateId, @NotNull @PathVariable Long districtId) {

    GetDistrictAndCitiesResponseDto cityList =
        tenantOperationsService.getAllCities(stateId, districtId);

    ApplicationResponse<GetDistrictAndCitiesResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched All the cities successfully", cityList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/customer-meters/pending-approvals/{meterReadingId}")
  public ResponseEntity<ApplicationResponse<GenerateCustomerMeterBillResponseDto>>
      generateCustomerBill(
          @NotNull @PathVariable Long meterReadingId,
          @Valid @RequestBody GenerateCustomerMeterBillRequestDto request) {

    GenerateCustomerMeterBillResponseDto details =
        tenantOperationsService.generateCustomerBill(meterReadingId, request);

    ApplicationResponse<GenerateCustomerMeterBillResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "Bill generated successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }
}
