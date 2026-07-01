package com.example.connectingyou.service.platform.impl;

import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.dto.platform.cityheadcontroller.request.AddAreaRequestDto;
import com.example.connectingyou.dto.platform.cityheadcontroller.request.AssignTechnicianOrBillerToAreaRequestDto;
import com.example.connectingyou.dto.platform.cityheadcontroller.response.*;
import com.example.connectingyou.dto.platform.managementcontroller.response.GetEmployeeDetailsResponse;
import com.example.connectingyou.dto.platform.managementcontroller.response.GetEmployeeResponse;
import com.example.connectingyou.entity.platform.*;
import com.example.connectingyou.exception.AuthorizationException;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.InvalidRequestException;
import com.example.connectingyou.exception.NotFoundException;
import com.example.connectingyou.mappings.platform.CityHeadControllerMapping;
import com.example.connectingyou.mappings.platform.ManagementControllerMapping;
import com.example.connectingyou.repository.platform.AreaRepository;
import com.example.connectingyou.repository.platform.CityRepository;
import com.example.connectingyou.repository.platform.UsersRepository;
import com.example.connectingyou.service.platform.CityHeadService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional
public class CityHeadServiceImpl implements CityHeadService {

    private final CityRepository cityRepository;
    private final CityHeadControllerMapping cityHeadControllerMapping;
    private final AreaRepository areaRepository;
    private final UsersRepository usersRepository;
    private final ManagementControllerMapping managementControllerMapping;

