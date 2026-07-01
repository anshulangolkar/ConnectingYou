package com.example.connectingyou.repository.tenant;

import com.example.connectingyou.entity.tenant.TenantRefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TenantRefreshTokenRepository extends JpaRepository<TenantRefreshToken, Long> {
    Optional<TenantRefreshToken> findByToken(String refreshToken);
}
