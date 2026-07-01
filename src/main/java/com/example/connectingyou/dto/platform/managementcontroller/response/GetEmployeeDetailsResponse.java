package com.example.connectingyou.dto.platform.managementcontroller.response;

import com.example.connectingyou.constant.platform.Role;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetEmployeeDetailsResponse {

    private Long id;
    private String fullName;
    private String email;
    private List<Role> roles;
    private String state;
    private String district;
    private String city;
    private String area;

}
