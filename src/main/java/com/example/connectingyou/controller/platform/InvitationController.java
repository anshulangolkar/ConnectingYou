package com.example.connectingyou.controller.platform;

import com.example.connectingyou.dto.platform.invitationcontroller.request.OnboardEmployeeRequestDto;
import com.example.connectingyou.dto.platform.invitationcontroller.response.OnBoardEmployeeResponseDto;
import com.example.connectingyou.dto.platform.managementcontroller.response.GetInvitationsResponse;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.platform.InvitationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/platform/invitations")
public class InvitationController {

  private final InvitationService invitationService;

  @PostMapping
  public ResponseEntity<ApplicationResponse<OnBoardEmployeeResponseDto>> onBoardEmployee(
      @Valid @RequestBody OnboardEmployeeRequestDto request,
      @AuthenticationPrincipal UserDetails user) {

    OnBoardEmployeeResponseDto details = invitationService.onBoardEmployee(request, user);

    ApplicationResponse<OnBoardEmployeeResponseDto> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Invitation sent successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping
  public ResponseEntity<ApplicationResponse<Page<GetInvitationsResponse>>> getInvitations(
      @AuthenticationPrincipal Users user,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetInvitationsResponse> listEmployees =
        invitationService.getInvitations(user, page, size, search);

    ApplicationResponse<Page<GetInvitationsResponse>> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Fetched employee details", listEmployees);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @DeleteMapping("/cancel/{id}")
  public ResponseEntity<ApplicationResponse<Boolean>> cancelInvite(
      @PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails) {

    Boolean result = invitationService.cancelInvite(id, userDetails);

    ApplicationResponse<Boolean> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Successfully cancelled", result);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }
}
