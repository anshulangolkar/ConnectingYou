package com.example.connectingyou.mappings.tenant;

import com.example.connectingyou.dto.platform.crmcontroller.response.GetMetersResponseDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.AddMeterDetailsRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.request.CreateBpoRequestDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.response.*;
import com.example.connectingyou.entity.tenant.*;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TenantOperationsControllerMapping {

  public TenantBpo createBpoToEntity(
      CreateBpoRequestDto request, GetStateResponseDto state, TenantUsers user) {
    return TenantBpo.builder()
        .bpoName(request.getBpoName())
        .stateId(state.getStateId())
        .stateName(state.getStateName())
        .createdBy(user)
        .build();
  }

  public CreateBpoResponseDto createBpoToDto(TenantBpo bpoDetails) {
    return CreateBpoResponseDto.builder()
        .bpoId(bpoDetails.getTenantBpoId())
        .bpoName(bpoDetails.getBpoName())
        .stateId(bpoDetails.getStateId())
        .stateName(bpoDetails.getStateName())
        .createdBy(
            bpoDetails.getCreatedBy().getFirstName()
                + " "
                + bpoDetails.getCreatedBy().getLastName())
        .build();
  }

  public MeterTypes addMeterToDto(AddMeterDetailsRequestDto request) {
    return MeterTypes.builder()
        .meterName(request.getMeterName())
        .ratePerUnit(request.getRatePerUnit())
        .numberOfPhotos(request.getNumberOfPhotos())
        .photoUploadInterval(request.getPhotoUploadInterval())
        .isActive(true)
        .build();
  }

  public AddMeterDetailsResponseDto addMeterToDto(MeterTypes meter) {
    return AddMeterDetailsResponseDto.builder()
        .meterId(meter.getMeterTypeId())
        .meterName(meter.getMeterName())
        .ratePerUnit(meter.getRatePerUnit())
        .numberOfPhotos(meter.getNumberOfPhotos())
        .photoUploadInterval(meter.getPhotoUploadInterval())
        .isActive(meter.isActive())
        .build();
  }

  public GetBpoResponseDto getBpoResponse(TenantBpo bpo) {
    return GetBpoResponseDto.builder()
        .bpoId(bpo.getTenantBpoId())
        .bpoName(bpo.getBpoName())
        .stateId(bpo.getStateId())
        .stateName(bpo.getStateName())
        .build();
  }

  public Page<GetBpoResponseDto> getBpoListResponse(Page<TenantBpo> bpoList) {
    return bpoList.map(this::getBpoResponse);
  }

  public GetStateAndDistrictResponseDto getStateAndDistrictResponse(
      GetStateResponseDto stateDetails, List<GetDistrictResponseDto> districtList) {
    return GetStateAndDistrictResponseDto.builder()
        .stateDetails(stateDetails)
        .districtDetails(districtList)
        .build();
  }

  public GetDistrictAndCitiesResponseDto getDistrictAndCitiesResponse(
      GetDistrictResponseDto districtDetails, List<GetCityResponseDto> cities) {
    return GetDistrictAndCitiesResponseDto.builder()
        .districtDetails(districtDetails)
        .cityList(cities)
        .build();
  }

  public EmployeeDetailsDto employeeDetails(TenantUsers user) {
    return EmployeeDetailsDto.builder()
        .employeeId(user.getTenantUserId())
        .firstName(user.getFirstName())
        .lastName(user.getLastName())
        .build();
  }

  public AssignEmployeeToBpoResponseDto assignEmployeeToBpoResponse(
      TenantBpo tenantBpo, BpoUser bpoUSerDetails, TenantUsers employee) {
    return AssignEmployeeToBpoResponseDto.builder()
        .bpoId(tenantBpo.getTenantBpoId())
        .bpoName(tenantBpo.getBpoName())
        .employeeDetails(employeeDetails(employee))
        .stateDetails(
            GetStateResponseDto.builder()
                .stateId(bpoUSerDetails.getStateId())
                .stateName(bpoUSerDetails.getStateName())
                .build())
        .bpoCreatedBy(employeeDetails(tenantBpo.getCreatedBy()))
        .build();
  }

  public GetBpoDetailsResponseDto getBpoDetailsResponse(TenantBpo bpo, Long numberOfEmployees) {
    return GetBpoDetailsResponseDto.builder()
        .bpoDetails(getBpoResponse(bpo))
        .createdBy(employeeDetails(bpo.getCreatedBy()))
        .numberOfEmployees(numberOfEmployees)
        .build();
  }

  public GetMetersResponseDto getMetersResponse(MeterTypes meterTypes) {
    return GetMetersResponseDto.builder()
        .meterId(meterTypes.getMeterTypeId())
        .meterName(meterTypes.getMeterName())
        .ratePerUnit(meterTypes.getRatePerUnit())
        .build();
  }

  public Page<GetMetersResponseDto> getAllMeters(Page<MeterTypes> meterTypes) {
    return meterTypes.map(this::getMetersResponse);
  }

  public GetMeterDetailsResponseDto getMeterDetailsResponse(MeterTypes meterType) {
    return GetMeterDetailsResponseDto.builder()
        .meterId(meterType.getMeterTypeId())
        .meterName(meterType.getMeterName())
        .ratePerUnit(meterType.getRatePerUnit())
        .requiredNumberOfPhotos(meterType.getNumberOfPhotos())
        .requiredPhotoUploadInterval(meterType.getPhotoUploadInterval())
        .isActive(meterType.isActive())
        .build();
  }

  public GenerateCustomerMeterBillResponseDto generateCustomerMeterBillResponse(CustomerBill bill) {
    return GenerateCustomerMeterBillResponseDto.builder()
        .customerBillId(bill.getCustomerBillId())
        .billDate(bill.getBillDate())
        .unitsConsumed(bill.getUnitsConsumed())
        .ratePerUnit(bill.getRatePerUnit())
        .amountDue(bill.getAmountDue())
        .dueDate(bill.getDueDate())
        .paymentStatus(bill.getStatus())
        .customerDetails(customerDetails(bill.getCustomerMeter().getCustomer()))
        .meterDetails(meterDetails(bill.getCustomerMeter().getMeterType()))
        .build();
  }

  public GenerateCustomerMeterBillResponseDto.CustomerDetails customerDetails(
      TenantCustomers customers) {
    return GenerateCustomerMeterBillResponseDto.CustomerDetails.builder()
        .customerId(customers.getTenantCustomerId())
        .customerName(customers.getFirstName() + " " + customers.getLastName())
        .email(customers.getEmail())
        .build();
  }

  public GenerateCustomerMeterBillResponseDto.MeterDetails meterDetails(MeterTypes meter) {
    return GenerateCustomerMeterBillResponseDto.MeterDetails.builder()
        .meterId(meter.getMeterTypeId())
        .meterName(meter.getMeterName())
        .build();
  }
}
