package com.example.connectingyou.dto.tenant.tenantoperationscontroller.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateBpoRequestDto {

    @NotBlank(message = "Cannot be blank")
    private String bpoName;

    @NotNull(message = "Cannot be blank")
    private Long stateId;

}
