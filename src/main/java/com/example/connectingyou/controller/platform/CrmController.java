package com.example.connectingyou.controller.platform;

import com.example.connectingyou.dto.platform.crmcontroller.request.AssignCustomerToTenantAndMeterRequestDto;
import com.example.connectingyou.dto.platform.crmcontroller.request.MeterInstallationRequestDto;
import com.example.connectingyou.dto.platform.crmcontroller.response.*;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.platform.CrmService;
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
@RequestMapping("/platform/crm")
public class CrmController {

  private final CrmService crmService;

  @GetMapping("/tenants")
  public ResponseEntity<ApplicationResponse<Page<GetTenantsResponseDto>>> getAllTenants(
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetTenantsResponseDto> tenantsList = crmService.getAllTenants(page, size, search);

    ApplicationResponse<Page<GetTenantsResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched all the tenants successfully", tenantsList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/tenants/{tenantId}/meters")
  public ResponseEntity<ApplicationResponse<Page<GetMetersResponseDto>>> getAllMeters(
      @NotNull @PathVariable Long tenantId,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetMetersResponseDto> metersList = crmService.getAllMeters(tenantId, page, size, search);

    ApplicationResponse<Page<GetMetersResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched all the meters types", metersList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/customer/{customerId}/assign-tenant")
  public ResponseEntity<ApplicationResponse<AssignCustomerToTenantAndMeterResponseDto>>
      assignTenantAndMeterToCustomer(
          @NotNull @PathVariable Long customerId,
          @Valid @RequestBody AssignCustomerToTenantAndMeterRequestDto request,
          @AuthenticationPrincipal Users user) {

    AssignCustomerToTenantAndMeterResponseDto detail =
        crmService.assignTenantAndMeterToCustomer(customerId, request, user);

    ApplicationResponse<AssignCustomerToTenantAndMeterResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "Meter Assigned Successfully", detail);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @PostMapping("/meter-installation/{installationId}")
  public ResponseEntity<ApplicationResponse<MeterInstallationResponseDto>>
      assignTechnicianForMeterInstallation(
          @NotNull @PathVariable Long installationId,
          @Valid @RequestBody MeterInstallationRequestDto request,
          @AuthenticationPrincipal Users user) {

    MeterInstallationResponseDto installationDetails =
        crmService.assignTechnicianForMeterInstallation(installationId, request, user);

    ApplicationResponse<MeterInstallationResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Technician Assigned Successfully", installationDetails);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/meter-installation/{areaId}")
  public ResponseEntity<ApplicationResponse<Page<MeterInstallationResponseDto>>>
      getAllMeterInstallations(
          @NotNull @PathVariable Long areaId,
          @AuthenticationPrincipal Users user,
          @RequestParam(required = false, defaultValue = "0") int page,
          @RequestParam(required = false, defaultValue = "8") int size,
          @RequestParam(required = false) String search) {

    Page<MeterInstallationResponseDto> installationDetails =
        crmService.getAllMeterInstallations(areaId, user, page, size, search);

    ApplicationResponse<Page<MeterInstallationResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Technician Assigned Successfully", installationDetails);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("area/{areaId}/customers")
  public ResponseEntity<ApplicationResponse<Page<GetCustomerResponseDto>>> getAllCustomers(
      @NotNull @PathVariable Long areaId,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search,
      @AuthenticationPrincipal Users user) {

    Page<GetCustomerResponseDto> customerList =
        crmService.getAllCustomers(areaId, page, size, search, user);

    ApplicationResponse<Page<GetCustomerResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched all customer details successfully", customerList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/area/{areaId}/customers/{customerId}")
  public ResponseEntity<ApplicationResponse<GetCustomerDetailsResponseDto>> getCustomerDetails(
      @NotNull @PathVariable Long areaId,
      @NotNull @PathVariable Long customerId,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search,
      @AuthenticationPrincipal Users user) {

    GetCustomerDetailsResponseDto customerDetails =
        crmService.getCustomerDetails(areaId, customerId, page, size, search, user);

    ApplicationResponse<GetCustomerDetailsResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched customer details successfully", customerDetails);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }
}
