package com.example.connectingyou.controller.platform;

import com.example.connectingyou.dto.platform.managementcontroller.request.ChangeStateDetailsRequest;
import com.example.connectingyou.dto.platform.managementcontroller.response.*;
import com.example.connectingyou.dto.platform.managementcontroller.request.AddStateHeadRequestDto;
import com.example.connectingyou.dto.platform.managementcontroller.request.AddStateRequestDto;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.platform.ManagementService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/platform/management/")
public class ManagementController {

  private final ManagementService managementService;

  @GetMapping("/employees")
  public ResponseEntity<ApplicationResponse<Page<GetEmployeeResponse>>> getAllEmployees(
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetEmployeeResponse> listEmployees = managementService.getAllEmployees(page, size, search);

    ApplicationResponse<Page<GetEmployeeResponse>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched all the employees", listEmployees);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/employees/{id}")
  public ResponseEntity<ApplicationResponse<GetEmployeeDetailsResponse>> getEmployeeDetails(
      @PathVariable Long id) {

    GetEmployeeDetailsResponse listEmployees = managementService.getEmployeeDetails(id);

    ApplicationResponse<GetEmployeeDetailsResponse> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Fetched employee details", listEmployees);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/invitations")
  public ResponseEntity<ApplicationResponse<Page<GetInvitationsResponse>>> getInvitations(
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetInvitationsResponse> invitationsList =
        managementService.getInvitations(page, size, search);

    ApplicationResponse<Page<GetInvitationsResponse>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched invitations list successfully", invitationsList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/state")
  public ResponseEntity<ApplicationResponse<AddStateResponseDto>> addState(
      @Valid @RequestBody AddStateRequestDto request,
      @AuthenticationPrincipal UserDetails userDetails) {

    AddStateResponseDto details = managementService.addState(request, userDetails);

    ApplicationResponse<AddStateResponseDto> response =
        new ApplicationResponse<>(HttpStatus.CREATED.value(), "State Added Successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @GetMapping("/state")
  public ResponseEntity<ApplicationResponse<Page<GetStateResponseDto>>> getAllStates(
      @AuthenticationPrincipal UserDetails userDetails,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetStateResponseDto> stateList =
        managementService.getAllStates(userDetails, page, size, search);

    ApplicationResponse<Page<GetStateResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched all the states successfully", stateList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/state/{id}")
  public ResponseEntity<ApplicationResponse<GetStateDetailsResponseDto>> getStateDetails(
      @PathVariable Long id) {

    GetStateDetailsResponseDto state = managementService.getStateDetails(id);

    ApplicationResponse<GetStateDetailsResponseDto> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Fetched the state details", state);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PatchMapping("/state/{id}")
  public ResponseEntity<ApplicationResponse<ChangeStateDetailsResponseDto>> changeStateDetails(
      @PathVariable Long id, @RequestBody ChangeStateDetailsRequest request) {

    ChangeStateDetailsResponseDto details = managementService.changeStateDetails(id, request);

    ApplicationResponse<ChangeStateDetailsResponseDto> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Details Changed successfully", details);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("/state/{id}/employees/assign")
  public ResponseEntity<ApplicationResponse<AddStateHeadResponseDto>> addStateHead(
      @NotNull @PathVariable Long id,
      @Valid @RequestBody AddStateHeadRequestDto request,
      @AuthenticationPrincipal UserDetails userDetails) {

    AddStateHeadResponseDto details = managementService.addStateHead(id, request, userDetails);

    ApplicationResponse<AddStateHeadResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "State Head Assigned Successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @DeleteMapping("/employees/{id}")
  public ResponseEntity<ApplicationResponse<Boolean>> deleteEmployee(
      @NotNull @PathVariable Long id) {

    Boolean status = managementService.deleteEmployee(id);

    ApplicationResponse<Boolean> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Deleted employee successfully", status);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @DeleteMapping("/states/{stateId}")
  public ResponseEntity<ApplicationResponse<Boolean>> deactivateState(
      @NotNull @PathVariable Long stateId) {

    Boolean status = managementService.deactivateState(stateId);

    ApplicationResponse<Boolean> response =
        new ApplicationResponse<>(HttpStatus.OK.value(), "Deactivated state successfully", status);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }
}
