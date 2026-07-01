package com.example.connectingyou.repository.tenant;

import com.example.connectingyou.entity.tenant.TenantUsers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TenantUsersRepository extends JpaRepository<TenantUsers, Long> {
    Optional<TenantUsers> findByEmail(String username);
}
