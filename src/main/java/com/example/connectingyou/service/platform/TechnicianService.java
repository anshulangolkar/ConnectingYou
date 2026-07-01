package com.example.connectingyou.service.platform;

import com.example.connectingyou.dto.platform.techniciancontroller.request.MeterInstallationStatusRequestDto;
import com.example.connectingyou.dto.platform.techniciancontroller.response.AssignedMeterInstallationsResponseDto;
import com.example.connectingyou.dto.platform.techniciancontroller.response.MeterInstallationStatusResponseDto;
import com.example.connectingyou.dto.platform.techniciancontroller.response.MeterInstallationsDetailsResponseDto;
import com.example.connectingyou.entity.platform.Users;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;

public interface TechnicianService {
  Page<AssignedMeterInstallationsResponseDto> getAllAssignedMeterInstallations(
      Users technician, int page, int size, String search);

  MeterInstallationsDetailsResponseDto getMeterInstallationDetails(
      @NotNull Long installationId, Users technician);

  MeterInstallationStatusResponseDto meterInstallationStatus(
      Long installationId, @Valid MeterInstallationStatusRequestDto request, Users user);
}
