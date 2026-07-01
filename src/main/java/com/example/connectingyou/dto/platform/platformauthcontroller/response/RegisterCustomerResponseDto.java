package com.example.connectingyou.dto.platform.platformauthcontroller.response;

import com.example.connectingyou.constant.platform.Role;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterCustomerResponseDto {

    private Long userId;
    private String firstName;
    private String lasName;
    private String email;
    private String address;
    private String mobileNo;
    private List<Role> roles;
    private boolean activeStatus;
    private Long areaId;
    private String areaName;


}
