package com.example.connectingyou.dto.platform.managementcontroller.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetStateDetailsResponseDto {

    private Long id;
    private String name;
    private String stateHead;
    private List<String> districts;

}
