package com.example.connectingyou.service.tenant.impl;

import com.example.connectingyou.constant.tenant.MeterReadingStatus;
import com.example.connectingyou.constant.tenant.TenantRoles;
import com.example.connectingyou.dto.platform.crmcontroller.response.GetMetersResponseDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.AddMeterDetailsRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.AssignEmployeeToBpoRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.CreateBpoRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.GenerateCustomerMeterBillRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.response.*;
import com.example.connectingyou.entity.tenant.*;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.InvalidRequestException;
import com.example.connectingyou.exception.NotFoundException;
import com.example.connectingyou.mappings.tenant.TenantOperationsControllerMapping;
import com.example.connectingyou.repository.tenant.*;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.common.CommonService;
import com.example.connectingyou.service.tenant.TenantOperationsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TenantOperationsServiceImpl implements TenantOperationsService {

  private final CommonService commonService;
  private final TenantOperationsControllerMapping tenantOperationsControllerMapping;
  private final TenantBpoRepository tenantBpoRepository;
  private final MeterTypesRepository meterTypesRepository;
  private final TenantUsersRepository tenantUsersRepository;
  private final BpoUserRepository bpoUserRepository;
  private final MeterReadingRepository meterReadingRepository;
  private final CustomerBillRepository customerBillRepository;

  @Override
  public List<GetStateResponseDto> getAllStates() {
    return commonService.getAllStates();
  }

  @Override
  public CreateBpoResponseDto createBpo(CreateBpoRequestDto request, TenantUsers user) {

    if (isOperationalHead(user)) {
      throw new InvalidRequestException(ExceptionMessages.INVALID_ROLE);
    }

    GetStateResponseDto state = commonService.getStateDetails(request.getStateId());

    TenantBpo bpoDetails =
        tenantBpoRepository.save(
            tenantOperationsControllerMapping.createBpoToEntity(request, state, user));

    return tenantOperationsControllerMapping.createBpoToDto(bpoDetails);
  }

  @Override
  public AddMeterDetailsResponseDto addMeter(AddMeterDetailsRequestDto request, TenantUsers user) {

    if (isOperationalHead(user)) {
      throw new InvalidRequestException(ExceptionMessages.INVALID_ROLE);
    }

    if (meterTypesRepository.existsByMeterName(request.getMeterName())) {
      throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
    }

    MeterTypes meterDetails =
        meterTypesRepository.save(tenantOperationsControllerMapping.addMeterToDto(request));

    return tenantOperationsControllerMapping.addMeterToDto(meterDetails);
  }

  @Override
  public Page<GetBpoResponseDto> getAllBpoList(
      TenantUsers user, int page, int size, String search) {

    PageRequest pageRequest = PageRequest.of(page, size);

    if (isOperationalHead(user)) {
      throw new InvalidRequestException(ExceptionMessages.INVALID_ROLE);
    }

    Page<TenantBpo> bpoList;

    if (search == null) {
      bpoList = tenantBpoRepository.findAll(pageRequest);
      return tenantOperationsControllerMapping.getBpoListResponse(bpoList);
    }

    bpoList = tenantBpoRepository.findAllByStateNameContainingIgnoreCase(search, pageRequest);

    return tenantOperationsControllerMapping.getBpoListResponse(bpoList);
  }

  @Override
  public GetStateAndDistrictResponseDto getAllDistricts(Long stateId) {

    GetStateResponseDto stateDetails = commonService.getStateDetails(stateId);

    List<GetDistrictResponseDto> districtList =
        commonService.GetAllDistricts(stateDetails.getStateId());

    return tenantOperationsControllerMapping.getStateAndDistrictResponse(
        stateDetails, districtList);
  }

  @Override
  public GetDistrictAndCitiesResponseDto getAllCities(Long stateId, Long districtId) {
    GetStateResponseDto stateDetails = commonService.getStateDetails(stateId);
    GetDistrictResponseDto district = commonService.getDistrictDetails(districtId);

    List<GetCityResponseDto> cities = commonService.getAllCities(district.getDistrictId());

    return tenantOperationsControllerMapping.getDistrictAndCitiesResponse(district, cities);
  }

  @Override
  public AssignEmployeeToBpoResponseDto assignEmployeeToBpo(
      Long bpoId, AssignEmployeeToBpoRequestDto request, TenantUsers user) {

    TenantBpo bpo = findBpoById(bpoId);

    TenantUsers employee = findUserById(request.getEmployeeId());

    if (bpoUserRepository.existsBpoUserByUser(employee)) {
      throw new InvalidRequestException(ExceptionMessages.BPO_EMPLOYEE_EXISTS);
    }

    GetStateDistrictCityResponse geography =
        commonService.getStateDistrictCityResponse(
            request.getStateId(), request.getDistrictId(), request.getCityId());

    BpoUser bpoUser =
        bpoUserRepository.save(
            BpoUser.builder()
                .user(employee)
                .stateId(geography.getStateId())
                .stateName(geography.getStateName())
                .districtId(geography.getDistrictId())
                .districtName(geography.getDistrictName())
                .cityId(geography.getCityId())
                .cityName(geography.getCityName())
                .bpo(bpo)
                .build());

    return tenantOperationsControllerMapping.assignEmployeeToBpoResponse(bpo, bpoUser, employee);
  }

  @Override
  public GetBpoDetailsResponseDto getBpoDetails(Long bpoId) {

    TenantBpo bpoDetails = findBpoById(bpoId);
    Long numberOfEmployees = bpoUserRepository.countAllByBpo(bpoDetails);

    return tenantOperationsControllerMapping.getBpoDetailsResponse(bpoDetails, numberOfEmployees);
  }

  @Override
  public Page<GetMetersResponseDto> getAllMeters(int page, int size, String search) {

    PageRequest pageRequest = PageRequest.of(page, size);

    Page<MeterTypes> meterTypes;

    if (search == null) {
      meterTypes = meterTypesRepository.findAll(pageRequest);
      return tenantOperationsControllerMapping.getAllMeters(meterTypes);
    }
    meterTypes = meterTypesRepository.findMeterByMeterNameContainsIgnoreCase(search, pageRequest);
    return tenantOperationsControllerMapping.getAllMeters(meterTypes);
  }

  @Override
  public GetMeterDetailsResponseDto getMeterDetails(Long meterId) {

    MeterTypes meterType = findMeterTypeById(meterId);

    return tenantOperationsControllerMapping.getMeterDetailsResponse(meterType);
  }

  @Override
  public GenerateCustomerMeterBillResponseDto generateCustomerBill(
      Long meterReadingId, GenerateCustomerMeterBillRequestDto request) {

    MeterReading meterReading = findMeterReadingById(meterReadingId);

    MeterReadingStatus status = MeterReadingStatus.toValue(request.getStatus());

    meterReading.setMeterReadingStatus(status);
    meterReadingRepository.save(meterReading);

    Float unitsConsumed = meterReading.getCurrentReading() - meterReading.getPreviousReading();
    Float ratePerUnit = meterReading.getCustomerMeter().getMeterType().getRatePerUnit();

    CustomerBill bill =
        customerBillRepository.save(
            CustomerBill.builder()
                .customerMeter(meterReading.getCustomerMeter())
                .billDate(LocalDate.now())
                .unitsConsumed(unitsConsumed)
                .ratePerUnit(ratePerUnit)
                .amountDue(ratePerUnit * unitsConsumed)
                .dueDate(LocalDate.now().plusDays(10))
                .meterReading(meterReading)
                .build());

    return tenantOperationsControllerMapping.generateCustomerMeterBillResponse(bill);
  }

  private boolean isOperationalHead(TenantUsers user) {
    return !user.getRoles().contains(TenantRoles.OPERATION);
  }

  private TenantBpo findBpoById(Long bpoId) {
    return tenantBpoRepository
        .findById(bpoId)
        .orElseThrow(() -> new NotFoundException(ExceptionMessages.BPO_NOT_FOUND));
  }

  private TenantUsers findUserById(Long userId) {
    return tenantUsersRepository
        .findById(userId)
        .orElseThrow(() -> new NotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));
  }

  private MeterTypes findMeterTypeById(Long meterId) {
    return meterTypesRepository
        .findById(meterId)
        .orElseThrow(() -> new NotFoundException(ExceptionMessages.METER_NOT_FOUND));
  }

  private MeterReading findMeterReadingById(Long meterReadingId) {
    return meterReadingRepository
        .findById(meterReadingId)
        .orElseThrow(() -> new NotFoundException(ExceptionMessages.METER_READING_NOT_FOUND));
  }
}
