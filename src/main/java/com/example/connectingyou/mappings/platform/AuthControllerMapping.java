package com.example.connectingyou.mappings.platform;

import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.dto.platform.platformauthcontroller.request.RegisterUserRequestDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.PlatformLoginResponseDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.RegisterCustomerResponseDto;
import com.example.connectingyou.dto.platform.platformauthcontroller.response.RegisterUserResponseDto;
import com.example.connectingyou.entity.platform.Area;
import com.example.connectingyou.entity.platform.Customer;
import com.example.connectingyou.entity.platform.Users;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class AuthControllerMapping {

    public PlatformLoginResponseDto loginResponse(String accessToken, String refreshToken){

        return PlatformLoginResponseDto.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public Users registerUserToEntity(RegisterUserRequestDto request, List<Role> roles){

        return Users.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(request.getPassword())
                .roles(roles)
                .joinedDate(LocalDate.now())
                .isActive(true)
                .build();
    }

    public RegisterUserResponseDto registerUserToDto(Users user){

        return RegisterUserResponseDto.builder()
                .id(user.getUserId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .emailId(user.getEmail())
                .roles(user.getRoles())
                .joinedDate(user.getJoinedDate())
                .build();
    }

    public RegisterCustomerResponseDto registerCustomerToDto(Users user, Customer customer, Area area){
        return RegisterCustomerResponseDto.builder()
                .userId(user.getUserId())
                .firstName(user.getFirstName())
                .lasName(user.getLastName())
                .email(user.getEmail())
                .address(customer.getAddress())
                .mobileNo(customer.getMobileNo())
                .roles(user.getRoles())
                .activeStatus(user.isActive())
                .areaId(area.getAreaId())
                .areaName(area.getAreaName())
                .build();
    }


}
