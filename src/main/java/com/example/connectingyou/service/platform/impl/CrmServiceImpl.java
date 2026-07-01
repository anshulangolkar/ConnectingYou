package com.example.connectingyou.service.platform.impl;

import com.example.connectingyou.config.TenantContext;
import com.example.connectingyou.constant.platform.MeterInstallationStatus;
import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.dto.platform.crmcontroller.request.AssignCustomerToTenantAndMeterRequestDto;
import com.example.connectingyou.dto.platform.crmcontroller.request.MeterInstallationRequestDto;
import com.example.connectingyou.dto.platform.crmcontroller.response.*;
import com.example.connectingyou.entity.platform.*;
import com.example.connectingyou.entity.tenant.MeterTypes;
import com.example.connectingyou.exception.*;
import com.example.connectingyou.mappings.platform.CrmControllerMapping;
import com.example.connectingyou.repository.platform.*;
import com.example.connectingyou.service.common.CommonService;
import com.example.connectingyou.service.platform.CrmService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CrmServiceImpl implements CrmService {

    private final TenantRepository tenantRepository;
    private final CrmControllerMapping crmControllerMapping;
    private final CommonService commonService;
    private final CustomerRepository customerRepository;
    private final TenantCustomerRepository tenantCustomerRepository;
    private final CustomerMeterInstallationRepository customerMeterInstallationRepository;
    private final UsersRepository usersRepository;
    private final AreaRepository areaRepository;

    @Override
    public Page<GetTenantsResponseDto> getAllTenants(int page, int size, String search) {

        PageRequest pageRequest = PageRequest.of(page, size);

        Page<Tenant> tenants = tenantRepository.findAll(pageRequest);

        return crmControllerMapping.getAllTenants(tenants);

    }

    @Override
    public Page<GetMetersResponseDto> getAllMeters(Long tenantId, int page, int size, String search) {

        Tenant tenant = findTenantById(tenantId);

        TenantContext.setCurrentTenant(tenant.getTenantSchemaName());

        Page<MeterTypes> meterTypes = commonService.getAllTenantMeters(tenant.getTenantId(), page, size, search);

        return crmControllerMapping.getAllMetres(meterTypes);
    }

    @Override
    public AssignCustomerToTenantAndMeterResponseDto assignTenantAndMeterToCustomer(Long customerId, AssignCustomerToTenantAndMeterRequestDto request, Users user) {

        Customer customer = findCustomerById(customerId);
        Users customerUser = customer.getUser().clone();
        Tenant tenant = findTenantById(request.getTenantId());
        TenantContext.setCurrentTenant(tenant.getTenantSchemaName());
        MeterTypes meter = commonService.getMeterDetails(request.getMeterId());
        Area area = customer.getArea().clone();

        customerMeterInstallationRepository.save(
                CustomerMeterInstallation.builder()
                        .customer(customer)
                        .tenant(tenant)
                        .meterId(meter.getMeterTypeId())
                        .meterName(meter.getMeterName())
                        .crm(user)
                        .build()
        );

        TenantContext.setCurrentTenant(tenant.getTenantSchemaName());

        boolean addCustomerToTenant = commonService.addCustomerAndMeter(customer.getCustomerId(), customerUser,area, meter);

        if(!addCustomerToTenant){
            throw new ServerSideException(ExceptionMessages.SOMETHING_WENT_WRONG);
        }

        TenantCustomer tenantCustomer = tenantCustomerRepository.save(TenantCustomer.builder()
                .customer(customer)
                .tenant(tenant)
                .area(area)
                .build()
        );

        return crmControllerMapping.assignCustomerToTenantAndMeterResponse(tenantCustomer,
                customerUser, tenant, meter, area);
    }

    @Override
    public Page<GetCustomerResponseDto> getAllCustomers(Long areaId, int page, int size, String search, Users user) {


        PageRequest pageRequest = PageRequest.of(page, size);

        Area area = areaRepository.findById(areaId).
                orElseThrow(() -> new NotFoundException(ExceptionMessages.AREA_NOT_FOUND));

        if(!isAdminOrManagement(user) && !user.getUserId().equals(area.getCrm().getUserId())){
            throw new AuthorizationException(ExceptionMessages.NOT_ALLOWED);
        }

        return customerRepository.findAllCustomers(area.getAreaId(), pageRequest);

    }

    @Override
    public GetCustomerDetailsResponseDto getCustomerDetails(Long areaId, Long customerId, int page, int size, String search, Users user) {

        PageRequest pageRequest = PageRequest.of(page, size);

        Page<Customer> customerList = customerRepository.findAllByCustomerIdAndAreaAreaId(customerId, areaId, pageRequest);

        Users customer = usersRepository.findById(customerList.stream().findFirst().get().getUser().getUserId())
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));

        return crmControllerMapping.getCustomerDetailsResponse(customer, customerList);
    }

    @Override
    public MeterInstallationResponseDto assignTechnicianForMeterInstallation(Long installationId, MeterInstallationRequestDto request, Users user) {

        CustomerMeterInstallation meterInstallation = customerMeterInstallationRepository.findById(installationId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.INSTALLATION_DETAILS_NOT_FOUND));

        if(!meterInstallation.getInstallationStatus().equals(MeterInstallationStatus.REQUESTED)){
            throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
        }

        Users technician = findUserById(request.getTechnicianId());

        if(!technician.getRoles().contains(Role.TECHNICIAN)){
            throw new InvalidRequestException(ExceptionMessages.ROLE_NOT_MATCHED);
        }

        if(!meterInstallation.getCrm().getUserId().equals(user.getUserId())){
            throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
        }

        meterInstallation.setInstallationStatus(MeterInstallationStatus.ASSIGNED);
        meterInstallation.setTechnician(technician) ;

        customerMeterInstallationRepository.save(meterInstallation);

        Users customer = meterInstallation.getCustomer().getUser().clone();
        Tenant tenant = meterInstallation.getTenant().clone();

        return crmControllerMapping.meterInstallationResponse(meterInstallation,customer, tenant, technician);

    }

    @Override
    public Page<MeterInstallationResponseDto> getAllMeterInstallations(Long areaId, Users user, int page, int size, String search) {

        PageRequest pageRequest = PageRequest.of(page, size);

        Page<CustomerMeterInstallation> meterInstallations = customerMeterInstallationRepository.findAllByCrm(user, pageRequest);

        return crmControllerMapping.getAllMeterInstallations(meterInstallations);
    }

    private boolean isAdminOrManagement(Users users){
        return users.getRoles().contains(Role.ADMIN) || users.getRoles().contains(Role.MANAGEMENT);
    }

    private Users findUserById(Long userId){
        return usersRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));
    }

    private Area findAreaById(Long areaId){
        return areaRepository.findById(areaId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.AREA_NOT_FOUND));
    }


    private Tenant findTenantById(Long tenantId){
        return tenantRepository.findById(tenantId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.TENANT_NOT_FOUND));
    }

    private Customer findCustomerById(Long customerId){
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));
    }

}