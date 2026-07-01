package com.example.connectingyou.dto.tenant.tenantoperationscontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateBpoResponseDto {

    private Long bpoId;
    private String bpoName;
    private Long stateId;
    private String stateName;
    private String createdBy;

}
