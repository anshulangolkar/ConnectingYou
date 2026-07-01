package com.example.connectingyou.mappings.platform;

import com.example.connectingyou.dto.platform.districtheadcontroller.response.*;
import com.example.connectingyou.entity.platform.Area;
import com.example.connectingyou.entity.platform.City;
import com.example.connectingyou.entity.platform.District;
import com.example.connectingyou.entity.platform.Users;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class DistrictHeadControllerMapping {

    public AddCityResponseDto addCityResponse(City city){
        return AddCityResponseDto.builder()
                .cityId(city.getCityId())
                .cityName(city.getCityName())
                .districtId(city.getDistrict().getDistrictId())
                .districtName(city.getDistrict().getDistrictName())
                .build();
    }

    public GetCityResponseDto getCityResponse(City city){
        return GetCityResponseDto.builder()
                .cityId(city.getCityId())
                .cityName(city.getCityName())
                .build();
    }

    public Page<GetCityResponseDto> getAllCities(Page<City> cities){
        return cities.map(this::getCityResponse);
    }

    public AddCityHeadResponseDto addCityHeadResponse(City city){
        return AddCityHeadResponseDto.builder()
                .cityId(city.getCityId())
                .cityName(city.getCityName())
                .cityHeadId(city.getCityHead().getUserId())
                .cityHeadName(city.getCityHead().getFirstName()+" "+city.getCityHead().getLastName())
                .build();
    }


    public GetCityDetailsResponseDto getCityDetailsResponse(City city){
        return GetCityDetailsResponseDto.builder()
                .cityId(city.getCityId())
                .cityName(city.getCityName())
                .cityHeadId(city.getCityHead().getUserId())
                .cityHeadName(city.getCityHead().getFirstName()+" "+city.getCityHead().getLastName())
                .areas(city.getAreas().stream().map(Area::getAreaName).toList())
                .build();
    }

    public GetEmployeeDetailsResponseDto getEmployeeDetailsResponse(Users user){
        return GetEmployeeDetailsResponseDto.builder()
                .employeeId(user.getUserId())
                .employeeName(user.getFirstName()+" "+user.getLastName())
                .email(user.getEmail())
                .roles(user.getRoles())
                .build();
    }

    public Page<GetEmployeeDetailsResponseDto> getEmployeeDetailsListResponse(Page<Users> users){
        return users.map(this::getEmployeeDetailsResponse);
    }

    public GetDistrictDetailsResponseDto getDistrictDetailsResponse(District district){
        return GetDistrictDetailsResponseDto.builder()
                .districtId(district.getDistrictId())
                .districtName(district.getDistrictName())
                .activeStatus(district.isActive())
                .stateId(district.getState().getStateId())
                .stateName(district.getState().getStateName())
                .districtHeadId(district.getDistrictHead().getUserId())
                .districtHeadName(district.getDistrictHead().getFirstName()+" "+district.getDistrictHead().getLastName())
                .build();
    }

    public ChangeCityDetailsResponseDto changeCityDetailsResponse(City city){
        return ChangeCityDetailsResponseDto.builder()
                .cityId(city.getCityId())
                .cityName(city.getCityName())
                .build();
    }


}
