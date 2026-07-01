package com.example.connectingyou.service.common.impl;

import com.example.connectingyou.dto.customertenant.response.GetAllMeterBillsResponseDto;
import com.example.connectingyou.entity.tenant.CustomerBill;
import com.example.connectingyou.entity.tenant.CustomerMeter;
import com.example.connectingyou.entity.tenant.MeterReading;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.NotFoundException;
import com.example.connectingyou.mappings.CustomerTenantCommonMappings;
import com.example.connectingyou.repository.tenant.CustomerBillRepository;
import com.example.connectingyou.repository.tenant.CustomerMeterRepository;
import com.example.connectingyou.service.common.CustomerTenantCommonService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(propagation = Propagation.REQUIRES_NEW)
public class CustomerTenantCommonServiceImpl implements CustomerTenantCommonService {

  private final CustomerMeterRepository customerMeterRepository;
  private final CustomerBillRepository customerBillRepository;
  private final CustomerTenantCommonMappings customerTenantCommonMapping;

  public Page<GetAllMeterBillsResponseDto> getAllCustomerBills(
      Long meterId, Long platformCustomerId, Long areaId, int page, int size) {

    PageRequest pageRequest = PageRequest.of(page, size);

    CustomerMeter customerMeter =
        customerMeterRepository
            .findByMeterTypeMeterTypeIdAndPlatformCustomerIdAndAreaId(
                meterId, platformCustomerId, areaId)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.METER_NOT_FOUND));

    Page<CustomerBill> bills =
        customerBillRepository.findAllByCustomerMeter(customerMeter, pageRequest);

    return customerTenantCommonMapping.getAllBills(bills);
  }
}
