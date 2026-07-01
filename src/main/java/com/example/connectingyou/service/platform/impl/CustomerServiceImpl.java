package com.example.connectingyou.service.platform.impl;

import com.example.connectingyou.config.TenantContext;
import com.example.connectingyou.dto.customertenant.response.GetAllMeterBillsResponseDto;
import com.example.connectingyou.dto.platform.customercontroller.response.DashboardResponseDto;
import com.example.connectingyou.dto.platform.customercontroller.response.GetCustomersTenantMetersResponseDto;
import com.example.connectingyou.entity.platform.Customer;
import com.example.connectingyou.entity.platform.Tenant;
import com.example.connectingyou.entity.platform.TenantCustomer;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.NotFoundException;
import com.example.connectingyou.mappings.platform.CustomerControllerMapping;
import com.example.connectingyou.repository.platform.CustomerRepository;
import com.example.connectingyou.repository.platform.TenantCustomerRepository;
import com.example.connectingyou.repository.platform.TenantRepository;
import com.example.connectingyou.service.common.CustomerTenantCommonService;
import com.example.connectingyou.service.platform.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerServiceImpl implements CustomerService {

  private final TenantCustomerRepository tenantCustomerRepository;
  private final CustomerRepository customerRepository;
  private final CustomerControllerMapping customerControllerMapping;
  private final CustomerTenantCommonService customerTenantCommonService;
  private final TenantRepository tenantRepository;

  @Override
  public DashboardResponseDto dashboard(Users user) {

    Customer customer = findCustomerById(user.getUserId());

    List<TenantCustomer> customerTenants = tenantCustomerRepository.findAllByCustomer(customer);

    return customerControllerMapping.dashboardResponse(customerTenants, customer, user);
  }

  @Override
  public List<GetCustomersTenantMetersResponseDto> getTenantMeters(Long tenantId, Users user) {

    Customer customer = findCustomerById(user.getUserId());

    List<TenantCustomer> meters = tenantCustomerRepository.findAllByCustomer(customer);

    return customerControllerMapping.getAllMeters(meters);
  }

  @Override
  public Page<GetAllMeterBillsResponseDto> getAllMeterBills(
      Long tenantId, Long meterId, Users user, int page, int size) {

    Tenant tenant = findTenantById(tenantId);
    Customer customer = findCustomerById(user.getUserId());

    TenantContext.setCurrentTenant(tenant.getTenantSchemaName());

    return customerTenantCommonService.getAllCustomerBills(
        meterId, customer.getCustomerId(), customer.getArea().getAreaId(), page, size);
  }

  private Customer findCustomerById(Long userId) {
    return customerRepository
        .findCustomerByUserUserId(userId)
        .orElseThrow(() -> new NotFoundException(ExceptionMessages.CUSTOMER_NOT_FOUND));
  }

  private Tenant findTenantById(Long tenantId) {
    return tenantRepository
        .findById(tenantId)
        .orElseThrow(() -> new NotFoundException(ExceptionMessages.TENANT_NOT_FOUND));
  }
}
