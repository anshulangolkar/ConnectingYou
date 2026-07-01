package com.example.connectingyou.service.common.impl;

import com.example.connectingyou.config.TenantContext;
import com.example.connectingyou.constant.tenant.MeterStatus;
import com.example.connectingyou.constant.tenant.TenantRoles;
import com.example.connectingyou.dto.platform.billercontroller.request.UploadMeterReadingPhotoRequestDto;
import com.example.connectingyou.dto.platform.billercontroller.response.UploadMeterReadingPhotoResponseDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.response.*;
import com.example.connectingyou.entity.platform.*;
import com.example.connectingyou.entity.tenant.*;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.InvalidRequestException;
import com.example.connectingyou.exception.NotFoundException;
import com.example.connectingyou.mappings.CommonServiceMapping;
import com.example.connectingyou.repository.platform.*;
import com.example.connectingyou.repository.tenant.*;
import com.example.connectingyou.service.common.CommonService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(propagation = Propagation.REQUIRES_NEW)
public class CommonServiceImpl implements CommonService {

  private final TenantInvitationRepository tenantInvitationRepository;
  private final StateRepository stateRepository;
  private final CommonServiceMapping commonServiceMapping;
  private final MeterTypesRepository meterTypesRepository;
  private final TenantCustomersRepository tenantCustomersRepository;
  private final CustomerMeterRepository customerMeterRepository;
  private final CityRepository cityRepository;
  private final DistrictRepository districtRepository;
  private final CustomerBillRepository customerBillRepository;
  private final MeterReadingRepository meterReadingRepository;

  @Override
  public boolean saveTenantPocInvite(Invitation invitation) {

    tenantInvitationRepository.save(
        TenantInvitation.builder()
            .fullName(invitation.getFullName())
            .email(invitation.getEmail())
            .roles(List.of(TenantRoles.TENANT_POC))
            .createdAt(invitation.getCreatedAt())
            .expiresAt(invitation.getExpiresAt())
            .uniqueKey(invitation.getUniqueKey())
            .inviterId(null)
            .build());

    return true;
  }

  @Override
  public List<GetStateResponseDto> getAllStates() {
    return commonServiceMapping.getAllStatesResponse(stateRepository.findAll());
  }

