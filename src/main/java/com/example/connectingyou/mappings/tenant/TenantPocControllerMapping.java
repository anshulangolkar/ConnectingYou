package com.example.connectingyou.mappings.tenant;

import com.example.connectingyou.dto.tenant.tenantpoccontroller.response.OnBoardTenantEmployeeResponseDto;
import com.example.connectingyou.entity.tenant.TenantInvitation;
import org.springframework.stereotype.Component;

@Component
public class TenantPocControllerMapping {

    public OnBoardTenantEmployeeResponseDto onBoardTenantEmployeeResponse(TenantInvitation invitation){

        return OnBoardTenantEmployeeResponseDto.builder()
                .id(invitation.getTenantInvitationId())
                .name(invitation.getFullName())
                .email(invitation.getEmail())
                .roles(invitation.getRoles())
                .invitedAt(invitation.getCreatedAt())
                .expiresAt(invitation.getExpiresAt())
                .status(invitation.getInvitationStatus())
                .invitedBy(invitation.getInviterId().getFirstName()+" "+invitation.getInviterId().getLastName())
                .build();

    }


}
