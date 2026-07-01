package com.example.connectingyou.entity.platform;

import com.example.connectingyou.constant.platform.InvitationStatus;
import com.example.connectingyou.constant.platform.Role;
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
@Table(name = "invitation", schema = "public")
public class Invitation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "invitation_id",unique = true, nullable = false, updatable = false)
    private Long invitationId;

    @Column(name = "full_name", nullable = false, updatable = false)
    private String fullName;

    @Column(name = "email", nullable = false, updatable = false)
    private String email;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "invited_user_roles",
            joinColumns = @JoinColumn(name = "invitation_id")
    )
    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    private List<Role> roles;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "expires_at", nullable = false, updatable = false)
    private LocalDateTime expiresAt = LocalDateTime.now().plusMinutes(30L);

    @Column(name = "unique_key", nullable = false, updatable = false, unique = true)
    private String uniqueKey;

    @Column(name = "invitation_status", nullable = false)
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private InvitationStatus invitationStatus = InvitationStatus.PENDING;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inviter_id", referencedColumnName = "user_id")
    private Users inviterId;


}
