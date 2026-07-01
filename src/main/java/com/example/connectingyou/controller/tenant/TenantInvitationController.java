package com.example.connectingyou.controller.tenant;

import com.example.connectingyou.dto.tenant.tenantpoccontroller.request.OnboardTenantEmployeeRequestDto;
import com.example.connectingyou.dto.tenant.tenantpoccontroller.response.OnBoardTenantEmployeeResponseDto;
import com.example.connectingyou.entity.tenant.TenantUsers;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.tenant.TenantInvitationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tenant/invitation")
public class TenantInvitationController {

    private final TenantInvitationService tenantInvitationService;

    @PostMapping("/on-board")
    public ResponseEntity<ApplicationResponse<OnBoardTenantEmployeeResponseDto>> onBoardTenantEmployee(
            @Valid @RequestBody OnboardTenantEmployeeRequestDto request,
            @AuthenticationPrincipal TenantUsers user) {

        OnBoardTenantEmployeeResponseDto details = tenantInvitationService.onBoardTenantEmployee(request, user);

        ApplicationResponse<OnBoardTenantEmployeeResponseDto> response = new ApplicationResponse<>(
                HttpStatus.OK.value(),
                "invitation sent successfully",
                details
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{invitationId}")
    public ResponseEntity<ApplicationResponse<Boolean>> cancelInvitation(
            @NotNull @PathVariable Long invitationId,
            @AuthenticationPrincipal TenantUsers user) {

        Boolean status = tenantInvitationService.cancelInvitation(invitationId, user);

        ApplicationResponse<Boolean> response = new ApplicationResponse<>(
                HttpStatus.OK.value(),
                "Invitation cancelled successfully",
                status
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}