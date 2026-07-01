package com.example.connectingyou.dto.platform.invitationcontroller.response;

import com.example.connectingyou.constant.platform.InvitationStatus;
import com.example.connectingyou.constant.platform.Role;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OnBoardEmployeeResponseDto {

    private Long id;
    private String name;
    private String email;
    private List<Role> roles;
    private LocalDateTime invitedAt;
    private LocalDateTime expiresAt;
    private InvitationStatus status;
    private String invitedBy;

}
