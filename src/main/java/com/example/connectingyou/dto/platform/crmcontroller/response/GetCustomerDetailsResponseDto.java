package com.example.connectingyou.dto.platform.crmcontroller.response;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.data.domain.Page;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetCustomerDetailsResponseDto {

    private String firstName;
    private String lastName;
    private String email;
    private Page<GetCustomerDetails> customerDetails;



}
