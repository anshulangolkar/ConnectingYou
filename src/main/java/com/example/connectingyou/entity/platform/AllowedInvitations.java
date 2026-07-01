package com.example.connectingyou.entity.platform;

import com.example.connectingyou.constant.platform.Role;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "allowed_invitations", schema = "public")
public class AllowedInvitations {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "allowed_invitation_id",nullable = false, unique = true, updatable = false)
    private Long allowedInvitationId;

    @Enumerated(EnumType.STRING)
    @Column(name = "inviter_role",unique = true, updatable = false, nullable = false)
    private Role inviterRole;

    @Enumerated(EnumType.STRING)
    @Column(name = "allowed_role", nullable = false)
    private List<Role> allowedRole;

}
