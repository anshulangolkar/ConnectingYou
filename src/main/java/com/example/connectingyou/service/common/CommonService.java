package com.example.connectingyou.service.common;

import com.example.connectingyou.dto.platform.billercontroller.request.UploadMeterReadingPhotoRequestDto;
import com.example.connectingyou.dto.platform.billercontroller.response.UploadMeterReadingPhotoResponseDto;
import com.example.connectingyou.dto.tenant.tenantoperationscontroller.response.*;
import com.example.connectingyou.entity.platform.Area;
import com.example.connectingyou.entity.platform.Invitation;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.entity.tenant.MeterTypes;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CommonService {

  boolean saveTenantPocInvite(Invitation invitation);

  List<GetStateResponseDto> getAllStates();

  GetStateResponseDto getStateDetails(Long stateId);

  Page<MeterTypes> getAllTenantMeters(Long tenantId, int page, int size, String search);

  MeterTypes getMeterDetails(Long meterId);

  boolean addCustomerAndMeter(Long customerId, Users user, Area area, MeterTypes meterType);

  boolean activateCustomerMeter(Long customerId, Long meterId, Long areaId);

  List<GetDistrictResponseDto> GetAllDistricts(Long stateId);

  GetDistrictResponseDto getDistrictDetails(Long districtId);

  List<GetCityResponseDto> getAllCities(Long districtId);

  GetCityResponseDto getCityDetails(Long cityId);

  GetStateDistrictCityResponse getStateDistrictCityResponse(
      Long cityId, Long districtId, Long stateId);

  UploadMeterReadingPhotoResponseDto uploadMeterUnits(
      Long areaId,
      Long customerId,
      Long meterId,
      UploadMeterReadingPhotoRequestDto request,
      Long billerId,
      String billerName);
}
