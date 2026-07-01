package com.example.connectingyou.entity.tenant;


import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.constant.tenant.TenantRoles;
import com.example.connectingyou.entity.platform.Invitation;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "tenant_invited_user_roles")
public class TenantInvitedUserRoles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tenant_invited_user_role_id", nullable = false, unique = true)
    private Long tenantInvitedUserRoleId;

    @ManyToOne
    @JoinColumn(name = "tenant_invitation_id", referencedColumnName = "tenant_invitation_id")
    private TenantInvitation tenantInvitation;

    @Column(name = "role", nullable = false)
    @Enumerated(EnumType.STRING)
    private TenantRoles role;

}
