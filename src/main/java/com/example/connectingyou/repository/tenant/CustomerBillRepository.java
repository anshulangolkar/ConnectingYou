package com.example.connectingyou.repository.tenant;

import com.example.connectingyou.entity.tenant.CustomerBill;
import com.example.connectingyou.entity.tenant.CustomerMeter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerBillRepository extends JpaRepository<CustomerBill, Long> {

  Page<CustomerBill> findAllByCustomerMeter(CustomerMeter customerMeter, Pageable pageable);
}
