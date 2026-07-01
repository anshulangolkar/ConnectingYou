package com.example.connectingyou.service.platform.impl;

import com.example.connectingyou.config.TenantContext;
import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.dto.platform.billercontroller.request.UploadMeterReadingPhotoRequestDto;
import com.example.connectingyou.dto.platform.billercontroller.response.GetCustomerMetersResponseDto;
import com.example.connectingyou.dto.platform.billercontroller.response.UploadMeterReadingPhotoResponseDto;
import com.example.connectingyou.dto.platform.crmcontroller.response.GetCustomerResponseDto;
import com.example.connectingyou.entity.platform.*;
import com.example.connectingyou.exception.AuthorizationException;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.NotFoundException;
import com.example.connectingyou.mappings.platform.BillerControllerMapping;
import com.example.connectingyou.repository.platform.*;
import com.example.connectingyou.service.common.CommonService;
import com.example.connectingyou.service.platform.BillerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BillerServiceImpl implements BillerService {

  private final CustomerRepository customerRepository;
  private final UsersRepository usersRepository;
  private final AreaRepository areaRepository;
  private final TenantCustomerRepository tenantCustomerRepository;
  private final BillerControllerMapping billerControllerMapping;
  private final TenantRepository tenantRepository;
  private final CommonService commonService;

  @Override
  public Page<GetCustomerResponseDto> getAllCustomers(
      Long areaId, Users biller, int page, int size, String search) {

    Area area = findAreaById(areaId);

    PageRequest pageRequest = PageRequest.of(page, size);

    if (!isAdminOrManagement(biller) && !biller.getUserId().equals(area.getBiller().getUserId())) {
      throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
    }

    return customerRepository.findAllCustomers(area.getAreaId(), pageRequest);
  }

  @Override
  public GetCustomerMetersResponseDto getCustomerMeters(
      Long areaId, Long customerId, Users biller) {

    Customer customer = findCustomerById(customerId);
    Area area = findAreaById(areaId);

    List<TenantCustomer> tenantCustomers =
        tenantCustomerRepository.findByCustomerAndArea(customer, area);

    GetCustomerResponseDto customerDetails =
        customerRepository.findCustomerDetail(area.getAreaId(), customer.getCustomerId());

    return billerControllerMapping.getCustomerMetersResponse(customerDetails, tenantCustomers);
  }

  @Override
  @Transactional(propagation = Propagation.REQUIRES_NEW)
  public UploadMeterReadingPhotoResponseDto uploadMeterPhoto(
      Long areaId,
      Long customerId,
      Long meterId,
      UploadMeterReadingPhotoRequestDto request,
      Users user) {

    Area area = findAreaById(areaId);
    Customer customer = findCustomerById(customerId);
    Tenant tenant = findTenantById(request.getTenantId());

    TenantContext.setCurrentTenant(tenant.getTenantSchemaName());

    return commonService.uploadMeterUnits(
        area.getAreaId(),
        customer.getCustomerId(),
        meterId,
        request,
        user.getUserId(),
        user.getFirstName() + " " + user.getLastName());
  }

  private boolean isAdminOrManagement(Users user) {
    return user.getRoles().contains(Role.ADMIN) || user.getRoles().contains(Role.MANAGEMENT);
  }

  private Area findAreaById(Long areId) {
    return areaRepository
        .findById(areId)
        .orElseThrow(() -> new NotFoundException(ExceptionMessages.AREA_NOT_FOUND));
  }

  private Customer findCustomerById(Long customerId) {
    return customerRepository
        .findById(customerId)
        .orElseThrow(() -> new NotFoundException(ExceptionMessages.CUSTOMER_NOT_FOUND));
  }

  private Tenant findTenantById(Long tenantId) {
    return tenantRepository
        .findById(tenantId)
        .orElseThrow(() -> new NotFoundException(ExceptionMessages.TENANT_NOT_FOUND));
  }
}
