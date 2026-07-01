package com.example.connectingyou.dto.platform.billercontroller.response;

import com.example.connectingyou.constant.tenant.MeterReadingStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UploadMeterReadingPhotoResponseDto {

  private Long meterReadingId;
  private Long billerId;
  private String billerName;
  private LocalDate uploadedOn;
  private MeterReadingStatus status;
  private MeterDetails meterDetails;
  private CustomerDetails customerDetails;

  @Getter
  @Setter
  @AllArgsConstructor
  @NoArgsConstructor
  @Builder
  public static class MeterDetails {

    private Long meterId;
    private String meterName;
  }

  @Getter
  @Setter
  @AllArgsConstructor
  @NoArgsConstructor
  @Builder
  public static class CustomerDetails {

    private Long tenantCustomerId;
    private String firstName;
    private String lastName;
    private String email;
  }
}
