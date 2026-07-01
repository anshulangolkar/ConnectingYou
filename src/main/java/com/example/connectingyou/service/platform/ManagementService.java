package com.example.connectingyou.service.platform;

import com.example.connectingyou.dto.platform.managementcontroller.request.ChangeStateDetailsRequest;
import com.example.connectingyou.dto.platform.managementcontroller.response.*;
import com.example.connectingyou.dto.platform.managementcontroller.request.AddStateHeadRequestDto;
import com.example.connectingyou.dto.platform.managementcontroller.request.AddStateRequestDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.security.core.userdetails.UserDetails;

public interface ManagementService {
  AddStateResponseDto addState(@Valid AddStateRequestDto request, UserDetails userDetails);

  AddStateHeadResponseDto addStateHead(
      Long id, @Valid AddStateHeadRequestDto request, UserDetails userDetails);

  Page<GetStateResponseDto> getAllStates(
      UserDetails userDetails, int page, int size, String search);

  Page<GetEmployeeResponse> getAllEmployees(int page, int size, String search);

  GetEmployeeDetailsResponse getEmployeeDetails(Long id);

  Page<GetInvitationsResponse> getInvitations(int page, int size, String search);

  GetStateDetailsResponseDto getStateDetails(Long id);

  ChangeStateDetailsResponseDto changeStateDetails(Long id, ChangeStateDetailsRequest request);

  Boolean deleteEmployee(@NotNull Long id);

  Boolean deactivateState(@NotNull Long stateId);
}
