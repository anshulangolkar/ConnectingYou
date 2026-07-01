package com.example.connectingyou.service.platform.impl;

import com.example.connectingyou.constant.platform.InvitationStatus;
import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.dto.platform.managementcontroller.request.ChangeStateDetailsRequest;
import com.example.connectingyou.dto.platform.managementcontroller.response.*;
import com.example.connectingyou.dto.platform.managementcontroller.request.AddStateHeadRequestDto;
import com.example.connectingyou.dto.platform.managementcontroller.request.AddStateRequestDto;
import com.example.connectingyou.entity.platform.*;
import com.example.connectingyou.exception.*;
import com.example.connectingyou.mappings.platform.InvitationControllerMapping;
import com.example.connectingyou.mappings.platform.ManagementControllerMapping;
import com.example.connectingyou.repository.platform.*;
import com.example.connectingyou.service.platform.ManagementService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor
public class ManagementServiceImpl implements ManagementService {

  private final StateRepository stateRepository;
  private final ManagementControllerMapping managementControllerMapping;
  private final UsersRepository usersRepository;
  private final InvitationRepository invitationRepository;
  private final AreaRepository areaRepository;
  private final DistrictRepository districtRepository;
  private final CityRepository cityRepository;
  private final InvitationControllerMapping invitationControllerMapping;
  private final TenantRepository tenantRepository;

  @Override
  public AddStateResponseDto addState(AddStateRequestDto request, UserDetails userDetails) {

    if (stateRepository.existsByStateName(request.getStateName())) {
      throw new InvalidRequestException(ExceptionMessages.STATE_ALREADY_EXITS);
    }

    State state =
        stateRepository.save(
            State.builder()
                .stateName(request.getStateName())
                .stateHead(null)
                .districts(null)
                .build());

    return managementControllerMapping.addStateResponse(state);
  }

