package com.example.connectingyou.repository.tenant;

import com.example.connectingyou.entity.tenant.MeterTypes;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MeterTypesRepository extends JpaRepository<MeterTypes, Long> {

    boolean existsByMeterName( String meterName);

    Page<MeterTypes> findMeterByMeterNameContainsIgnoreCase(String meterName,Pageable pageable);

}
