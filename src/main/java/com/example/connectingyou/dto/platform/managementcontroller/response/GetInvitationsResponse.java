package com.example.connectingyou.dto.platform.managementcontroller.response;

import com.example.connectingyou.constant.platform.InvitationStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetInvitationsResponse {

    private Long id;
    private String name;
    private String email;
    private LocalDateTime createdAt;
    private InvitationStatus status;

}
