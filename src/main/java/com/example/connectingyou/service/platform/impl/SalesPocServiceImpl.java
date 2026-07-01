package com.example.connectingyou.service.platform.impl;

import com.example.connectingyou.config.TenantContext;
import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.dto.platform.salespoccontroller.request.InviteTenantPocRequestDto;
import com.example.connectingyou.dto.platform.salespoccontroller.request.OnBoardTenantRequestDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.GetTenantDetailsResponseDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.GetTenantResponseDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.InviteTenantPocResponseDto;
import com.example.connectingyou.dto.platform.salespoccontroller.response.OnBoardTenantResponseDto;
import com.example.connectingyou.entity.platform.Invitation;
import com.example.connectingyou.entity.platform.Tenant;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.exception.AuthorizationException;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.InvalidRequestException;
import com.example.connectingyou.exception.NotFoundException;
import com.example.connectingyou.mappings.platform.SalesPocControllerMapping;
import com.example.connectingyou.repository.platform.InvitationRepository;
import com.example.connectingyou.repository.platform.TenantRepository;
import com.example.connectingyou.service.common.CommonService;
import com.example.connectingyou.service.common.EmailService;
import com.example.connectingyou.service.platform.SalesPocService;
import liquibase.integration.spring.SpringLiquibase;
import lombok.RequiredArgsConstructor;
import org.hibernate.internal.util.config.ConfigurationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class SalesPocServiceImpl implements SalesPocService {

    private final TenantRepository tenantRepository;
    private final JdbcTemplate jdbcTemplate;
    private final DataSource dataSource;
    private final SalesPocControllerMapping salesPocControllerMapping;
    private final InvitationRepository invitationRepository;
    private final EmailService emailService;
    private final CommonService commonService;

    @Override
    public OnBoardTenantResponseDto onBoardTenant(OnBoardTenantRequestDto request, Users user) {

        String schemaName = "tenant_"+request.getTenantName().toLowerCase().replace(" ","");

        if(tenantRepository.existsByTenantName(request.getTenantName())){
            throw new InvalidRequestException(ExceptionMessages.TENANT_EXISTS);
        } else if (tenantRepository.existsByTenantSchemaName(schemaName)){
            throw new InvalidRequestException(ExceptionMessages.TENANT_EXISTS);
        }

        final String sql = String.format("CREATE SCHEMA IF NOT EXISTS %s", schemaName);
        jdbcTemplate.execute(sql);

        try {
            SpringLiquibase liquibase = new SpringLiquibase();
            liquibase.setDataSource(dataSource);
            liquibase.setDefaultSchema(schemaName);
            liquibase.setLiquibaseSchema(schemaName);
            liquibase.setChangeLog("classpath:db/changelog/db.changelog-002-tenant-entities.sql");
            liquibase.setDatabaseChangeLogTable("liquibase_changelog");
            liquibase.setDatabaseChangeLogLockTable("liquibase_changeloglock");
            liquibase.afterPropertiesSet();

        } catch (Exception e) {
            Throwable t = e;
            while (t != null) {
                t.printStackTrace();
                t = t.getCause();
            }
            throw new ConfigurationException(e.getMessage());
        }

        Tenant tenant = tenantRepository.save(Tenant.builder()
                .tenantName(request.getTenantName())
                .tenantSchemaName(schemaName)
                .address(request.getTenantAddress())
                .billingCycle(request.getBillingCycle())
                .platformFee(request.getPlatformFee())
                .salesPocId(user)
                .build());

        return salesPocControllerMapping.onBoardTenantResponse(tenant);
    }

    @Override
    public Page<GetTenantResponseDto> getAllTenants(Users user, int page, int size, String search) {

        PageRequest pageRequest = PageRequest.of(page, size);

        Page<Tenant> tenants;

        if(user.getRoles().contains(Role.ADMIN)){
            if(search==null){
                tenants = tenantRepository.findAll(pageRequest);
                return salesPocControllerMapping.getTenantListResponse(tenants);
            }
            tenants = tenantRepository.findAllByTenantNameContainingIgnoreCase(search, pageRequest);
            salesPocControllerMapping.getTenantListResponse(tenants);
        }

        if(search==null){
            tenants = tenantRepository.findAllBySalesPocId(user, pageRequest);
            return salesPocControllerMapping.getTenantListResponse(tenants);
        }

        tenants = tenantRepository.findAllBySalesPocIdAndTenantNameContainingIgnoreCase(user, search, pageRequest);
        return salesPocControllerMapping.getTenantListResponse(tenants);
    }

    @Override
    public GetTenantDetailsResponseDto getTenantDetails(Long tenantId, Users user) {

        Tenant tenant = findTenantById(tenantId);

        if(!user.getRoles().contains(Role.ADMIN) || !user.getRoles().contains(Role.MANAGEMENT) &&
                !Objects.equals(user.getUserId(), tenant.getSalesPocId().getUserId())){
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        return salesPocControllerMapping.getTenantDetailsResponse(tenant);
    }

    @Override
    @Transactional
    public InviteTenantPocResponseDto inviteTenantPoc(Long tenantId, InviteTenantPocRequestDto request, Users user) throws SQLException {

        Tenant tenant = findTenantById(tenantId);

        if(!user.getRoles().contains(Role.ADMIN) || !user.getRoles().contains(Role.MANAGEMENT) && !Objects.equals(tenant.getSalesPocId().getUserId(), user.getUserId())){
            throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
        }

        String uniqueKey = emailService.employeeOnboardInvitation(request.getEmailId());

        Invitation invitation = Invitation.builder()
                .fullName(request.getName())
                .email(request.getEmailId())
                .roles(List.of(Role.TENANT_POC))
                .createdAt(LocalDateTime.now())
                .expiresAt(LocalDateTime.now().plusMinutes(60))
                .uniqueKey(uniqueKey)
                .inviterId(user)
                .build();

        TenantContext.setCurrentTenant(tenant.getTenantSchemaName());

        boolean inviteResult = commonService.saveTenantPocInvite(invitation);

        invitationRepository.save(invitation);

        if (!inviteResult){
            throw new UnknownError(ExceptionMessages.SOMETHING_WENT_WRONG);
        }
        return salesPocControllerMapping.inviteTenantPocResponse(invitation, tenant);
    }

    private Tenant findTenantById(Long tenantId){
        return  tenantRepository.findById(tenantId)
                    .orElseThrow(() -> new NotFoundException(ExceptionMessages.TENANT_NOT_FOUND));
    }

}
