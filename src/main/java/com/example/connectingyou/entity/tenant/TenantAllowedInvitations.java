package com.example.connectingyou.entity.tenant;

import com.example.connectingyou.constant.tenant.TenantRoles;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tenant_allowed_invitations")
public class TenantAllowedInvitations {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tenant_allowed_invitation_id",nullable = false, updatable = false, unique = true)
    private Long tenantAllowedInvitationId;

    @Enumerated(EnumType.STRING)
    @Column(name = "inviter_role",nullable = false, updatable = false, unique = true)
    private TenantRoles inviterRole;

    @Enumerated(EnumType.STRING)
    @Column(name = "allowed_role",nullable = false)
    private List<TenantRoles> allowedRole;

}
