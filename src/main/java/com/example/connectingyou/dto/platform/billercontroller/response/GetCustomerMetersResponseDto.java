package com.example.connectingyou.dto.platform.billercontroller.response;

import com.example.connectingyou.dto.platform.crmcontroller.response.GetCustomerResponseDto;
import lombok.*;
import org.springframework.data.domain.Page;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetCustomerMetersResponseDto {

    private GetCustomerResponseDto customerDetails;
    private List<MeterDetailsDto> meterDetails;

}
