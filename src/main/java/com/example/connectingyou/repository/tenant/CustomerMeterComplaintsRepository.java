package com.example.connectingyou.repository.tenant;

import com.example.connectingyou.entity.tenant.CustomerMeterComplaints;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerMeterComplaintsRepository extends JpaRepository<CustomerMeterComplaints, Long> {
}
