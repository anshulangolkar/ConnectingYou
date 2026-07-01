package com.example.connectingyou.repository.platform;

import com.example.connectingyou.entity.platform.PlatformRefreshToken;
import com.example.connectingyou.entity.tenant.TenantRefreshToken;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlatformRefreshTokenRepository extends JpaRepository<PlatformRefreshToken, Long> {
    Optional<PlatformRefreshToken> findByToken(String refreshToken);
}
