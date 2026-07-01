package com.example.connectingyou.service.platform;

import com.example.connectingyou.dto.platform.invitationcontroller.request.OnboardEmployeeRequestDto;
import com.example.connectingyou.dto.platform.invitationcontroller.response.OnBoardEmployeeResponseDto;
import com.example.connectingyou.dto.platform.managementcontroller.response.GetInvitationsResponse;
import com.example.connectingyou.entity.platform.Users;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.security.core.userdetails.UserDetails;

public interface InvitationService {
  OnBoardEmployeeResponseDto onBoardEmployee(
      @Valid OnboardEmployeeRequestDto request, UserDetails user);

  Boolean cancelInvite(Long id, UserDetails userDetails);

  Page<GetInvitationsResponse> getInvitations(Users user, int page, int size, String search);
}
