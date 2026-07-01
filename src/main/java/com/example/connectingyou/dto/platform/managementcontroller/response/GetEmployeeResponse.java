package com.example.connectingyou.dto.platform.managementcontroller.response;

import com.example.connectingyou.constant.platform.Role;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetEmployeeResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private List<Role> roles;
    private boolean isActive;

}
