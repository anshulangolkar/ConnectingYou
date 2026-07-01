package com.example.connectingyou.dto.tenant.tenantpoccontroller.response;

import com.example.connectingyou.constant.platform.InvitationStatus;
import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.constant.tenant.TenantRoles;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OnBoardTenantEmployeeResponseDto {

    private Long id;
    private String name;
    private String email;
    private List<TenantRoles> roles;
    private LocalDateTime invitedAt;
    private LocalDateTime expiresAt;
    private InvitationStatus status;
    private String invitedBy;

}
