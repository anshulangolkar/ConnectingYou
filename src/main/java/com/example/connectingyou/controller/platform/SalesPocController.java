package com.example.connectingyou.controller.platform;

import com.example.connectingyou.dto.platform.salespoccontroller.request.InviteTenantPocRequestDto;
import com.example.connectingyou.dto.platform.salespoccontroller.request.OnBoardTenantRequestDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.GetTenantDetailsResponseDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.GetTenantResponseDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.InviteTenantPocResponseDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.OnBoardTenantResponseDto;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.platform.SalesPocService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;

@RestController
@RequestMapping("/platform/sales-poc")
@RequiredArgsConstructor
public class SalesPocController {

  private final SalesPocService salesPocService;

  @PostMapping("/on-board")
  public ResponseEntity<ApplicationResponse<OnBoardTenantResponseDto>> onBoardTenant(
      @Valid @RequestBody OnBoardTenantRequestDto request, @AuthenticationPrincipal Users user) {

    OnBoardTenantResponseDto details = salesPocService.onBoardTenant(request, user);

    ApplicationResponse<OnBoardTenantResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "Tenant Created Successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @GetMapping({"", "/"})
  public ResponseEntity<ApplicationResponse<Page<GetTenantResponseDto>>> getAllTenants(
      @AuthenticationPrincipal Users user,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetTenantResponseDto> tenantList = salesPocService.getAllTenants(user, page, size, search);

    ApplicationResponse<Page<GetTenantResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Retrieved All tenants successfully", tenantList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/{tenantId}")
  public ResponseEntity<ApplicationResponse<GetTenantDetailsResponseDto>> getTenantDetails(
      @NotNull @PathVariable Long tenantId, @AuthenticationPrincipal Users user) {

    GetTenantDetailsResponseDto tenant = salesPocService.getTenantDetails(tenantId, user);

    ApplicationResponse<GetTenantDetailsResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched Details of tenant successfully", tenant);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("tenants/{tenantId}/invite-poc")
  public ResponseEntity<ApplicationResponse<InviteTenantPocResponseDto>> inviteTenantPoc(
      @NotNull @PathVariable Long tenantId,
      @Valid @RequestBody InviteTenantPocRequestDto request,
      @AuthenticationPrincipal Users user)
      throws SQLException {

    InviteTenantPocResponseDto invitationDetails =
        salesPocService.inviteTenantPoc(tenantId, request, user);

    ApplicationResponse<InviteTenantPocResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Invitation sent successfully", invitationDetails);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }
}
