package com.example.connectingyou.mappings.platform;

import com.example.connectingyou.dto.platform.cityheadcontroller.response.AssignTechnicianOrBillerToAreaResponseDto;
import com.example.connectingyou.dto.platform.invitationcontroller.response.OnBoardEmployeeResponseDto;
import com.example.connectingyou.dto.platform.managementcontroller.response.*;
import com.example.connectingyou.entity.platform.*;
import jakarta.annotation.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class ManagementControllerMapping {

    public AddStateResponseDto addStateResponse(State state) {

        return AddStateResponseDto.builder()
                .stateId(state.getStateId())
                .stateName(state.getStateName())
                .stateHead(String.valueOf(state.getStateHead()))
                .districts(state.getDistricts()).
                build();
    }

    public AddStateHeadResponseDto addStateHeadResponse(State state) {

        return AddStateHeadResponseDto.builder()
                .stateId(state.getStateId())
                .stateName(state.getStateName())
                .stateHeadId(state.getStateHead().getUserId())
                .stateHeadName(state.getStateHead().getFirstName() + " " + state.getStateHead().getLastName())
                .build();

    }

    public GetStateResponseDto getState(State state) {
        return GetStateResponseDto.builder()
                .stateId(state.getStateId())
                .stateName(state.getStateName())
                .build();
    }

    public Page<GetStateResponseDto> getAllStates(Page<State> stateList) {
        return stateList.map(this::getState);
    }


    public GetEmployeeResponse getEmployeeResponse(Users user) {

        return GetEmployeeResponse.builder()
                .id(user.getUserId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .roles(user.getRoles())
                .isActive(user.isActive())
                .build();
    }

    public Page<GetEmployeeResponse> getAllEmployeesResponse(Page<Users> users) {
        return users.map(this::getEmployeeResponse);
    }

    @Nullable
    public GetEmployeeDetailsResponse getEmployeeDetailsResponse(Users employee, Area area, City city, District district, State state) {

        GetEmployeeDetailsResponse response = new GetEmployeeDetailsResponse();

        response.setId(employee.getUserId());
        response.setFullName(employee.getFirstName() + " " + employee.getLastName());
        response.setEmail(employee.getEmail());
        response.setRoles(employee.getRoles());
        response.setState(state == null ? null : state.getStateName());
        response.setDistrict(district == null ? null : district.getDistrictName());
        response.setCity(city == null ? null : city.getCityName());
        response.setArea(area == null ? null : area.getAreaName());

        return response;
    }


    public GetStateDetailsResponseDto getStateDetails(State state) {
        return GetStateDetailsResponseDto.builder()
                .id(state.getStateId())
                .name(state.getStateName())
                .stateHead(state.getStateHead().getFirstName() + " " + state.getStateHead().getLastName())
                .districts(state.getDistricts().stream().map(District::getDistrictName).toList())
                .build();
    }

    public ChangeStateDetailsResponseDto changeStateDetailsResponse(State state) {
        return ChangeStateDetailsResponseDto.builder()
                .id(state.getStateId())
                .name(state.getStateName())
                .isActive(state.isActive())
                .build();
    }

}
