package com.example.connectingyou.service.platform.impl;

import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.dto.platform.districtheadcontroller.request.AddCityHeadRequestDto;
import com.example.connectingyou.dto.platform.districtheadcontroller.request.AddCityRequestDto;
import com.example.connectingyou.dto.platform.districtheadcontroller.request.ChangeCityDetailsRequestDto;
import com.example.connectingyou.dto.platform.districtheadcontroller.response.*;
import com.example.connectingyou.entity.platform.*;
import com.example.connectingyou.exception.*;
import com.example.connectingyou.mappings.platform.DistrictHeadControllerMapping;
import com.example.connectingyou.repository.platform.CityRepository;
import com.example.connectingyou.repository.platform.DistrictRepository;
import com.example.connectingyou.repository.platform.UsersRepository;
import com.example.connectingyou.service.platform.DistrictHeadService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
@RequiredArgsConstructor
public class DistrictHeadServiceImpl implements DistrictHeadService {

    private final CityRepository cityRepository;
    private final DistrictRepository districtRepository;
    private final DistrictHeadControllerMapping districtHeadControllerMapping;
    private final UsersRepository usersRepository;

    @Override
    public AddCityResponseDto addCity(Long districtId, AddCityRequestDto request, Users user) {

        District district = districtRepository.findById(districtId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.DISTRICT_NOT_FOUND));

        if (!isAuthorized(user, district)) {
            throw new AuthorizationException(ExceptionMessages.UNAUTHORIZED_USER);
        }

