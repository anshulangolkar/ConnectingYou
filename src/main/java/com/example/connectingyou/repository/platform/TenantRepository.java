package com.example.connectingyou.repository.platform;

import com.example.connectingyou.entity.platform.Tenant;
import com.example.connectingyou.entity.platform.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Long> {

    boolean existsByTenantName(String tenantName);

    boolean existsByTenantSchemaName(String tenantSchemaName);

    Page<Tenant> findAllBySalesPocId(Users salesPocId, Pageable pageable);
    Page<Tenant> findAllBySalesPocIdAndTenantNameContainingIgnoreCase(Users salesPocId, String tenantName, Pageable pageable);

    Page<Tenant> findAllByTenantNameContainingIgnoreCase(String tenantName, Pageable pageable);

    Optional<Tenant> findByTenantUuid(String tenantUUID);


}
