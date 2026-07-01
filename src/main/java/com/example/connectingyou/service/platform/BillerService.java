package com.example.connectingyou.service.platform;

import com.example.connectingyou.dto.platform.billercontroller.request.UploadMeterReadingPhotoRequestDto;
import com.example.connectingyou.dto.platform.billercontroller.response.GetCustomerMetersResponseDto;
import com.example.connectingyou.dto.platform.billercontroller.response.UploadMeterReadingPhotoResponseDto;
import com.example.connectingyou.dto.platform.crmcontroller.response.GetCustomerResponseDto;
import com.example.connectingyou.entity.platform.Users;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;

public interface BillerService {
  Page<GetCustomerResponseDto> getAllCustomers(
      Long areaId, Users biller, int page, int size, String search);

  GetCustomerMetersResponseDto getCustomerMeters(
      @NotNull Long areaId, @NotNull Long customerId, Users biller);

  UploadMeterReadingPhotoResponseDto uploadMeterPhoto(
      @NotNull Long areaId,
      @NotNull Long customerId,
      @NotNull Long meterId,
      @Valid UploadMeterReadingPhotoRequestDto request,
      Users user);
}
