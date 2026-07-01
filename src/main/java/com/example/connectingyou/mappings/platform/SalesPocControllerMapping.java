package com.example.connectingyou.mappings.platform;

import com.example.connectingyou.dto.platform.salespoccontroller.response.GetTenantDetailsResponseDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.GetTenantResponseDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.InviteTenantPocResponseDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.OnBoardTenantResponseDto;
import com.example.connectingyou.entity.platform.Invitation;
import com.example.connectingyou.entity.platform.Tenant;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class SalesPocControllerMapping {

    public OnBoardTenantResponseDto onBoardTenantResponse(Tenant tenant){
        return OnBoardTenantResponseDto.builder()
                .tenantId(tenant.getTenantId())
                .tenantName(tenant.getTenantName())
                .tenantAddress(tenant.getAddress())
                .billingCycle(tenant.getBillingCycle())
                .onBoardedOn(tenant.getOnboardedOn())
                .platformFees(tenant.getPlatformFee())
                .salesPocName(tenant.getSalesPocId().getFirstName()+" "+tenant.getSalesPocId().getLastName())
                .build();
    }

    public GetTenantResponseDto getTenantResponse(Tenant tenant){
        return GetTenantResponseDto.builder()
                .tenantId(tenant.getTenantId())
                .tenantName(tenant.getTenantName())
                .onBoardedOn(tenant.getOnboardedOn())
                .salesPocName(tenant.getSalesPocId().getFirstName()+" "+tenant.getSalesPocId().getLastName())
                .build();
    }

    public Page<GetTenantResponseDto> getTenantListResponse(Page<Tenant> tenantList){
        return tenantList.map(this::getTenantResponse);
    }

    public GetTenantDetailsResponseDto getTenantDetailsResponse(Tenant tenant){
        return GetTenantDetailsResponseDto.builder()
                .tenantId(tenant.getTenantId())
                .tenantName(tenant.getTenantName())
                .tenantSchemaName(tenant.getTenantSchemaName())
                .tenantAddress(tenant.getAddress())
                .billingCycle(tenant.getBillingCycle().toString() + " Days")
                .onBoardedOn(tenant.getOnboardedOn())
                .platformFees("INR "+tenant.getPlatformFee().toString())
                .salesPocName(tenant.getSalesPocId().getFirstName()+" "+tenant.getSalesPocId().getLastName())
                .build();
    }

    public InviteTenantPocResponseDto inviteTenantPocResponse(Invitation invitation, Tenant tenant){
        return InviteTenantPocResponseDto.builder()
                .id(invitation.getInvitationId())
                .name(invitation.getFullName())
                .email(invitation.getEmail())
                .roles(invitation.getRoles())
                .invitedAt(invitation.getCreatedAt())
                .expiresAt(invitation.getExpiresAt())
                .status(invitation.getInvitationStatus())
                .tenantId(tenant.getTenantId())
                .tenantName(tenant.getTenantName())
                .build();
    }


}