  @Override
  public AddStateHeadResponseDto addStateHead(
      Long id, AddStateHeadRequestDto request, UserDetails userDetails) {

    State state =
        stateRepository
            .findById(id)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.STATE_NOT_FOUND));

    if (state.getStateHead() != null) {
      throw new InvalidRequestException(ExceptionMessages.STATE_HEAD_EXISTS);
    }

    Users stateHead =
        usersRepository
            .findById(request.getStateHeadId())
            .orElseThrow(
                () -> new UserNotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));

    if (!stateHead.getRoles().contains(Role.STATE_HEAD)) {
      throw new InvalidRoleException(ExceptionMessages.INVALID_ROLE);
    }

    state.setStateHead(stateHead);
    stateRepository.save(state);

    return managementControllerMapping.addStateHeadResponse(state);
  }

  @Override
  public Page<GetStateResponseDto> getAllStates(
      UserDetails userDetails, int page, int size, String search) {

    PageRequest pageRequest = PageRequest.of(page, size);

    Page<State> states;

    if (search == null) {
      states = stateRepository.findAll(pageRequest);
      return managementControllerMapping.getAllStates(states);
    }

    states = stateRepository.findAllByStateNameContainingIgnoreCase(search, pageRequest);

    return managementControllerMapping.getAllStates(states);
  }

  @Override
  public Page<GetEmployeeResponse> getAllEmployees(int page, int size, String search) {

    PageRequest pageRequest = PageRequest.of(page, size);

    Page<Users> users;
    if (search == null) {
      users = usersRepository.findAllEmployeesForManagement(pageRequest);
      return managementControllerMapping.getAllEmployeesResponse(users);
    }

    users = usersRepository.findAllEmployeesForManagement(search, pageRequest);

    return managementControllerMapping.getAllEmployeesResponse(users);
  }

  @Override
  public GetEmployeeDetailsResponse getEmployeeDetails(Long id) {

    Users employee =
        usersRepository
            .findById(id)
            .orElseThrow(
                () -> new InvalidRequestException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));

    if (employee.getRoles().stream()
        .anyMatch(
            role ->
                role.equals(Role.ADMIN)
                    || role.equals(Role.MANAGEMENT)
                    || role.equals(Role.CUSTOMER))) {
      throw new InvalidRequestException(ExceptionMessages.UNAUTHORIZED_USER);
    }

    Area area = null;
    City city = null;
    District district = null;
    State state = null;

    if (employee.getRoles().contains(Role.TECHNICIAN)
        || employee.getRoles().contains(Role.BILLER)) {

      area = areaRepository.findAreaByBillerOrTechnician(employee, employee).orElse(null);

      if (area != null) {
        city = area.getCity();
        district = city.getDistrict();
        state = district.getState();
      }

    } else if (employee.getRoles().contains(Role.CITY_HEAD)) {

      city = cityRepository.findCityByCityHead(employee).orElse(null);

      if (city != null) {
        district = city.getDistrict();
        state = district.getState();
      }

    } else if (employee.getRoles().contains(Role.DISTRICT_HEAD)) {

      district = districtRepository.findDistrictByDistrictHead(employee).orElse(null);

      if (district != null) {
        state = district.getState();
      }

    } else if (employee.getRoles().contains(Role.STATE_HEAD)) {

      state = stateRepository.findStateByStateHead(employee).orElse(null);
    }

    return managementControllerMapping.getEmployeeDetailsResponse(
        employee, area, city, district, state);
  }

  @Override
  public Page<GetInvitationsResponse> getInvitations(int page, int size, String search) {

    PageRequest pageRequest = PageRequest.of(page, size);

    Page<Invitation> invitations;

    if (search == null) {
      invitations = invitationRepository.findAll(pageRequest);

      invitations.stream()
          .filter(
              invitation ->
                  invitation.getExpiresAt().isBefore(LocalDateTime.now())
                      && invitation.getInvitationStatus().equals(InvitationStatus.PENDING))
          .forEach(invitation -> invitation.setInvitationStatus(InvitationStatus.EXPIRED));

      invitationRepository.saveAll(invitations);

      return invitationControllerMapping.getInvitationsList(invitations);
    }

    invitations =
        invitationRepository.findInvitationByFullNameContainingIgnoreCase(search, pageRequest);

    return invitationControllerMapping.getInvitationsList(invitations);
  }

  @Override
  public GetStateDetailsResponseDto getStateDetails(Long id) {

    State state =
        stateRepository
            .findById(id)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.STATE_NOT_FOUND));

    return managementControllerMapping.getStateDetails(state);
  }

  @Override
  public ChangeStateDetailsResponseDto changeStateDetails(
      Long id, ChangeStateDetailsRequest request) {

    if (stateRepository.existsByStateName(request.getStateName())) {
      throw new InvalidRequestException(ExceptionMessages.STATE_ALREADY_EXITS);
    }

    State state =
        stateRepository
            .findById(id)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.STATE_NOT_FOUND));

    state.setStateName(request.getStateName());

    stateRepository.save(state);

    return managementControllerMapping.changeStateDetailsResponse(state);
  }

  @Override
  public Boolean deleteEmployee(Long id) {

    Users employee =
        usersRepository
            .findById(id)
            .orElseThrow(
                () -> new UserNotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));

    if (employee.getRoles().contains(Role.ADMIN)
        || employee.getRoles().contains(Role.MANAGEMENT)
        || employee.getRoles().contains(Role.CUSTOMER)) {
      throw new InvalidRequestException(ExceptionMessages.UNAUTHORIZED_USER);
    }

    stateRepository
        .findStateByStateHead(employee)
        .ifPresent(
            state -> {
              state.setStateHead(null);
              stateRepository.save(state);
            });

    districtRepository
        .findDistrictByDistrictHead(employee)
        .ifPresent(
            district -> {
              district.setDistrictHead(null);
              districtRepository.save(district);
            });

    cityRepository
        .findCityByCityHead(employee)
        .ifPresent(
            city -> {
              city.setCityHead(null);
              cityRepository.save(city);
            });

    areaRepository
        .findAreaByBiller(employee)
        .ifPresent(
            area -> {
              area.setBiller(null);
              areaRepository.save(area);
            });

    areaRepository
        .findAreaByTechnician(employee)
        .ifPresent(
            area -> {
              area.setTechnician(null);
              areaRepository.save(area);
            });

    employee.setActive(false);

    usersRepository.save(employee);

    return Boolean.TRUE;
  }

  @Override
  public Boolean deactivateState(Long stateId) {

    State state =
        stateRepository
            .findById(stateId)
            .orElseThrow(() -> new NotFoundException(ExceptionMessages.STATE_NOT_FOUND));

    if (!state.isActive()) {
      throw new InvalidRequestException(ExceptionMessages.ALREADY_DEACTIVATED);
    }

    state.setStateHead(null);
    state.setActive(false);

    if (state.getDistricts() != null) {

      state
          .getDistricts()
          .forEach(
              district -> {
                district.setDistrictHead(null);
                district.setActive(false);

                if (district.getCities() != null) {
                  district
                      .getCities()
                      .forEach(
                          city -> {
                            city.setCityHead(null);
                            city.setActive(false);

                            if (city.getAreas() != null) {
                              city.getAreas()
                                  .forEach(
                                      area -> {
                                        area.setBiller(null);
                                        area.setTechnician(null);
                                        area.setActive(false);
                                      });
                            }
                          });
                }
              });
    }
    return Boolean.TRUE;
  }
}
