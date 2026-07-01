package com.example.connectingyou.mappings.platform;

import com.example.connectingyou.dto.platform.invitationcontroller.response.OnBoardEmployeeResponseDto;
import com.example.connectingyou.dto.platform.managementcontroller.response.GetInvitationsResponse;
import com.example.connectingyou.entity.platform.Invitation;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class InvitationControllerMapping {

    public OnBoardEmployeeResponseDto onBoardEmployeeResponse(Invitation invitation){

        return OnBoardEmployeeResponseDto.builder()
                .id(invitation.getInvitationId())
                .name(invitation.getFullName())
                .email(invitation.getEmail())
                .roles(invitation.getRoles())
                .invitedAt(invitation.getCreatedAt())
                .expiresAt(invitation.getExpiresAt())
                .status(invitation.getInvitationStatus())
                .invitedBy(invitation.getInviterId().getFirstName()+" "+invitation.getInviterId().getLastName())
                .build();

    }

    public GetInvitationsResponse getInvitation(Invitation invitation){
        return GetInvitationsResponse.builder()
                .id(invitation.getInvitationId())
                .name(invitation.getFullName())
                .email(invitation.getEmail())
                .createdAt(invitation.getCreatedAt())
                .status(invitation.getInvitationStatus())
                .build();
    }

    public Page<GetInvitationsResponse> getInvitationsList(Page<Invitation> invitations){
        return invitations.map(this::getInvitation);
    }

}
