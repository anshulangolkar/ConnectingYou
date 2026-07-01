package com.example.connectingyou.controller.platform;

import com.example.connectingyou.dto.platform.techniciancontroller.request.MeterInstallationStatusRequestDto;
import com.example.connectingyou.dto.platform.techniciancontroller.response.AssignedMeterInstallationsResponseDto;
import com.example.connectingyou.dto.platform.techniciancontroller.response.MeterInstallationStatusResponseDto;
import com.example.connectingyou.dto.platform.techniciancontroller.response.MeterInstallationsDetailsResponseDto;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.platform.TechnicianService;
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
@RequestMapping("/platform/technician")
public class TechnicianController {

  private final TechnicianService technicianService;

  @GetMapping("/meter-installations")
  public ResponseEntity<ApplicationResponse<Page<AssignedMeterInstallationsResponseDto>>>
      getAllAssignedMeterInstallations(
          @AuthenticationPrincipal Users technician,
          @RequestParam(required = false, defaultValue = "0") int page,
          @RequestParam(required = false, defaultValue = "8") int size,
          @RequestParam(required = false) String search) {

    Page<AssignedMeterInstallationsResponseDto> assignedInstallations =
        technicianService.getAllAssignedMeterInstallations(technician, page, size, search);

    ApplicationResponse<Page<AssignedMeterInstallationsResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched All the assigned installations", assignedInstallations);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/meter-installations/{installationId}")
  public ResponseEntity<ApplicationResponse<MeterInstallationsDetailsResponseDto>>
      getMeterInstallationDetails(
          @NotNull @PathVariable Long installationId, @AuthenticationPrincipal Users technician) {

    MeterInstallationsDetailsResponseDto installationDetails =
        technicianService.getMeterInstallationDetails(installationId, technician);

    ApplicationResponse<MeterInstallationsDetailsResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched the details successfully", installationDetails);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/meter-installations/{installationId}")
  public ResponseEntity<ApplicationResponse<MeterInstallationStatusResponseDto>>
      meterInstallationStatus(
          @NotNull @PathVariable Long installationId,
          @Valid @RequestBody MeterInstallationStatusRequestDto request,
          @AuthenticationPrincipal Users user) {

    MeterInstallationStatusResponseDto details =
        technicianService.meterInstallationStatus(installationId, request, user);

    ApplicationResponse<MeterInstallationStatusResponseDto> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Meter Successfully Installed", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }
}
