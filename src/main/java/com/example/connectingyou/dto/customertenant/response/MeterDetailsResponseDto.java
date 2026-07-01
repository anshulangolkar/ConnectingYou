package com.example.connectingyou.dto.customertenant.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MeterDetailsResponseDto {

  private Long meterId;
  private String meterName;
  private Float previousReading;
  private Float currentReading;
  private LocalDate readingUploadedOn;
}
