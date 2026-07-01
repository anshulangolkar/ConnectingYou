package com.example.connectingyou.dto.platform.districtheadcontroller.response;


import com.example.connectingyou.constant.platform.Role;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetEmployeeDetailsResponseDto {

    private Long employeeId;
    private String employeeName;
    private String email;
    private List<Role> roles;

}
