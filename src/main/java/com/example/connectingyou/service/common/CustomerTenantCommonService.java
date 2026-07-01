package com.example.connectingyou.service.common;

import com.example.connectingyou.dto.customertenant.response.GetAllMeterBillsResponseDto;
import org.springframework.data.domain.Page;

public interface CustomerTenantCommonService {

  Page<GetAllMeterBillsResponseDto> getAllCustomerBills(
      Long meterId, Long platformCustomerId, Long areaId, int page, int size);
}
