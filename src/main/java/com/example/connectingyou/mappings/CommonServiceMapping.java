package com.example.connectingyou.mappings;

import com.example.connectingyou.dto.platform.billercontroller.response.UploadMeterReadingPhotoResponseDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.response.GetCityResponseDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.response.GetDistrictResponseDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.response.GetStateDistrictCityResponse;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.response.GetStateResponseDto;
import com.example.connectingyou.entity.platform.City;
import com.example.connectingyou.entity.platform.District;
import com.example.connectingyou.entity.platform.State;
import com.example.connectingyou.entity.tenant.MeterReading;
import com.example.connectingyou.entity.tenant.MeterTypes;
import com.example.connectingyou.entity.tenant.TenantCustomers;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CommonServiceMapping {

  public GetStateResponseDto getState(State state) {
    return GetStateResponseDto.builder()
        .stateId(state.getStateId())
        .stateName(state.getStateName())
        .build();
  }

  public GetCityResponseDto getCity(City city) {
    return GetCityResponseDto.builder()
        .cityId(city.getCityId())
        .cityName(city.getCityName())
        .build();
  }

  public List<GetCityResponseDto> getAllCitiesResponse(List<City> cities) {
    return cities.stream().map(this::getCity).toList();
  }

  public List<GetStateResponseDto> getAllStatesResponse(List<State> stateList) {
    return stateList.stream().map(this::getState).toList();
  }

  public GetDistrictResponseDto getDistrictResponse(District district) {
    return GetDistrictResponseDto.builder()
        .districtId(district.getDistrictId())
        .districtName(district.getDistrictName())
        .build();
  }

  public List<GetDistrictResponseDto> getAllDistrictsResponse(List<District> districts) {
    return districts.stream().map(this::getDistrictResponse).toList();
  }

  public GetStateDistrictCityResponse getStateDistrictCityResponse(
      State state, District district, City city) {
    return GetStateDistrictCityResponse.builder()
        .cityId(city.getCityId())
        .cityName(city.getCityName())
        .districtId(district.getDistrictId())
        .districtName(district.getDistrictName())
        .stateId(state.getStateId())
        .stateName(state.getStateName())
        .build();
  }

  public UploadMeterReadingPhotoResponseDto uploadMeterReadingPhotoResponse(
      MeterReading meterReading, MeterTypes meterType, TenantCustomers customer) {
    return UploadMeterReadingPhotoResponseDto.builder()
        .meterReadingId(meterReading.getMeterReadingId())
        .billerId(meterReading.getBillerId())
        .billerName(meterReading.getBillerName())
        .uploadedOn(meterReading.getUploadedOn())
        .status(meterReading.getMeterReadingStatus())
        .meterDetails(meterDetails(meterType))
        .customerDetails(customerDetails(customer))
        .build();
  }

  public UploadMeterReadingPhotoResponseDto.MeterDetails meterDetails(MeterTypes meterType) {
    return UploadMeterReadingPhotoResponseDto.MeterDetails.builder()
        .meterId(meterType.getMeterTypeId())
        .meterName(meterType.getMeterName())
        .build();
  }

  public UploadMeterReadingPhotoResponseDto.CustomerDetails customerDetails(
      TenantCustomers customer) {
    return UploadMeterReadingPhotoResponseDto.CustomerDetails.builder()
        .tenantCustomerId(customer.getTenantCustomerId())
        .firstName(customer.getFirstName())
        .lastName(customer.getLastName())
        .email(customer.getEmail())
        .build();
  }
}
