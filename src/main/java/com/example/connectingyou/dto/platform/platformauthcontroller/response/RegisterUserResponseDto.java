package com.example.connectingyou.dto.platform.platformauthcontroller.response;

import com.example.connectingyou.constant.platform.Role;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterUserResponseDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String emailId;
    private List<Role> roles;
    private LocalDate joinedDate;

}
