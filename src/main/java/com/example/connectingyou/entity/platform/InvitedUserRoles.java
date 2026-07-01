package com.example.connectingyou.entity.platform;


import com.example.connectingyou.constant.platform.Role;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "invited_user_roles", schema = "public")
public class InvitedUserRoles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "invited_user_role_id", nullable = false, unique = true)
    private Long invitedUserRoleId;

    @ManyToOne
    @JoinColumn(name = "invitation_id", referencedColumnName = "invitation_id")
    private Invitation invitation;

    @Column(name = "role", nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

}
