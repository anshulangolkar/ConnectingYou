package com.example.connectingyou.service.tenant;

import com.example.connectingyou.dto.tenant.tenantpoccontroller.request.OnboardTenantEmployeeRequestDto;
import com.example.connectingyou.dto.tenant.tenantpoccontroller.response.OnBoardTenantEmployeeResponseDto;
import com.example.connectingyou.entity.tenant.TenantUsers;

public interface TenantInvitationService {
    OnBoardTenantEmployeeResponseDto onBoardTenantEmployee(OnboardTenantEmployeeRequestDto request, TenantUsers user);

    Boolean cancelInvitation(Long invitationId, TenantUsers user);
}
