package com.example.connectingyou.repository.tenant;

import com.example.connectingyou.entity.tenant.MeterReading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MeterReadingRepository extends JpaRepository<MeterReading, Long> {

  Optional<MeterReading>
      findTopByCustomerMeterCustomerMeterIdOrderByUploadedOnDescMeterReadingIdDesc(
          Long customerMeterId);
}
