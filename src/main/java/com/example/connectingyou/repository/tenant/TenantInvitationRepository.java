package com.example.connectingyou.repository.tenant;

import com.example.connectingyou.entity.tenant.TenantInvitation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TenantInvitationRepository extends JpaRepository<TenantInvitation, Long> {


    Optional<TenantInvitation> findTenantInvitationByUniqueKey(String uniqueKey);

}
