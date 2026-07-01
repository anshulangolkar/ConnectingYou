package com.example.connectingyou.service.platform;

import com.example.connectingyou.dto.platform.salespoccontroller.request.InviteTenantPocRequestDto;
import com.example.connectingyou.dto.platform.salespoccontroller.request.OnBoardTenantRequestDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.GetTenantDetailsResponseDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.GetTenantResponseDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.InviteTenantPocResponseDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.OnBoardTenantResponseDto;
import com.example.connectingyou.entity.platform.Users;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;

import java.sql.SQLException;

public interface SalesPocService {
  OnBoardTenantResponseDto onBoardTenant(@Valid OnBoardTenantRequestDto request, Users user);

  Page<GetTenantResponseDto> getAllTenants(Users user, int page, int size, String search);

  GetTenantDetailsResponseDto getTenantDetails(Long tenantId, Users user);

  InviteTenantPocResponseDto inviteTenantPoc(
      @NotNull Long tenantId, @Valid InviteTenantPocRequestDto request, Users user)
      throws SQLException;
}
