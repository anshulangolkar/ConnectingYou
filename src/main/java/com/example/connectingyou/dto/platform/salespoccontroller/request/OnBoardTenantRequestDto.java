package com.example.connectingyou.dto.platform.salespoccontroller.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OnBoardTenantRequestDto {

    @NotBlank(message = "Cannot be blank")
    private String tenantName;

    @NotBlank(message = "Cannot be blank")
    private String tenantAddress;

    @NotNull(message = "Cannot be blank")
    private Long billingCycle;

    @NotNull(message = "Cannot be blank")
    private Double platformFee;

}
