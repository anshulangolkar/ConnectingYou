package com.example.connectingyou.mappings.platform;

import com.example.connectingyou.dto.platform.crmcontroller.response.*;
import com.example.connectingyou.entity.platform.*;
import com.example.connectingyou.entity.tenant.MeterTypes;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CrmControllerMapping {

    public GetTenantsResponseDto getTenantsResponse(Tenant tenant){
        return GetTenantsResponseDto.builder()
                .tenantId(tenant.getTenantId())
                .tenantName(tenant.getTenantName())
                .build();
    }

    public Page<GetTenantsResponseDto> getAllTenants(Page<Tenant> tenants){
        return tenants.map(this::getTenantsResponse);
    }

    public GetMetersResponseDto getMetersResponse(MeterTypes meterType){
        return GetMetersResponseDto.builder()
                .meterId(meterType.getMeterTypeId())
                .meterName(meterType.getMeterName())
                .ratePerUnit(meterType.getRatePerUnit())
                .build();
    }

    public Page<GetMetersResponseDto> getAllMetres(Page<MeterTypes> meterTypes){
        return meterTypes.map(this::getMetersResponse);
    }

    public AssignCustomerToTenantAndMeterResponseDto assignCustomerToTenantAndMeterResponse
            (TenantCustomer tenantCustomer, Users customer, Tenant tenant,
             MeterTypes meterType, Area area){
        return AssignCustomerToTenantAndMeterResponseDto.builder()
                .tenantCustomerId(tenantCustomer.getTenantCustomerId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .tenantId(tenant.getTenantId())
                .tenantName(tenant.getTenantName())
                .meterId(meterType.getMeterTypeId())
                .meterName(meterType.getMeterName())
                .areaId(area.getAreaId())
                .areaName(area.getAreaName())
                .build();
    }

    public GetCustomerDetails getCustomerDetails(Customer customer){
        return GetCustomerDetails.builder()
                .customerId(customer.getCustomerId())
                .address(customer.getAddress())
                .mobileNo(customer.getMobileNo())
                .areaId(customer.getArea().getAreaId())
                .areaName(customer.getArea().getAreaName())
                .build();
    }


    public Page<GetCustomerDetails> getAllCustomerDetails(Page<Customer> customerList){
        return customerList.map(this::getCustomerDetails);
    }

    public GetCustomerDetailsResponseDto getCustomerDetailsResponse(Users users, Page<Customer> customerList){
        return GetCustomerDetailsResponseDto.builder()
                .firstName(users.getFirstName())
                .lastName(users.getLastName())
                .email(users.getEmail())
                .customerDetails(getAllCustomerDetails(customerList))
                .build();

    }

    public MeterInstallationResponseDto meterInstallationResponse(CustomerMeterInstallation meterInstallation, Users customer, Tenant tenant, Users technician){
        return MeterInstallationResponseDto.builder()
                .installationId(meterInstallation.getMeterId())
                .customerName(customer.getFirstName()+" "+customer.getLastName())
                .tenantId(tenant.getTenantId())
                .tenantName(tenant.getTenantName())
                .meterId(meterInstallation.getMeterId())
                .meterName(meterInstallation.getMeterName())
                .status(meterInstallation.getInstallationStatus())
                .technicianId(technician == null?null:technician.getUserId())
                .technicianName(technician == null?null:technician.getFirstName()+" "+technician.getLastName())
                .build();
    }


    public Page<MeterInstallationResponseDto> getAllMeterInstallations(Page<CustomerMeterInstallation> meterInstallations){
        return meterInstallations.map(meterInstallation ->
                meterInstallationResponse(meterInstallation, meterInstallation.getCustomer().getUser().clone(),
                        meterInstallation.getTenant().clone(), meterInstallation.getTechnician().clone()));
    }

}