  @Override
  public GetStateResponseDto getStateDetails(Long stateId) {

    State state =
        stateRepository
            .findById(stateId)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.STATE_NOT_FOUND));

    return commonServiceMapping.getState(state);
  }

  @Override
  public Page<MeterTypes> getAllTenantMeters(Long tenantId, int page, int size, String search) {

    PageRequest pageRequest = PageRequest.of(page, size);

    Page<MeterTypes> meters;

    if (search == null) {
      meters = meterTypesRepository.findAll(pageRequest);
      return meters;
    }

    meters = meterTypesRepository.findMeterByMeterNameContainsIgnoreCase(search, pageRequest);

    return meters;
  }

  @Override
  public MeterTypes getMeterDetails(Long meterId) {
    return meterTypesRepository
        .findById(meterId)
        .orElseThrow(() -> new NotFoundException(ExceptionMessages.METER_NOT_FOUND));
  }

  @Override
  public boolean addCustomerAndMeter(Long customerId, Users user, Area area, MeterTypes meterType) {

    TenantCustomers tenantCustomer;

    if (!tenantCustomersRepository.existsByEmail(user.getEmail())) {

      tenantCustomer =
          tenantCustomersRepository.save(
              TenantCustomers.builder()
                  .firstName(user.getFirstName())
                  .lastName(user.getLastName())
                  .email(user.getEmail())
                  .isActive(true)
                  .areaId(area.getAreaId())
                  .areaName(area.getAreaName())
                  .build());
    } else {
      tenantCustomer = tenantCustomersRepository.findTenantCustomersByEmail(user.getEmail());
    }

    customerMeterRepository.save(
        CustomerMeter.builder()
            .customer(tenantCustomer)
            .meterType(meterType)
            .areaId(area.getAreaId())
            .customerMeterId(customerId)
            .build());
    return true;
  }

  @Transactional(propagation = Propagation.REQUIRES_NEW)
  @Override
  public boolean activateCustomerMeter(Long customerId, Long meterId, Long areaId) {

    CustomerMeter customerMeter =
        customerMeterRepository
            .findByMeterTypeMeterTypeIdAndPlatformCustomerIdAndAreaId(meterId, customerId, areaId)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.METER_NOT_FOUND));

    if (!customerMeter.getMeterStatus().equals(MeterStatus.PENDING)) {
      throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
    }

    customerMeter.setMeterStatus(MeterStatus.ACTIVE);
    customerMeter.setConnectionDate(LocalDate.now());

    customerMeterRepository.save(customerMeter);

    return true;
  }

  @Override
  public List<GetDistrictResponseDto> GetAllDistricts(Long stateId) {

    List<District> districtList = districtRepository.findAllByStateStateId(stateId);

    return commonServiceMapping.getAllDistrictsResponse(districtList);
  }

  public GetDistrictResponseDto getDistrictDetails(Long districtId) {
    District district =
        districtRepository
            .findById(districtId)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.DISTRICT_NOT_FOUND));

    return GetDistrictResponseDto.builder()
        .districtId(district.getDistrictId())
        .districtName(district.getDistrictName())
        .build();
  }

  @Override
  public List<GetCityResponseDto> getAllCities(Long districtId) {

    List<City> cities = cityRepository.findAllByDistrictDistrictId(districtId);

    return commonServiceMapping.getAllCitiesResponse(cities);
  }

  @Override
  public GetCityResponseDto getCityDetails(Long cityId) {

    City city =
        cityRepository
            .findById(cityId)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.CITY_NOT_FOUND));

    return commonServiceMapping.getCity(city);
  }

  @Override
  public GetStateDistrictCityResponse getStateDistrictCityResponse(
      Long cityId, Long districtId, Long stateId) {

    City city =
        cityRepository
            .findById(cityId)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.CITY_NOT_FOUND));
    District district =
        districtRepository
            .findById(districtId)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.DISTRICT_NOT_FOUND));
    State state =
        stateRepository
            .findById(stateId)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.DISTRICT_NOT_FOUND));

    return commonServiceMapping.getStateDistrictCityResponse(state, district, city);
  }

  @Override
  public UploadMeterReadingPhotoResponseDto uploadMeterUnits(
      Long areaId,
      Long customerId,
      Long meterId,
      UploadMeterReadingPhotoRequestDto request,
      Long billerId,
      String billerName) {

    MeterTypes meter =
        meterTypesRepository
            .findById(meterId)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.METER_NOT_FOUND));

    CustomerMeter customerMeter =
        customerMeterRepository
            .findByMeterTypeMeterTypeIdAndPlatformCustomerIdAndAreaId(
                meter.getMeterTypeId(), customerId, areaId)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.CUSTOMER_NOT_FOUND));

    MeterReading latestReading =
        meterReadingRepository
            .findTopByCustomerMeterCustomerMeterIdOrderByUploadedOnDescMeterReadingIdDesc(
                customerMeter.getCustomerMeterId())
            .orElse(null);

    float previousReading = latestReading != null ? latestReading.getCurrentReading() : 0F;

    MeterReading meterReading =
        meterReadingRepository.save(
            MeterReading.builder()
                .customerMeter(customerMeter)
                .billerId(billerId)
                .billerName(billerName)
                .photoUrl(request.getPhotoUrl())
                .previousReading(previousReading)
                .currentReading(request.getUnitsConsumed())
                .build());

    return commonServiceMapping.uploadMeterReadingPhotoResponse(
        meterReading, meter, customerMeter.getCustomer());
  }
}
