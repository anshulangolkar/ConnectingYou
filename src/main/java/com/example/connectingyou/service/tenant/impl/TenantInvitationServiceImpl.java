package com.example.connectingyou.service.tenant.impl;

import com.example.connectingyou.constant.platform.InvitationStatus;
import com.example.connectingyou.constant.tenant.TenantRoles;
import com.example.connectingyou.dto.tenant.tenantpoccontroller.request.OnboardTenantEmployeeRequestDto;
import com.example.connectingyou.dto.tenant.tenantpoccontroller.response.OnBoardTenantEmployeeResponseDto;
import com.example.connectingyou.entity.platform.Invitation;
import com.example.connectingyou.entity.tenant.TenantInvitation;
import com.example.connectingyou.entity.tenant.TenantUsers;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.InvalidRequestException;
import com.example.connectingyou.exception.NotFoundException;
import com.example.connectingyou.exception.UserNotFoundException;
import com.example.connectingyou.mappings.tenant.TenantPocControllerMapping;
import com.example.connectingyou.repository.tenant.TenantAllowedInvitationsRepository;
import com.example.connectingyou.repository.tenant.TenantInvitationRepository;
import com.example.connectingyou.repository.tenant.TenantUsersRepository;
import com.example.connectingyou.service.common.EmailService;
import com.example.connectingyou.service.tenant.TenantInvitationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TenantInvitationServiceImpl implements TenantInvitationService {

    private final TenantUsersRepository tenantUsersRepository;
    private final TenantInvitationRepository tenantInvitationRepository;
    private final EmailService emailService;
    private final TenantPocControllerMapping tenantPocControllerMapping;
    private final TenantAllowedInvitationsRepository tenantAllowedInvitationsRepository;


    @Override
    public OnBoardTenantEmployeeResponseDto onBoardTenantEmployee(OnboardTenantEmployeeRequestDto request, TenantUsers user) {

        TenantRoles inviterRole = user.getRoles().get(0);

        List<TenantRoles> allowedRoles = tenantAllowedInvitationsRepository.findAllowedRoleByInviterRole(inviterRole);

        List<TenantRoles> invitationRoles = TenantRoles.toValue(request.getRoles());

        boolean allowed = invitationRoles.stream()
                .anyMatch(allowedRoles::contains);

        if(!allowed){
            throw new InvalidRequestException(ExceptionMessages.NOT_ALLOWED);
        }

        String uniqueKey = emailService.employeeOnboardInvitation(request.getEmailId());

        TenantInvitation invitation = TenantInvitation.builder()
                .fullName(request.getName())
                .email(request.getEmailId())
                .roles(invitationRoles)
                .createdAt(LocalDateTime.now())
                .expiresAt(LocalDateTime.now().plusMinutes(60))
                .uniqueKey(uniqueKey)
                .inviterId(user)
                .build();

        tenantInvitationRepository.save(invitation);

        return tenantPocControllerMapping.onBoardTenantEmployeeResponse(invitation);
    }

    @Override
    public Boolean cancelInvitation(Long invitationId, TenantUsers user) {
        TenantInvitation invitation = tenantInvitationRepository.findById(invitationId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.INVALID_INVITATION));

        if(!invitation.getInviterId().getTenantUserId().equals(user.getTenantUserId())){
            throw new InvalidRequestException(ExceptionMessages.NOT_ALLOWED);
        }

        if(!invitation.getInvitationStatus().equals(InvitationStatus.PENDING)){
            throw new InvalidRequestException(ExceptionMessages.INVITATION_UNABLE_TO_CANCEL);
        }

        invitation.setInvitationStatus(InvitationStatus.CANCELLED);

        tenantInvitationRepository.save(invitation);

        return Boolean.TRUE;
    }
}
