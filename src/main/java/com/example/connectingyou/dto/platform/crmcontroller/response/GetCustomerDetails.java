package com.example.connectingyou.dto.platform.crmcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetCustomerDetails {

    private Long customerId;
    private String address;
    private String mobileNo;
    private Long areaId;
    private String areaName;

}
