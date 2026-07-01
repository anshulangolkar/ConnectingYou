package com.example.connectingyou.dto.tenant.tenantauthcontroller.response;

import com.example.connectingyou.constant.tenant.TenantRoles;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterTenantUserResponseDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String emailId;
    private List<TenantRoles> roles;
    private LocalDate joinedDate;

}
