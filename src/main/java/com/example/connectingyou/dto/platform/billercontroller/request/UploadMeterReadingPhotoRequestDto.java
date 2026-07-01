package com.example.connectingyou.dto.platform.billercontroller.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UploadMeterReadingPhotoRequestDto {

  @NotNull(message = "Should not be blank")
  private Long tenantId;

  @NotBlank(message = "Should not be blank")
  private String photoUrl;

  @NotNull(message = "Should not be blank")
  private Float unitsConsumed;
}
