package com.example.connectingyou.mappings.platform;

import com.example.connectingyou.dto.platform.cityheadcontroller.response.*;
import com.example.connectingyou.entity.platform.Area;
import com.example.connectingyou.entity.platform.City;
import com.example.connectingyou.entity.platform.Users;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class CityHeadControllerMapping {

    public GetCityInfoResponseDto getCityInfoResponse(City city, Users user) {
        return GetCityInfoResponseDto.builder()
                .cityId(city.getCityId())
                .cityName(city.getCityName())
                .activeStatus(city.isActive())
                .districtId(city.getDistrict().getDistrictId())
                .districtName(city.getDistrict().getDistrictName())
                .cityHeadId(user.getUserId())
                .cityHeadName(user.getFirstName() + " " + user.getLastName())
                .build();
    }

    public GetAreaResponseDto getAreaResponseDto(Area area) {
        return GetAreaResponseDto.builder()
                .areaId(area.getAreaId())
                .areaName(area.getAreaName())
                .activeStatus(area.isActive())
                .build();
    }

    public Page<GetAreaResponseDto> getAreaListResponseDto(Page<Area> areas) {
        return areas.map(this::getAreaResponseDto);
    }

    public AddAreaResponseDto addAreaResponse(Area area) {
        return AddAreaResponseDto.builder()
                .areaId(area.getAreaId())
                .areaName(area.getAreaName())
                .activeStatus(area.isActive())
                .cityId(area.getCity().getCityId())
                .cityName(area.getCity().getCityName())
                .build();
    }

    public GetAreaDetailsResponseDto getAreaDetailsResponse(Area area, City city) {
        return GetAreaDetailsResponseDto.builder()
                .areaId(area.getAreaId())
                .areName(area.getAreaName())
                .activeStatus(area.isActive())
                .cityId(city.getCityId())
                .cityName(city.getCityName())
                .billerId(area.getBiller() == null ? null : area.getBiller().getUserId())
                .billerName(area.getBiller() == null ? null : area.getBiller().getFirstName() + " " + area.getBiller().getLastName())
                .technicianId(area.getTechnician() == null ? null : area.getTechnician().getUserId())
                .technicianName(area.getTechnician() == null ? null : area.getTechnician().getFirstName() + " " + area.getTechnician().getLastName())
                .build();

    }

    public AssignTechnicianOrBillerToAreaResponseDto assignTechnicianOrBillerToAreaResponse(Users technicianOrBiller, City city, Area area) {
        return AssignTechnicianOrBillerToAreaResponseDto.builder()
                .employeeId(technicianOrBiller.getUserId())
                .employeeName(technicianOrBiller.getFirstName() + " " + technicianOrBiller.getLastName())
                .cityDetails(getCityDetails(city))
                .areaDetails(getAreaResponseDto(area))
                .build();
    }

    public CityDetailsResponseDto getCityDetails(City city) {
        return CityDetailsResponseDto.builder()
                .cityId(city.getCityId())
                .cityName(city.getCityName())
                .isActive(city.isActive())
                .build();
    }

}
