package com.example.connectingyou.repository.platform;

import com.example.connectingyou.constant.platform.MeterInstallationStatus;
import com.example.connectingyou.entity.platform.CustomerMeterInstallation;
import com.example.connectingyou.entity.platform.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerMeterInstallationRepository extends JpaRepository<CustomerMeterInstallation, Long> {

    Page<CustomerMeterInstallation> findAllByCrm(Users crm, Pageable pageable);

    Page<CustomerMeterInstallation> findAllByInstallationStatusAndTechnician(MeterInstallationStatus status, Users technician, Pageable pageable);



}
