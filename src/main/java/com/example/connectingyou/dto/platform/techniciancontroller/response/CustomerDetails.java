package com.example.connectingyou.dto.platform.techniciancontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerDetails {

    private Long customerId;
    private String customerName;
    private String customerAddress;
    private String mobileNo;

}