        return districtHeadControllerMapping.addCityResponse(cityRepository.save(
                City.builder()
                        .cityName(request.getCityName())
                        .district(district)
                        .cityHead(null)
                        .build()
        ));
    }

    @Override
    public Page<GetCityResponseDto> getAllCities(Long districtId, Users user, int page, int size, String search) {

        PageRequest pageRequest = PageRequest.of(page, size);

        District district = districtRepository.findById(districtId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.DISTRICT_NOT_FOUND));

        boolean isAdminOrManagement = user.getRoles().contains(Role.ADMIN) || user.getRoles().contains(Role.MANAGEMENT);

        if (!isAdminOrManagement && !district.getDistrictHead().getUserId().equals(user.getUserId())) {
            throw new InvalidRequestException(ExceptionMessages.NOT_ALLOWED);
        }

        Page<City> cities;

        if (isAdminOrManagement) {

            if (search == null) {
                cities = cityRepository.findAll(pageRequest);
                return districtHeadControllerMapping.getAllCities(cities);
            }
            cities = cityRepository.findAllByCityNameContainingIgnoreCase(search.trim(), pageRequest);
            return districtHeadControllerMapping.getAllCities(cities);
        }

        if (search == null) {
            cities = cityRepository.findCitiesByDistrict(district, pageRequest);
            return districtHeadControllerMapping.getAllCities(cities);
        }

        cities = cityRepository.findAllByDistrictAndCityNameContainingIgnoreCase(district, search, pageRequest);

        return districtHeadControllerMapping.getAllCities(cities);
    }

    @Override
    public AddCityHeadResponseDto addCityHead(Long districtId, Long cityId, AddCityHeadRequestDto request, UserDetails userDetails) {

        District district = findDistrictById(districtId);

        City city = findCityById(cityId);

        if (!Objects.equals(city.getDistrict().getDistrictId(), district.getDistrictId())) {
            throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
        }

        if (city.getCityHead() != null) {
            throw new InvalidRequestException(ExceptionMessages.CITY_HEAD_EXISTS);
        }

        Users cityHead = findUserById(request.getCityHeadId());

        if (cityHead.getRoles().stream().noneMatch(role -> role.toString().equals(Role.CITY_HEAD.toString()))) {
            throw new InvalidRequestException(ExceptionMessages.ROLE_NOT_MATCHED);
        }

        city.setCityHead(cityHead);

        return districtHeadControllerMapping.addCityHeadResponse(cityRepository.save(city));
    }

    @Override
    public GetCityDetailsResponseDto getCityDetails(Long districtId, Long cityId, Users user) {

        District district = findDistrictById(districtId);

        City city = findCityById(cityId);

        if (!Objects.equals(city.getDistrict().getDistrictId(), district.getDistrictId())) {
            throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
        }

        return districtHeadControllerMapping.getCityDetailsResponse(city);
    }

    @Override
    public Page<GetEmployeeDetailsResponseDto> getEmployeeDetails(Long districtId, Users user, int page, int size, String search) {

        District district = findDistrictById(districtId);

        PageRequest pageRequest = PageRequest.of(page, size);

        if (!user.getRoles().contains(Role.ADMIN) && !user.getRoles().contains(Role.MANAGEMENT) && !Objects.equals(user.getUserId(), district.getDistrictHead().getUserId())) {
            throw new InvalidRequestException(ExceptionMessages.NOT_ALLOWED);
        }

        if (search != null) {
            Page<Users> employeesList = usersRepository.findAllEmployeesForDistrictHead(district, search, pageRequest);

            return districtHeadControllerMapping.getEmployeeDetailsListResponse(employeesList);
        }

        Page<Users> employeesList = usersRepository.findAllEmployeesForDistrictHead(district, pageRequest);

        return districtHeadControllerMapping.getEmployeeDetailsListResponse(employeesList);
    }

    @Override
    public GetDistrictDetailsResponseDto getDistrictDetails(Long districtId, Users user) {

        District district = findDistrictById(districtId);

        boolean isAdmin = user.getRoles().contains(Role.ADMIN);
        boolean isManagement = user.getRoles().contains(Role.MANAGEMENT);

        boolean isDistrictHead = district.getDistrictHead() != null
                && Objects.equals(district.getDistrictHead().getUserId(), user.getUserId());

        if (!isAdmin && !isManagement && !isDistrictHead) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        if (!district.isActive()) {
            throw new InvalidRequestException(ExceptionMessages.GEOGRAPHY_INACTIVE);
        }

        return districtHeadControllerMapping.getDistrictDetailsResponse(district);
    }

    @Override
    public ChangeCityDetailsResponseDto changeCityDetails(Long districtId, Long cityId, ChangeCityDetailsRequestDto request, Users user) {

        District district = findDistrictById(districtId);
        City city = findCityById(cityId);

        boolean idDistrictHead = district.getDistrictHead() != null &&
                Objects.equals(district.getDistrictHead().getUserId(), user.getUserId());

        if (!isAdminOrManagement(user) && !idDistrictHead) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        if (!Objects.equals(city.getDistrict().getDistrictId(), district.getDistrictId())) {
            throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
        }

        if (cityRepository.existsByCityName(request.getCityName())
                && !city.getCityName().equalsIgnoreCase(request.getCityName())) {
            throw new InvalidRequestException(ExceptionMessages.DISTRICT_ALREADY_EXISTS);
        }

        city.setCityName(request.getCityName());

        city = cityRepository.save(city);

        return districtHeadControllerMapping.changeCityDetailsResponse(city);
    }

    private boolean isAdminOrManagement(Users user){
        return user.getRoles().contains(Role.ADMIN) || user.getRoles().contains(Role.MANAGEMENT);
    }


    private boolean isAuthorized(Users user, District district) {
        return user.getRoles().contains(Role.ADMIN) || user.getRoles().contains(Role.MANAGEMENT) &&
                Objects.equals(user.getUserId(), district.getDistrictHead().getUserId());
    }


    private City findCityById(Long cityId) {
        return cityRepository.findById(cityId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.CITY_NOT_FOUND));

    }

    private District findDistrictById(Long districtId) {
        return districtRepository.findById(districtId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.DISTRICT_NOT_FOUND));

    }

    private Users findUserById(Long userId) {
        return usersRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));
    }
}
