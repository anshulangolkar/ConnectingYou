package com.example.connectingyou.repository.tenant;

import com.example.connectingyou.entity.tenant.TenantCustomers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TenantCustomersRepository extends JpaRepository<TenantCustomers, Long> {

    TenantCustomers findTenantCustomersByEmail(String email);
    boolean existsByEmail(String email);


}
