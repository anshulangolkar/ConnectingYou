package com.example.connectingyou.repository.platform;

import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.entity.platform.AllowedInvitations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AllowedInvitationsRepository extends JpaRepository<AllowedInvitations, Long> {
    //List<AllowedInvitations> findByInviterRole(Role inviterRole);

    @Query("""
            SELECT r
            FROM AllowedInvitations a
            JOIN a.allowedRole r
            WHERE a.inviterRole = :role
            """)
    List<Role> findAllowedRoleByInviterRole(@Param("role") Role role);

}
