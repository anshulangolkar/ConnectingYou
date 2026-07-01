package com.example.connectingyou.entity.tenant;

import com.example.connectingyou.constant.platform.InvitationStatus;
import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.constant.tenant.TenantRoles;
import com.example.connectingyou.entity.platform.Users;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "tenant_invitation")
public class TenantInvitation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tenant_invitation_id",unique = true, nullable = false, updatable = false)
    private Long tenantInvitationId;

    @Column(name = "full_name", nullable = false, updatable = false)
    private String fullName;

    @Column(name = "email", nullable = false, updatable = false)
    private String email;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "tenant_invited_user_roles",
            joinColumns = @JoinColumn(name = "tenant_invitation_id")
    )
    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    private List<TenantRoles> roles;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "expires_at", nullable = false, updatable = false)
    private LocalDateTime expiresAt;

    @Column(name = "unique_key", nullable = false, updatable = false, unique = true)
    private String uniqueKey;

    @Column(name = "invitation_status", nullable = false)
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private InvitationStatus invitationStatus = InvitationStatus.PENDING;

    @ManyToOne
    @JoinColumn(name = "inviter_id", referencedColumnName = "tenant_user_id")
    private TenantUsers inviterId;


}