    @Override
    public GetCityInfoResponseDto getCityDetails(Users user) {

        City city = cityRepository.findCityByCityHead(user)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.CITY_NOT_FOUND));

        if (!isCityHeadAuthorized(user, city)) {
            throw new AuthorizationException(ExceptionMessages.UNAUTHORIZED_USER);
        }

        return cityHeadControllerMapping.getCityInfoResponse(city, user);


    }

    @Override
    public AddAreaResponseDto addArea(Long cityId, AddAreaRequestDto request, Users user) {

        City city = findCityById(cityId);

        boolean isStateHead = city.getCityHead() != null
                && Objects.equals(city.getCityHead().getUserId(), user.getUserId());

        if (!isAdminOrManagement(user) && !isStateHead) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        if (areaRepository.existsByAreaNameAndCity(request.getAreaName(), city)) {
            throw new InvalidRequestException(ExceptionMessages.AREA_ALREADY_EXITS);
        }

        Area area = Area.builder()
                .areaName(request.getAreaName())
                .isActive(true)
                .city(city)
                .build();

        area = areaRepository.save(area);

        return cityHeadControllerMapping.addAreaResponse(area);

    }

    @Override
    public Page<GetAreaResponseDto> getAllAreas(Long cityId, Users user, int page, int size, String search) {

        PageRequest pageRequest = PageRequest.of(page, size);

        City city = findCityById(cityId);

        boolean isAdminOrManagement = user.getRoles().contains(Role.ADMIN) || user.getRoles().contains(Role.MANAGEMENT);

        if (!isAdminOrManagement && !city.getCityHead().getUserId().equals(user.getUserId())) {
            throw new InvalidRequestException(ExceptionMessages.NOT_ALLOWED);
        }

        Page<Area> areas;

        if (isAdminOrManagement) {

            if (search == null) {
                areas = areaRepository.findAll(pageRequest);
                return cityHeadControllerMapping.getAreaListResponseDto(areas);
            }
            areas = areaRepository.findAllByAreaNameContainingIgnoreCase(search.trim(), pageRequest);
            return cityHeadControllerMapping.getAreaListResponseDto(areas);
        }

        if (search == null) {
            areas = areaRepository.findAreasByCity(city, pageRequest);
            return cityHeadControllerMapping.getAreaListResponseDto(areas);
        }

        areas = areaRepository.findAllByCityAndAreaNameContainingIgnoreCase(city, search, pageRequest);

        return cityHeadControllerMapping.getAreaListResponseDto(areas);

    }

    @Override
    public GetAreaDetailsResponseDto getAreaDetails(Long cityId, Long areaId, Users user) {

        City city = findCityById(cityId);
        Area area = findAreaById(areaId);

        boolean isAdminOrManagement = isAdminOrManagement(user);

        boolean isStateHead = city.getCityHead() != null
                && Objects.equals(city.getCityHead().getUserId(), user.getUserId());

        if (!area.isActive()) {
            throw new InvalidRequestException(ExceptionMessages.GEOGRAPHY_INACTIVE);
        }

        if (!isAdminOrManagement && !isStateHead) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }
        return cityHeadControllerMapping.getAreaDetailsResponse(area, city);
    }

    @Override
    public Page<GetEmployeeResponse> getAllEmployees(Long cityId, Users user, int page, int size, String search) {

        City city = findCityById(cityId);

        PageRequest pageRequest = PageRequest.of(page, size);

        boolean isAdminOrManagement = isAdminOrManagement(user);

        boolean isCityHead = city.getCityHead() != null
                && Objects.equals(city.getCityHead().getUserId(), user.getUserId());

        if (!city.isActive()) {
            throw new InvalidRequestException(ExceptionMessages.GEOGRAPHY_INACTIVE);
        }

        if (!isAdminOrManagement && !isCityHead) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        Page<Users> employeesList;

        if (search != null) {
            employeesList = usersRepository.findAllEmployeesForCityHead(city.getCityId(), search, pageRequest);
            return managementControllerMapping.getAllEmployeesResponse(employeesList);
        }
        employeesList = usersRepository.findAllEmployeesForCityHead(city.getCityId(), pageRequest);
        return managementControllerMapping.getAllEmployeesResponse(employeesList);
    }

    @Override
    public AssignTechnicianOrBillerToAreaResponseDto assignTechnicianOrBiller(Long cityId, Long areaId, AssignTechnicianOrBillerToAreaRequestDto request, Users user) {

        City city = findCityById(cityId);
        Area area = findAreaById(areaId);

        if (!isAdminOrManagement(user) && !city.getCityHead().getUserId().equals(user.getUserId())) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        if (!area.getCity().getCityId().equals(city.getCityId())) {
            throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
        }

        Users technicianOrBiller = findUserById(request.getEmployeeId());

        if (technicianOrBiller.getRoles().stream().noneMatch(role -> role.equals(Role.TECHNICIAN) || role.equals(Role.BILLER))) {
            throw new InvalidRequestException(ExceptionMessages.INVALID_ROLE);
        }

/*        if (area.getTechnician().equals(technicianOrBiller) || area.getBiller().equals(technicianOrBiller)) {
            throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
        }*/

        if (technicianOrBiller.getRoles().contains(Role.BILLER)) {
            area.setBiller(technicianOrBiller);
            areaRepository.save(area);
            return cityHeadControllerMapping.assignTechnicianOrBillerToAreaResponse(technicianOrBiller, city, area);
        }

        area.setTechnician(technicianOrBiller);
        areaRepository.save(area);
        return cityHeadControllerMapping.assignTechnicianOrBillerToAreaResponse(technicianOrBiller, city, area);

    }

    private boolean isCityHeadAuthorized(Users users, City city) {
        return Objects.equals(city.getCityHead().getUserId(), users.getUserId());
    }

    private boolean isAdminOrManagement(Users users) {
        return users.getRoles().contains(Role.ADMIN) || users.getRoles().contains(Role.MANAGEMENT);
    }

    private City findCityById(Long cityId) {
        return cityRepository.findById(cityId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.CITY_NOT_FOUND));
    }

    private Area findAreaById(Long areaId) {
        return areaRepository.findById(areaId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.AREA_NOT_FOUND));
    }

    private Users findUserById(Long userId) {
        return usersRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));
    }


}
