package com.example.connectingyou.entity.tenant;

import com.example.connectingyou.entity.platform.Users;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "tenant_refresh_token")
public class TenantRefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "refresh_token_id", nullable = false, unique = true, updatable = false)
    private Long refreshTokenId;

    @Column(name = "token", nullable = false, unique = true, updatable = false)
    private String token;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Builder.Default
    @CreationTimestamp
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "expires_at", nullable = false, updatable = false)
    private LocalDateTime expiresAt;

    @Column(nullable = false)
    @Builder.Default
    private Boolean blackListed = false;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false, referencedColumnName = "tenant_user_id")
    private TenantUsers user;

}
