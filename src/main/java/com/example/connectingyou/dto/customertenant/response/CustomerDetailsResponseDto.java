package com.example.connectingyou.dto.customertenant.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerDetailsResponseDto {

  private Long customerId;
  private String customerName;
  private String email;
}
