package com.example.connectingyou.mappings.platform;

import com.example.connectingyou.dto.platform.techniciancontroller.response.*;
import com.example.connectingyou.entity.platform.*;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class TechnicianControllerMapping {

    public AssignedMeterInstallationsResponseDto assignedMeterInstallationsResponse(CustomerMeterInstallation meterInstallation){

        return AssignedMeterInstallationsResponseDto.builder()
                .customerId(meterInstallation.getCustomer().clone().getCustomerId())
                .customerName(meterInstallation.getCustomer().getUser().clone().getFirstName()+" "+meterInstallation.getCustomer().getUser().clone().getLastName())
                .mobileNo(meterInstallation.getCustomer().clone().getMobileNo())
                .areaId(meterInstallation.getCustomer().getArea().clone().getAreaId())
                .areaName(meterInstallation.getCustomer().getArea().clone().getAreaName())
                .build();
    }

    public Page<AssignedMeterInstallationsResponseDto> getAllAssignedInstallations(Page<CustomerMeterInstallation> meterInstallations){
        return meterInstallations.map(this::assignedMeterInstallationsResponse);
    }

    public CustomerDetails customerDetails(Customer customer, Users users){
        return CustomerDetails.builder()
                .customerId(customer.getCustomerId())
                .customerName(users.getFirstName()+" "+users.getLastName())
                .customerAddress(customer.getAddress())
                .mobileNo(customer.getMobileNo())
                .build();
    }

    public AreaDetails areaDetails(Area area){
        return AreaDetails.builder()
                .areaId(area.getAreaId())
                .areaName(area.getAreaName())
                .cityId(area.getCity().getCityId())
                .cityName(area.getCity().getCityName())
                .districtId(area.getCity().getDistrict().getDistrictId())
                .districtName(area.getCity().getDistrict().getDistrictName())
                .stateId(area.getCity().getDistrict().getState().getStateId())
                .stateName(area.getCity().getDistrict().getState().getStateName())
                .build();
    }

    public TenantAndMeterDetails tenantAndMeterDetails(Tenant tenant, CustomerMeterInstallation meterInstallation){
        return TenantAndMeterDetails.builder()
                .tenantId(tenant.getTenantId())
                .tenantName(tenant.getTenantName())
                .meterId(meterInstallation.getMeterId())
                .meterName(meterInstallation.getMeterName())
                .build();
    }

    public CrmDetails crmDetails(Users crm){
        return CrmDetails.builder()
                .crmId(crm.getUserId())
                .crmName(crm.getFirstName()+" "+crm.getLastName())
                .build();
    }


    public MeterInstallationsDetailsResponseDto meterInstallationsDetailsResponse(CustomerMeterInstallation installationDetails){
        return MeterInstallationsDetailsResponseDto.builder()
                .installationId(installationDetails.getCustomerMeterInstallationId())
                .installationStatus(installationDetails.getInstallationStatus())
                .customerDetails(customerDetails(installationDetails.getCustomer(), installationDetails.getCustomer().getUser()))
                .areaDetails(areaDetails(installationDetails.getCustomer().getArea()))
                .tenantAndMeterDetails(tenantAndMeterDetails(installationDetails.getTenant(),installationDetails))
                .crmDetails(crmDetails(installationDetails.getCrm()))
                .build();
    }

    public MeterInstallationStatusResponseDto meterInstallationStatusResponse(CustomerMeterInstallation installationDetails){
        return MeterInstallationStatusResponseDto.builder()
                .installationId(installationDetails.getCustomerMeterInstallationId())
                .status(installationDetails.getInstallationStatus())
                .customerDetails(customerDetails(installationDetails.getCustomer(), installationDetails.getCustomer().getUser()))
                .tenantAndMeterDetails(tenantAndMeterDetails(installationDetails.getTenant(), installationDetails))
                .build();
    }

}
