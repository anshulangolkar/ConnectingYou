package com.example.connectingyou.repository.platform;

import com.example.connectingyou.entity.platform.TenantBilling;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TenantBillingRepository extends JpaRepository<TenantBilling, Long> {
}
