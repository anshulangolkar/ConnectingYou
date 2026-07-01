package com.example.connectingyou.mappings.platform;

import com.example.connectingyou.dto.platform.managementcontroller.response.ChangeStateDetailsResponseDto;
import com.example.connectingyou.dto.platform.managementcontroller.response.GetEmployeeDetailsResponse;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.AddDistrictHeadResponseDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.AddDistrictResponseDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.GetDistrictDetailsResponseDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.GetDistrictResponseDto;
import com.example.connectingyou.entity.platform.City;
import com.example.connectingyou.entity.platform.District;
import com.example.connectingyou.entity.platform.State;
import com.example.connectingyou.entity.platform.Users;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class StateHeadControllerMapping {

    public AddDistrictResponseDto addDistrictResponse(District district){
        return AddDistrictResponseDto.builder()
                .districtId(district.getDistrictId())
                .districtName(district.getDistrictName())
                .stateId(district.getState().getStateId())
                .stateName(district.getState().getStateName())
                .build();
    }

    public GetDistrictResponseDto getDistrictResponse(District district){
        return GetDistrictResponseDto.builder()
                .districtId(district.getDistrictId())
                .districtName(district.getDistrictName())
                .build();
    }

    public Page<GetDistrictResponseDto> getAllDistrictResponse(Page<District> districts){
        return districts.map(this::getDistrictResponse);
    }

    public AddDistrictHeadResponseDto addDistrictHeadResponse(District district){
        return AddDistrictHeadResponseDto.builder()
                .districtId(district.getDistrictId())
                .districtName(district.getDistrictName())
                .districtHeadId(district.getDistrictHead().getUserId())
                .districtHeadName(district.getDistrictHead().getFirstName()+" "+district.getDistrictHead().getLastName())
                .build();
    }

    public GetDistrictDetailsResponseDto getDistrictDetailsResponse(District district){
        return GetDistrictDetailsResponseDto.builder()
                .id(district.getDistrictId())
                .name(district.getDistrictName())
                .status(district.isActive())
                .state(district.getState().getStateName())
                .districtHead(district.getDistrictHead().getFirstName()+" "+district.getDistrictHead().getLastName())
                .cities(district.getCities().stream().map(City::getCityName).toList())
                .build();
    }

    public GetEmployeeDetailsResponse getEmployeeDetailsResponse(Users employee, District district, State state){
        return GetEmployeeDetailsResponse.builder()
                .id(employee.getUserId())
                .fullName(employee.getFirstName()+" "+employee.getLastName())
                .email(employee.getEmail())
                .roles(employee.getRoles())
                .state(state.getStateName())
                .district(district.getDistrictName())
                .city(null)
                .area(null)
                .build();
    }

    public ChangeStateDetailsResponseDto changeDistrictDetailsResponse(District district){
        return ChangeStateDetailsResponseDto.builder()
                .id(district.getDistrictId())
                .name(district.getDistrictName())
                .isActive(district.isActive())
                .build();
    }


}
