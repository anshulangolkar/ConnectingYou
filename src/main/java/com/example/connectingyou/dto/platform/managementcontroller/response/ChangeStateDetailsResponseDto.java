package com.example.connectingyou.dto.platform.managementcontroller.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChangeStateDetailsResponseDto {

    private Long id;
    private String name;
    private boolean isActive;

}
