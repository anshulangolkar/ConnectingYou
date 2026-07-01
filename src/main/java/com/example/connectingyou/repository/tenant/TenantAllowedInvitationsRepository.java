package com.example.connectingyou.repository.tenant;

import com.example.connectingyou.constant.tenant.TenantRoles;
import com.example.connectingyou.entity.tenant.TenantAllowedInvitations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TenantAllowedInvitationsRepository extends JpaRepository<TenantAllowedInvitations, Long> {

    @Query("""
            SELECT r
            FROM TenantAllowedInvitations a
            JOIN a.allowedRole r
            WHERE a.inviterRole = :inviterRole
            """)
    List<TenantRoles> findAllowedRoleByInviterRole(TenantRoles inviterRole);

}
