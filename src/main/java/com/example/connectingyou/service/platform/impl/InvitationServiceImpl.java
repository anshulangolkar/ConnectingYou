package com.example.connectingyou.service.platform.impl;

import com.example.connectingyou.constant.platform.InvitationStatus;
import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.dto.platform.invitationcontroller.request.OnboardEmployeeRequestDto;
import com.example.connectingyou.dto.platform.invitationcontroller.response.OnBoardEmployeeResponseDto;
import com.example.connectingyou.dto.platform.managementcontroller.response.GetInvitationsResponse;
import com.example.connectingyou.entity.platform.Invitation;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.InvalidRequestException;
import com.example.connectingyou.exception.NotFoundException;
import com.example.connectingyou.exception.UserNotFoundException;
import com.example.connectingyou.mappings.platform.InvitationControllerMapping;
import com.example.connectingyou.repository.platform.AllowedInvitationsRepository;
import com.example.connectingyou.repository.platform.InvitationRepository;
import com.example.connectingyou.repository.platform.UsersRepository;
import com.example.connectingyou.service.common.EmailService;
import com.example.connectingyou.service.platform.InvitationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class InvitationServiceImpl implements InvitationService {


    private final AllowedInvitationsRepository allowedInvitationsRepository;
    private final InvitationRepository invitationRepository;
    private final UsersRepository usersRepository;
    private final EmailService emailService;
    private final InvitationControllerMapping invitationControllerMapping;

    @Override
    public OnBoardEmployeeResponseDto onBoardEmployee(OnboardEmployeeRequestDto request, UserDetails user) {

        Users employee = usersRepository.findByEmail(user.getUsername())
                .orElseThrow(() -> new UserNotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));

        List<Role> invitationRoles = Role.toValue(request.getRoles());
        Role inviterHighestPriorityRole = Role.high(employee.getRoles());

        List<Role> allowedRoles = allowedInvitationsRepository.findAllowedRoleByInviterRole(inviterHighestPriorityRole);

        boolean allowed = invitationRoles.stream()
                .anyMatch(allowedRoles::contains);

        if(!allowed){
            throw new InvalidRequestException(ExceptionMessages.NOT_ALLOWED);
        }

        String uniqueKey = emailService.employeeOnboardInvitation(request.getEmailId());

        Invitation invitation = Invitation.builder()
                .fullName(request.getName())
                .email(request.getEmailId())
                .roles(invitationRoles)
                .createdAt(LocalDateTime.now())
                .expiresAt(LocalDateTime.now().plusMinutes(60))
                .uniqueKey(uniqueKey)
                .inviterId(employee)
                .build();

        invitationRepository.save(invitation);

        return invitationControllerMapping.onBoardEmployeeResponse(invitation);
    }

    @Override
    public Boolean cancelInvite(Long id, UserDetails userDetails) {
        Invitation invitation = invitationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.INVALID_INVITATION));

        if(!invitation.getInvitationStatus().equals(InvitationStatus.PENDING)){
            throw new InvalidRequestException(ExceptionMessages.INVITATION_UNABLE_TO_CANCEL);
        }

        invitation.setInvitationStatus(InvitationStatus.CANCELLED);

        invitationRepository.save(invitation);

        return Boolean.TRUE;
    }

    @Override
    public Page <GetInvitationsResponse> getInvitations(Users user, int page, int size, String search) {

        PageRequest pageRequest = PageRequest.of(page, size);

        Page<Invitation> invitationList;

        if(user.getRoles().contains(Role.ADMIN)){
            if(search == null){
                invitationList = invitationRepository.findAll(pageRequest);

                invitationList.stream()
                        .filter(invitation -> invitation.getExpiresAt().isBefore(LocalDateTime.now()) &&
                                invitation.getInvitationStatus().equals(InvitationStatus.PENDING))
                        .forEach(invitation -> invitation.setInvitationStatus(InvitationStatus.EXPIRED));

                invitationRepository.saveAll(invitationList);

                return invitationControllerMapping.getInvitationsList(invitationList);
            }
        }

        if(search == null){
            invitationList = invitationRepository.findInvitationByInviterId(user, pageRequest);
            return invitationControllerMapping.getInvitationsList(invitationList);
        }

        invitationList = invitationRepository.findInvitationByInviterIdAndFullNameContainingIgnoreCase(user, search ,pageRequest);

        return invitationControllerMapping.getInvitationsList(invitationList);
    }

}
