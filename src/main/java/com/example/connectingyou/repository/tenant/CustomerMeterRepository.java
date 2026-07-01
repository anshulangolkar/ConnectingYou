package com.example.connectingyou.repository.tenant;

import com.example.connectingyou.constant.tenant.MeterStatus;
import com.example.connectingyou.entity.tenant.CustomerMeter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerMeterRepository extends JpaRepository<CustomerMeter, Long> {

    Optional<CustomerMeter> findByMeterTypeMeterTypeIdAndPlatformCustomerIdAndAreaId(Long meterId,Long platformCustomerId , Long areaId);

}
