package com.example.connectingyou.service.platform.impl;

import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.dto.platform.managementcontroller.response.*;
import com.example.connectingyou.dto.platform.stateheadcontroller.request.AddDistrictHeadRequestDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.request.AddDistrictRequestDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.request.ChangeDistrictDetailsRequestDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.AddDistrictHeadResponseDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.AddDistrictResponseDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.GetDistrictDetailsResponseDto;
import com.example.connectingyou.dto.platform.stateheadcontroller.response.GetDistrictResponseDto;
import com.example.connectingyou.entity.platform.*;
import com.example.connectingyou.exception.*;
import com.example.connectingyou.mappings.platform.StateHeadControllerMapping;
import com.example.connectingyou.mappings.platform.ManagementControllerMapping;
import com.example.connectingyou.repository.platform.*;
import com.example.connectingyou.service.platform.StateHeadService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@Transactional
@RequiredArgsConstructor
public class StateHeadServiceImpl
        implements StateHeadService {

    private final DistrictRepository districtRepository;
    private final StateHeadControllerMapping stateHeadControllerMapping;
    private final StateRepository stateRepository;
    private final UsersRepository usersRepository;
    private final ManagementControllerMapping managementControllerMapping;
    private final CityRepository cityRepository;
    private final AreaRepository areaRepository;

    @Override
    public AddDistrictResponseDto addDistrict(
            Long stateId,
            AddDistrictRequestDto request,
            Users user) {

        State state = findStateById(stateId);


        boolean isStateHead = state.getStateHead() != null
                && Objects.equals(state.getStateHead()
                .getUserId(), user.getUserId());

        if (!isAdminOrManagement(user) && !isStateHead) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        if (districtRepository.existsByDistrictNameAndState(request.getDistrictName(), state)) {
            throw new InvalidRequestException(ExceptionMessages.DISTRICT_ALREADY_EXISTS);
        }

        District district = District.builder()
                .districtName(request.getDistrictName())
                .state(state)
                .districtHead(null)
                .isActive(true)
                .build();

        district = districtRepository.save(district);

        return stateHeadControllerMapping.addDistrictResponse(district);
    }

    @Override
    public Page<GetDistrictResponseDto> getAllDistricts(
            Long id,
            UserDetails userDetails,
            int page,
            int size,
            String search) {

        PageRequest pageRequest = PageRequest.of(page, size);

        Users user = findUserByEmail(userDetails.getUsername());

        boolean isAdminOrManagement = isAdminOrManagement(user);
        boolean isStateHead = user.getRoles()
                .contains(Role.STATE_HEAD);

        Page<District> districts;

        if (isAdminOrManagement) {

            if (search == null || search.trim()
                    .isEmpty()) {
                districts = districtRepository.findAll(pageRequest);
            } else {
                districts = districtRepository.findAllByDistrictNameContainingIgnoreCase(
                        search.trim(), pageRequest);
            }
            return stateHeadControllerMapping.getAllDistrictResponse(districts);
        }

        if (isStateHead) {

            State state = stateRepository.findStateByStateHead(user)
                    .orElseThrow(
                            () -> new InvalidRequestException(ExceptionMessages.INVALID_REQUEST));

            if (state.getStateHead() == null ||
                    !Objects.equals(state.getStateHead()
                            .getUserId(), user.getUserId())) {
                throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
            }

            if (search == null || search.trim()
                    .isEmpty()) {
                districts = districtRepository.findAllByState(state, pageRequest);
            } else {
                districts = districtRepository
                        .findAllByStateAndDistrictNameContainingIgnoreCase(state, search.trim(),
                                pageRequest);
            }
            return stateHeadControllerMapping.getAllDistrictResponse(districts);
        }
        throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
    }

    @Override
    public AddDistrictHeadResponseDto addDistrictHead(
            Long stateId,
            Long districtId,
            AddDistrictHeadRequestDto request,
            Users user) {

        State state = findStateById(stateId);

        District district = findDistrictById(districtId);

        boolean isAdminOrManagement = isAdminOrManagement(user);

        boolean isStateHead = state.getStateHead() != null
                && Objects.equals(state.getStateHead()
                .getUserId(), user.getUserId());

        if (!isAdminOrManagement && !isStateHead) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        if (!state.isActive()) {
            throw new InvalidRequestException(ExceptionMessages.GEOGRAPHY_INACTIVE);
        }

        if (!Objects.equals(district.getState()
                .getStateId(), state.getStateId())) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        if (district.getDistrictHead() != null) {
            throw new InvalidRequestException(ExceptionMessages.DISTRICT_HEAD_EXISTS);
        }

        Users districtHead = findUserById(request.getDistrictHeadId());

        if (!districtHead.getRoles()
                .contains(Role.DISTRICT_HEAD)) {
            throw new InvalidRequestException(ExceptionMessages.ROLE_NOT_MATCHED);
        }

        if (!districtHead.isActive()) {
            throw new InvalidRequestException(ExceptionMessages.USER_INACTIVE);
        }

        district.setDistrictHead(districtHead);

        district = districtRepository.save(district);

        return stateHeadControllerMapping.addDistrictHeadResponse(district);
    }

    @Override
    public Page<GetStateResponseDto> getAllStates(
            Users user,
            int page,
            int size,
            String search) {

        PageRequest pageRequest = PageRequest.of(page, size);

        boolean isAdminOrManagement = isAdminOrManagement(user);
        boolean isStateHead = user.getRoles()
                .contains(Role.STATE_HEAD);

        Page<State> states;

        if (isAdminOrManagement) {

            if (search == null || search.trim()
                    .isEmpty()) {
                states = stateRepository.findAll(pageRequest);
            } else {
                states = stateRepository.findAllByStateNameContainingIgnoreCase(search.trim(),
                        pageRequest);
            }

            return managementControllerMapping.getAllStates(states);
        }

        if (isStateHead) {

            if (search == null || search.trim()
                    .isEmpty()) {
                states = stateRepository.findStateByStateHead(user, pageRequest);
            } else {
                states = stateRepository
                        .findStateByStateHeadAndStateNameContainingIgnoreCase(user, search.trim(),
                                pageRequest);
            }

            return managementControllerMapping.getAllStates(states);
        }
        throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
    }

    @Override
    public GetStateDetailsResponseDto getStateDetails(
            Long id,
            UserDetails userDetails) {

        Users user = findUserByEmail(userDetails.getUsername());

        State state = findStateById(id);

        boolean isAdminOrManagement = isAdminOrManagement(user);

        boolean isStateHead = state.getStateHead() != null
                && Objects.equals(state.getStateHead()
                .getUserId(), user.getUserId());

        if (!state.isActive()) {
            throw new InvalidRequestException(ExceptionMessages.GEOGRAPHY_INACTIVE);
        }

        if (!isAdminOrManagement && !isStateHead) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        return managementControllerMapping.getStateDetails(state);
    }

    @Override
    public GetDistrictDetailsResponseDto getDistrictDetails(
            Long stateId,
            Long districtId,
            Users user) {

        State state = findStateById(stateId);
        District district = findDistrictById(districtId);

        boolean isAdmin = user.getRoles()
                .contains(Role.ADMIN);
        boolean isManagement = user.getRoles()
                .contains(Role.MANAGEMENT);

        boolean isStateHead = state.getStateHead() != null
                && Objects.equals(state.getStateHead()
                .getUserId(), user.getUserId());

        if (!Objects.equals(district.getState()
                .getStateId(), state.getStateId())) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        if (!isAdmin && !isManagement && !isStateHead) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        if (!state.isActive()) {
            throw new InvalidRequestException(ExceptionMessages.GEOGRAPHY_INACTIVE);
        }

        return stateHeadControllerMapping.getDistrictDetailsResponse(district);
    }

    @Override
    public Page<GetEmployeeResponse> getAllEmployees(
            Long id,
            Users user,
            int page,
            int size,
            String search) {

        State state = findStateById(id);

        if (!isAdminOrManagement(user) && !Objects.equals(user.getUserId(), state.getStateHead()
                .getUserId())) {
            throw new InvalidRequestException(ExceptionMessages.NOT_ALLOWED);
        }

        PageRequest pageRequest = PageRequest.of(page, size);

        Page<Users> districtHeads;

        districtHeads = usersRepository.findAllEmployeesOfStateHead(id, pageRequest);

        return managementControllerMapping.getAllEmployeesResponse(districtHeads);
    }


    @Override
    public GetEmployeeDetailsResponse getEmployeeDetails(
            Long stateId,
            Long employeeId,
            Users user) {

        State requestedState = findStateById(stateId);

        Users employee = findUserById(employeeId);

        Area area = null;
        City city = null;
        District district = null;
        State employeeState = null;

        if (employee.getRoles()
                .contains(Role.TECHNICIAN) || employee.getRoles()
                .contains(Role.BILLER)) {

            area = areaRepository.findAreaByBillerOrTechnician(employee, employee)
                    .orElse(null);

            if (area != null) {
                city = area.getCity();
                district = city.getDistrict();
                employeeState = district.getState();
            }

        } else if (employee.getRoles()
                .contains(Role.CITY_HEAD)) {

            city = cityRepository.findCityByCityHead(employee)
                    .orElse(null);

            if (city != null) {
                district = city.getDistrict();
                employeeState = district.getState();
            }

        } else if (employee.getRoles()
                .contains(Role.DISTRICT_HEAD)) {

            district = districtRepository.findDistrictByDistrictHead(employee)
                    .orElse(null);

            if (district != null) {
                employeeState = district.getState();
            }

        } else if (employee.getRoles()
                .contains(Role.STATE_HEAD)) {

            employeeState = stateRepository.findStateByStateHead(employee)
                    .orElse(null);
        }

        boolean isAdminOrManagement = isAdminOrManagement(user);

        boolean isStateHead = requestedState.getStateHead() != null &&
                Objects.equals(requestedState.getStateHead()
                        .getUserId(), user.getUserId());

        if (!isAdminOrManagement && !isStateHead) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        if (employeeState == null || !Objects.equals(employeeState.getStateId(), stateId)) {
            throw new InvalidRequestException(ExceptionMessages.NOT_ALLOWED);
        }

        return managementControllerMapping.getEmployeeDetailsResponse(employee, area, city,
                district, employeeState);

    }

    @Override
    public Page<GetEmployeeResponse> getAllDistrictHeads(
            Long id,
            Users user,
            int page,
            int size,
            String search) {

        State state = findStateById(id);

        if (!isAdminOrManagement(user) && !Objects.equals(user.getUserId(), state.getStateHead()
                .getUserId())) {
            throw new InvalidRequestException(ExceptionMessages.NOT_ALLOWED);
        }

        PageRequest pageRequest = PageRequest.of(page, size);

        Page<Users> districtHeads;

        districtHeads = usersRepository.findAllDistrictHeads(id, pageRequest);

        return managementControllerMapping.getAllEmployeesResponse(districtHeads);
    }

    @Override
    public ChangeStateDetailsResponseDto changeDistrictDetails(
            Long stateId,
            Long districtId,
            ChangeDistrictDetailsRequestDto request,
            Users user) {

        State state = findStateById(stateId);

        District district = findDistrictById(districtId);

        boolean isStateHead = state.getStateHead() != null &&
                Objects.equals(state.getStateHead()
                        .getUserId(), user.getUserId());

        if (!isAdminOrManagement(user) && !isStateHead) {
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        if (!Objects.equals(district.getState()
                .getStateId(), state.getStateId())) {
            throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
        }

        if (districtRepository.existsByDistrictName(request.getDistrictName())
                && !district.getDistrictName()
                .equalsIgnoreCase(request.getDistrictName())) {
            throw new InvalidRequestException(ExceptionMessages.DISTRICT_ALREADY_EXISTS);
        }

        district.setDistrictName(request.getDistrictName());

        district = districtRepository.save(district);

        return stateHeadControllerMapping.changeDistrictDetailsResponse(district);
    }

    private District findDistrictById(Long districtId) {
        return districtRepository.findById(districtId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.DISTRICT_NOT_FOUND));
    }

    private Users findUserById(Long districtHeadId) {
        return usersRepository.findById(districtHeadId)
                .orElseThrow(() -> new UserNotFoundException(
                        ExceptionMessages.USER_NOT_FOUND_EXCEPTION));
    }

    private Users findUserByEmail(String email) {
        return usersRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(
                        ExceptionMessages.USER_NOT_FOUND_EXCEPTION));
    }

    private State findStateById(Long stateId) {
        return stateRepository.findById(stateId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.STATE_NOT_FOUND));
    }

    private boolean isAdminOrManagement(Users user) {
        return user.getRoles()
                .contains(Role.ADMIN) || user.getRoles()
                .contains(Role.MANAGEMENT);
    }


}
