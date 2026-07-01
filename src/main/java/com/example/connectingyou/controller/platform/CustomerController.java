package com.example.connectingyou.controller.platform;

import com.example.connectingyou.dto.customertenant.response.GetAllMeterBillsResponseDto;
import com.example.connectingyou.dto.platform.customercontroller.response.DashboardResponseDto;
import com.example.connectingyou.dto.platform.customercontroller.response.GetCustomersTenantMetersResponseDto;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.platform.CustomerService;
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
@RequestMapping("/customers")
public class CustomerController {

  private final CustomerService customerService;

  @GetMapping("/tenants")
  public ResponseEntity<ApplicationResponse<DashboardResponseDto>> dashboard(
      @AuthenticationPrincipal Users user) {

    DashboardResponseDto details = customerService.dashboard(user);

    ApplicationResponse<DashboardResponseDto> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Dashboard Loaded successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/tenants/{tenantId}")
  public ResponseEntity<ApplicationResponse<List<GetCustomersTenantMetersResponseDto>>>
      getTenantMeters(@NotNull @PathVariable Long tenantId, @AuthenticationPrincipal Users user) {

    List<GetCustomersTenantMetersResponseDto> details =
        customerService.getTenantMeters(tenantId, user);

    ApplicationResponse<List<GetCustomersTenantMetersResponseDto>> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Dashboard Loaded successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/tenants/{tenantId}/meters/{meterId}/bills")
  public ResponseEntity<ApplicationResponse<Page<GetAllMeterBillsResponseDto>>> getAllMeterBills(
      @NotNull @PathVariable Long tenantId,
      @NotNull @PathVariable Long meterId,
      @AuthenticationPrincipal Users user,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size) {

    Page<GetAllMeterBillsResponseDto> billsList =
        customerService.getAllMeterBills(tenantId, meterId, user, page, size);

    ApplicationResponse<Page<GetAllMeterBillsResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched All the bills successfully", billsList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }
}
