package com.example.connectingyou.entity.tenant;


import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.constant.tenant.TenantRoles;
import com.example.connectingyou.entity.platform.Users;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "tenant_user_roles")
public class TenantUserRoles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tenant_user_role_id", nullable = false, unique = true)
    private Long tenantUserRoleId;

    @ManyToOne
    @JoinColumn(name = "tenant_user_id", referencedColumnName = "tenant_user_id")
    private TenantUsers tenantUser;

    @Column(name = "role", nullable = false)
    @Enumerated(EnumType.STRING)
    private TenantRoles role;

}
